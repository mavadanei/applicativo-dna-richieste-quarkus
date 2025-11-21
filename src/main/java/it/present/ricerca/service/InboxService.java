package it.present.ricerca.service;

import it.present.ricerca.model.TransactionMessageRes;
import it.present.ricerca.entity.InboxEvent;
import it.present.ricerca.entity.SearchRequest;
import it.present.ricerca.entity.SearchResult;
import it.present.ricerca.enums.StatoOperazione;
import it.present.ricerca.repository.InboxEventRepository;
import it.present.ricerca.repository.SearchRequestRepository;
import it.present.ricerca.repository.SearchResultRepository;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

/**
 * Service per la gestione del pattern Inbox
 * Garantisce idempotenza nel processamento degli eventi ricevuti
 */
@ApplicationScoped
public class InboxService {

    private static final Logger LOG = Logger.getLogger(InboxService.class);

    @Inject
    InboxEventRepository inboxRepo;

    @Inject
    SearchRequestRepository searchRequestRepo;

    @Inject
    SearchResultRepository searchResultRepo;

    @Inject
    ObjectMapper objectMapper;

    /**
     * Processa un evento ricevuto da Kafka in modo idempotente
     */
    @Transactional
    public void processInboxEvent(String messageId, String eventData) {
        try {
            LOG.infof("Processamento evento inbox - MessageId: %s", messageId);

            // IDEMPOTENZA: Verifica se già processato
            if (inboxRepo.existsByMessageId(messageId)) {
                LOG.infof("Evento già processato (idempotenza) - MessageId: %s", messageId);
                return;
            }

            InboxEvent inboxEvent = new InboxEvent();
            inboxEvent.setMessageId(messageId);
            inboxEvent.setEventData(eventData);
            inboxEvent.setStatus(InboxEvent.InboxStatus.PROCESSED);

            processRispostaRicerca(inboxEvent);

            inboxRepo.persist(inboxEvent);
            
            LOG.infof("Evento inbox processato con successo - MessageId: %s", messageId);

        } catch (Exception e) {
            LOG.errorf(e, "Errore durante il processamento dell'evento inbox - MessageId: %s", messageId);
            throw new RuntimeException("Errore processamento evento inbox", e);
        }
    }

    private void processRispostaRicerca(InboxEvent inboxEvent) throws Exception {
        TransactionMessageRes risposta = objectMapper.readValue(inboxEvent.getEventData(), TransactionMessageRes.class);
        String uuid = risposta.uuid();
        
        inboxEvent.setAggregateId(uuid);
        
        SearchRequest operazione = searchRequestRepo.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Operazione non trovata per UUID: " + uuid));

        // IDEMPOTENZA: verifica se già completata
        if (operazione.getStato() == StatoOperazione.COMPLETED) {
            LOG.infof("Operazione già completata (idempotenza) - UUID: %s", uuid);
            return;
        }

        LOG.infof("Processamento risposta ricerca - UUID: %s, Stato attuale: %s", uuid, operazione.getStato());

        operazione.setStato(StatoOperazione.COMPLETED);
        searchRequestRepo.persist(operazione);

        // Verifica se il risultato esiste già (doppia sicurezza idempotenza)
        if (searchResultRepo.existsByUuid(uuid)) {
            LOG.warnf("Risultato già esistente per UUID: %s - skip inserimento", uuid);
            return;
        }

        processResponse(risposta);
        
    }

    private void processResponse(TransactionMessageRes risposta) throws Exception {

        String uuid = risposta.uuid();
        LOG.infof("Processamento risposta CODBARRA per UUID: %s", uuid);
        
        SearchResult risultato = new SearchResult();
        risultato.setUuid(uuid);
        risultato.setTipoOperazione("RicercaPrelieviAnagrafica");

        try {
            String datiPrelievi = estraiDatiPrelievi(risposta);
            risultato.setPayloadJson(datiPrelievi);
        } catch (Exception e) {
            LOG.errorf(e, "Errore estrazione dati prelievi per UUID: %s", uuid);
            risultato.setPayloadJson("{}");
        }

        searchResultRepo.persist(risultato);
        LOG.infof("Risultato CODBARRA salvato - UUID: %s, ID: %d", uuid, risultato.getId());
    }
    
    private String estraiDatiPrelievi(TransactionMessageRes risposta) throws Exception {
        if (risposta.messageRispostaOperazioneDB() != null 
            && risposta.messageRispostaOperazioneDB().esitoOperazioneDB() != null 
            && !risposta.messageRispostaOperazioneDB().esitoOperazioneDB().isEmpty()) {
            
            var esitoOperazioneDB = risposta.messageRispostaOperazioneDB().esitoOperazioneDB().get(0);
            if (esitoOperazioneDB.rispostaQuery() != null 
                && !esitoOperazioneDB.rispostaQuery().isEmpty()) {
                
                var rispostaQuery = esitoOperazioneDB.rispostaQuery().get(0);
                if (rispostaQuery.queryResult() != null 
                    && !rispostaQuery.queryResult().isEmpty()) {
                    
                    // Serializza il primo record come JSON
                    return objectMapper.writeValueAsString(rispostaQuery.queryResult().get(0));
                }
            }
        }
        return "{}";
    }

}
