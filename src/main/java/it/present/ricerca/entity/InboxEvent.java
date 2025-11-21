package it.present.ricerca.entity;


import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Entity per il pattern Inbox - eventi ricevuti da Kafka per idempotenza
 */
@Data
@Entity
@Table(name = "InboxEvent", indexes = {
    @Index(name = "idx_inbox_message_id", columnList = "message_id"),
    @Index(name = "idx_inbox_aggregate", columnList = "aggregate_id")
})
public class InboxEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message_id", nullable = false, unique = true, length = 255)
    private String messageId;

    @Column(name = "aggregate_id", nullable = false, length = 36)
    private String aggregateId;

    @Column(name = "event_data", columnDefinition = "JSON", nullable = false)
    private String eventData;

    @Column(name = "processed_at", nullable = false)
    private LocalDateTime processedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private InboxStatus status = InboxStatus.PROCESSED;

    @PrePersist
    protected void onCreate() {
        if (processedAt == null) {
            processedAt = LocalDateTime.now();
        }
        if (status == null) {
            status = InboxStatus.PROCESSED;
        }
    }

    /**
     * Enum per lo stato degli eventi inbox
     */
    public enum InboxStatus {
        PROCESSED,  // Processato con successo
        FAILED      // Fallito durante il processamento
    }
}