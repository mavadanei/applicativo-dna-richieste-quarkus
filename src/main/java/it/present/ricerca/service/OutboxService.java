package it.present.ricerca.service;

import it.present.ricerca.entity.OutboxEvent;
import it.present.ricerca.messaging.KafkaProducerService;
import it.present.ricerca.repository.OutboxEventRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import java.util.List;

/**
 * Service per la gestione del pattern Outbox
 * Processa eventi di dominio e li invia su Kafka
 *
 * IMPORTANTE: Usa transazioni separate per evitare conflitti tra Kafka (asincrono) e DB
 * Pattern: Read (TX1) → Send Kafka (no TX) → Update (TX2)
 * Garantisce at-least-once delivery con idempotenza lato consumer (Inbox pattern)
 */
@ApplicationScoped
public class OutboxService {

    private static final Logger LOG = Logger.getLogger(OutboxService.class);
    private static final int MAX_RETRIES = 3;

    @Inject
    OutboxEventRepository outboxRepository;

    @Inject
    KafkaProducerService kafkaProducer;

    @Inject
    ObjectMapper objectMapper;

    @Inject
    @ConfigProperty(name = "mp.messaging.outgoing.ReqOutRicercaAna.topic")
    String ricercaTopic;

    /**
     * Recupera eventi pending da processare (senza transazione lunga)
     */
    public List<OutboxEvent> findPendingEvents() {
        try {
            return outboxRepository.findPendingEvents(100);
        } catch (jakarta.persistence.LockTimeoutException e) {
            LOG.debug("Lock timeout durante recupero eventi outbox - altri thread stanno processando");
            return List.of();
        } catch (Exception e) {
            LOG.error("Errore durante il recupero eventi outbox", e);
            return List.of();
        }
    }

    /**
     * Processa un singolo evento outbox con pattern Outbox corretto
     * NON usa @Transactional globale per evitare conflitti con Kafka asincrono
     *
     * Flow:
     * 1. Read evento (TX separata)
     * 2. Send Kafka (NO transaction - asincrono)
     * 3. Update stato (TX separata)
     *
     * Se crasha tra step 2 e 3: evento resta PENDING, verrà reinviato (idempotenza sul consumer)
     */
    public void processSingleEvent(OutboxEvent event) {
        try {
            // STEP 1: Carica evento in transazione separata
            OutboxEvent managedEvent = loadEvent(event.getId());
            if (managedEvent == null) {
                LOG.warnf("Evento outbox non trovato - ID: %d", event.getId());
                return;
            }

            LOG.infof("Processamento evento outbox - ID: %d, Aggregate: %s",
                    managedEvent.getId(), managedEvent.getAggregateId());

            // STEP 2: Invia su Kafka (FUORI da transazione DB)
            boolean sent = kafkaProducer.sendMessage(
                    managedEvent.getAggregateId(),
                    managedEvent.getEventData()
            );

            // STEP 3: Aggiorna stato in nuova transazione separata
            if (sent) {
                markAsSent(managedEvent.getId());
            } else {
                handleRetryInNewTransaction(managedEvent.getId(), "Errore durante l'invio del messaggio Kafka");
            }

        } catch (Exception e) {
            LOG.errorf(e, "Errore durante il processamento dell'evento outbox - ID: %d", event.getId());
            handleRetryInNewTransaction(event.getId(), e.getMessage());
        }
    }

    /**
     * Carica un evento in una transazione separata
     */
    @Transactional(Transactional.TxType.REQUIRES_NEW)
    protected OutboxEvent loadEvent(Long id) {
        return outboxRepository.findById(id);
    }

    /**
     * Marca evento come SENT in una transazione separata
     */
    @Transactional(Transactional.TxType.REQUIRES_NEW)
    protected void markAsSent(Long id) {
        OutboxEvent event = outboxRepository.findById(id);
        if (event != null) {
            event.setStatus(OutboxEvent.OutboxStatus.SENT);
            event.setProcessedAt(java.time.LocalDateTime.now());
            LOG.infof("Evento outbox inviato con successo - ID: %d", id);
        }
    }

    /**
     * Gestisce retry in una transazione separata
     */
    @Transactional(Transactional.TxType.REQUIRES_NEW)
    protected void handleRetryInNewTransaction(Long id, String errorMessage) {
        OutboxEvent event = outboxRepository.findById(id);
        if (event != null) {
            handleRetry(event, errorMessage);
        }
    }

    /**
     * Gestisce retry per eventi falliti
     * NOTA: Questo metodo viene chiamato all'interno di una transazione già aperta
     */
    private void handleRetry(OutboxEvent event, String errorMessage) {
        event.setRetryCount(event.getRetryCount() + 1);

        if (event.getRetryCount() >= MAX_RETRIES) {
            event.setStatus(OutboxEvent.OutboxStatus.FAILED);
            LOG.errorf("Evento outbox fallito dopo %d tentativi - ID: %d, Errore: %s",
                    MAX_RETRIES, event.getId(), errorMessage);
        } else {
            event.setStatus(OutboxEvent.OutboxStatus.PENDING);
            LOG.infof("Evento outbox rimesso in PENDING per retry - ID: %d, Retry: %d/%d",
                    event.getId(), event.getRetryCount(), MAX_RETRIES);
        }
    }

    /**
     * Processa eventi falliti da rimettere in PENDING per retry futuri
     */
    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public void processRetries() {
        List<OutboxEvent> failedEvents = outboxRepository.findFailedEvents(MAX_RETRIES, 50);

        if (!failedEvents.isEmpty()) {
            LOG.infof("Trovati %d eventi outbox falliti per retry", failedEvents.size());
            for (OutboxEvent event : failedEvents) {
                event.setStatus(OutboxEvent.OutboxStatus.PENDING);
                LOG.infof("Evento outbox fallito rimesso in PENDING - ID: %d, Retry: %d/%d",
                        event.getId(), event.getRetryCount(), MAX_RETRIES);
            }
        }
    }

    /**
     * Crea un nuovo evento outbox
     * Questo metodo può essere chiamato da altri servizi per creare eventi da processare
     */
    @Transactional
    public void createOutboxEvent(String aggregateId, Object eventData) {
        try {
            OutboxEvent event = new OutboxEvent();
            event.setAggregateId(aggregateId);
            event.setEventData(objectMapper.writeValueAsString(eventData));
            event.setStatus(OutboxEvent.OutboxStatus.PENDING);
            event.setRetryCount(0);

            outboxRepository.persist(event);

            LOG.infof("Evento outbox creato - ID: %d, Aggregate: %s",
                    event.getId(), aggregateId);

        } catch (Exception e) {
            LOG.errorf(e, "Errore durante la creazione dell'evento outbox - Aggregate: %s",
                    aggregateId);
            throw new RuntimeException("Errore creazione evento outbox", e);
        }
    }
}
