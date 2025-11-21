package it.present.ricerca.repository;

import it.present.ricerca.entity.OutboxEvent;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

/**
 * Repository per la gestione degli eventi outbox
 */
@ApplicationScoped
public class OutboxEventRepository implements PanacheRepository<OutboxEvent> {

    /**
     * Trova eventi in stato PENDING da processare
     */
    public List<OutboxEvent> findPendingEvents(int limit) {
        return find("status = ?1 ORDER BY createdAt ASC", OutboxEvent.OutboxStatus.PENDING)
                .page(0, limit)
                .list();
    }

    /**
     * Trova eventi falliti per retry
     */
    public List<OutboxEvent> findFailedEvents(int maxRetries, int limit) {
        return find("status = ?1 AND retryCount < ?2 ORDER BY createdAt ASC", 
                OutboxEvent.OutboxStatus.FAILED, maxRetries)
                .page(0, limit)
                .list();
    }

    /**
     * Conta eventi per stato
     */
    public long countByStatus(OutboxEvent.OutboxStatus status) {
        return count("status", status);
    }

    /**
     * Trova eventi per aggregate ID
     */
    public List<OutboxEvent> findByAggregateId(String aggregateId) {
        return find("aggregateId", aggregateId).list();
    }
}
