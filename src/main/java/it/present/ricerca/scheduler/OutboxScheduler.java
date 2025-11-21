package it.present.ricerca.scheduler;

import it.present.ricerca.entity.OutboxEvent;
import it.present.ricerca.service.OutboxService;
import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

import java.util.List;

/**
 * Scheduler per il processamento delle operazioni in stato PENDING
 * Pattern Outbox: legge le operazioni dal DB e le invia su Kafka
 *
 * IMPORTANTE: NON usa @Transactional per evitare conflitti con Kafka asincrono
 * Le transazioni sono gestite nei singoli metodi del service con REQUIRES_NEW
 */
@ApplicationScoped
public class OutboxScheduler {

    private static final Logger LOG = Logger.getLogger(OutboxScheduler.class);

    @Inject
    OutboxService outboxService;

    /**
     * Processa gli eventi outbox ogni intervallo configurato
     * Pattern: Read (TX1) → Send Kafka (no TX) → Update (TX2)
     */
    @Scheduled(every = "{ricerca.outbox.scheduler.interval}")
    public void processOutbox() {
        try {
            // Legge un batch limitato di eventi pending
            List<OutboxEvent> pendingEvents = outboxService.findPendingEvents();

            for (OutboxEvent event : pendingEvents) {
                try {
                    outboxService.processSingleEvent(event);
                } catch (Exception ex) {
                    LOG.errorf(ex, "Errore durante il processamento dell'evento ID=%d", event.getId());
                }
            }
        } catch (Exception e) {
            LOG.error("Errore generale durante il processamento dell'outbox", e);
        }
    }

}
