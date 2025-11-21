package it.present.ricerca.entity;


import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Entity per il pattern Outbox - eventi di dominio da inviare su Kafka
 */
@Data
@Entity
@Table(name = "OutboxEvent", indexes = {
    @Index(name = "idx_outbox_pending", columnList = "status, created_at"),
    @Index(name = "idx_outbox_aggregate", columnList = "aggregate_id")
})
public class OutboxEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aggregate_id", nullable = false, length = 36)
    private String aggregateId;

    @Column(name = "event_data", columnDefinition = "JSON", nullable = false)
    private String eventData;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "processed_at")
    private LocalDateTime processedAt;

    @Column(name = "retry_count", nullable = false)
    private Integer retryCount = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OutboxStatus status = OutboxStatus.PENDING;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (retryCount == null) {
            retryCount = 0;
        }
        if (status == null) {
            status = OutboxStatus.PENDING;
        }
    }

    /**
     * Enum per lo stato degli eventi outbox
     */
    public enum OutboxStatus {
        PENDING,    // In attesa di invio
        SENT,       // Inviato con successo
        FAILED      // Fallito dopo retry
    }
}
