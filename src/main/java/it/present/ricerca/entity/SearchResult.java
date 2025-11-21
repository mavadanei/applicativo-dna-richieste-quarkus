package it.present.ricerca.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Entity per i risultati della ricerca
 * Tabella temporanea che viene cancellata dopo il recupero da parte del FE
 */
@Data
@Entity
@Table(name = "SearchResult", indexes = {
    @Index(name = "idx_risultato_uuid", columnList = "uuid")
})
public class SearchResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 36)
    private String uuid;

    @Column(name = "tipo_operazione", nullable = false, length = 100)
    private String tipoOperazione;

    @Column(name = "payload_json", columnDefinition = "TEXT")
    private String payloadJson;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}