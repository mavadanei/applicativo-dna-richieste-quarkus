package it.present.ricerca.repository;

import it.present.ricerca.entity.InboxEvent;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

/**
 * Repository per la gestione degli eventi inbox
 */
@ApplicationScoped
public class InboxEventRepository implements PanacheRepository<InboxEvent> {

    /**
     * Verifica se un messaggio è già stato processato (idempotenza)
     */
    public boolean existsByMessageId(String messageId) {
        return count("messageId", messageId) > 0;
    }

    /**
     * Trova un evento per message ID
     */
    public Optional<InboxEvent> findByMessageId(String messageId) {
        return find("messageId", messageId).firstResultOptional();
    }

    /**
     * Trova eventi per aggregate ID
     */
    public List<InboxEvent> findByAggregateId(String aggregateId) {
        return find("aggregateId", aggregateId).list();
    }

    /**
     * Trova eventi falliti
     */
    public List<InboxEvent> findFailedEvents(int limit) {
        return find("status = ?1 ORDER BY processedAt ASC", InboxEvent.InboxStatus.FAILED)
                .page(0, limit)
                .list();
    }

    /**
     * Conta eventi per stato
     */
    public long countByStatus(InboxEvent.InboxStatus status) {
        return count("status", status);
    }
}
