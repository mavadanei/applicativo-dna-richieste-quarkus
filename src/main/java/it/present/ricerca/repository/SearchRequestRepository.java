package it.present.ricerca.repository;

import it.present.ricerca.entity.SearchRequest;
import it.present.ricerca.enums.StatoOperazione;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

/**
 * Repository per la gestione delle operazioni di ricerca
 */
@ApplicationScoped
public class SearchRequestRepository implements PanacheRepository<SearchRequest> {

    /**
     * Trova un'operazione per UUID
     */
    public Optional<SearchRequest> findByUuid(String uuid) {
        return find("uuid", uuid).firstResultOptional();
    }

    /**
     * Trova tutte le operazioni in stato PENDING
     * Limita il numero di risultati per il batch processing
     */
    public List<SearchRequest> findPendingOperations(int limit) {
        return find("stato = ?1 ORDER BY createdAt ASC", StatoOperazione.PENDING)
                .page(0, limit)
                .list();
    }

    /**
     * Trova operazioni in errore per possibile retry
     */
    public List<SearchRequest> findErrorOperations(int maxRetries, int limit) {
        return find("stato = ?1 AND retryCount < ?2 ORDER BY createdAt ASC", 
                StatoOperazione.ERROR, maxRetries)
                .page(0, limit)
                .list();
    }

    /**
     * Conta le operazioni per stato
     */
    public long countByStato(StatoOperazione stato) {
        return count("stato", stato);
    }

    /**
     * Verifica se esiste già un'operazione con lo stesso UUID
     */
    public boolean existsByUuid(String uuid) {
        return count("uuid", uuid) > 0;
    }
}
