package it.present.ricerca.entity;

import it.present.ricerca.enums.StatoOperazione;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Entity per il pattern Outbox - operazione di ricerca da processare
 */
@Data
@Entity
@Table(name = "SearchRequest", indexes = {
    @Index(name = "idx_stato_created", columnList = "stato, created_at"),
    @Index(name = "idx_uuid", columnList = "uuid")
})
public class SearchRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 36)
    private String uuid;

    @Column(nullable = false, length = 100)
    private String client;

    @Column(name = "tipo_operazione", nullable = false, length = 100)
    private String tipoOperazione;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatoOperazione stato;

    @Column(name = "username", length = 255)
    private String username;

    @Column(name = "user_groups", length = 500)
    private String userGroups;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    @Column(name = "retry_count", nullable = false)
    private Integer retryCount = 0;

    @Column(name = "error_message", length = 1000)
    private String errorMessage;

    @Column(name = "kafka_message", columnDefinition = "TEXT")
    private String kafkaMessage;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (stato == null) {
            stato = StatoOperazione.PENDING;
        }
        if (retryCount == null) {
            retryCount = 0;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
