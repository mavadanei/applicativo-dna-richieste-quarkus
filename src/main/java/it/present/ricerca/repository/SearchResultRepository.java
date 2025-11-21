package it.present.ricerca.repository;

import it.present.ricerca.entity.SearchResult;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Optional;

/**
 * Repository per la gestione dei risultati delle ricerche
 */
@ApplicationScoped
public class SearchResultRepository implements PanacheRepository<SearchResult> {

    /**
     * Trova un risultato per UUID
     */
    public Optional<SearchResult> findByUuid(String uuid) {
        return find("uuid", uuid).firstResultOptional();
    }

    /**
     * Cancella un risultato per UUID
     */
    public boolean deleteByUuid(String uuid) {
        return delete("uuid", uuid) > 0;
    }

    /**
     * Verifica se esiste già un risultato per UUID
     */
    public boolean existsByUuid(String uuid) {
        return count("uuid", uuid) > 0;
    }
}
