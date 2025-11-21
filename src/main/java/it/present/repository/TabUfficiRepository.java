package it.present.repository;


import it.present.dto.ModelloCommonDTO;
import it.present.entity.TabUffici;
import it.present.util.*;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import java.util.Collection;

@ApplicationScoped
public class TabUfficiRepository implements PanacheRepositoryBase<TabUffici, String> {

    @Inject
    EntityManager em;

    public Collection<ModelloCommonDTO> findUfficiLavorazione(String idUfficio) {
        
        String subQuery = " SELECT v.id.ufficioLavorazione " +
                            "FROM DnaUfficioRichiesteView v " +
                            "WHERE v.id.ufficioRichiedente = :idUff ";
        
        String jpql = "SELECT tu.idUfficio, " +
                    "CONCAT(ttu.descrizione, ' - ', tu.descrizione, ' (', c.descrizione, ')') " +
                    "FROM TabUffici tu " +
                    "JOIN tu.tipoUfficio ttu " +
                    "JOIN tu.comune c " +
                    "WHERE tu.idUfficio IN ( " + subQuery + " ) " +
                    "ORDER BY ttu.descrizione ";
            
        TypedQuery<Object[]> query = em.createQuery(jpql, Object[].class);
        query.setParameter("idUff", idUfficio);
        
        Collection<Object[]> resultsRich = query.getResultList();

        Collection<ModelloCommonDTO> ufficiLavorazione = resultsRich.stream().map(r -> {
            ModelloCommonDTO dto = new ModelloCommonDTO();
            dto.setIdValue(r[0] != null ? r[0].toString() : null);
            dto.setValue(r[1] != null ? r[1].toString() : null);
            return dto;
        }).toList();

        return ufficiLavorazione;
    }


    public String findDescrizioneCompletaById(String idUfficio) {
        
        String jpql = "SELECT CONCAT(ttu.descrizione, ' - ', tu.descrizione, ' ', c.descrizione) " +
                        "FROM TabUffici tu " +
                        "JOIN tu.tipoUfficio ttu " +
                        "JOIN tu.comune c " +
                        "WHERE tu.idUfficio = :idUfficio";
            
        TypedQuery<String> query = em.createQuery(jpql, String.class);
        query.setParameter("idUfficio", idUfficio);

        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}