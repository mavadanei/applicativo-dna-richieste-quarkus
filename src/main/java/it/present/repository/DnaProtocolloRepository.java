package it.present.repository;

import it.present.entity.DnaProtocollo;
import it.present.util.DB;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import java.util.*;

@ApplicationScoped
public class DnaProtocolloRepository implements PanacheRepositoryBase<DnaProtocollo, Integer> {

    @Inject
    EntityManager em;

    public List<DnaProtocollo> findByCodRich(Long codRich){
        return list("codRich", codRich);
    }

    public String[] findPdfDati(Long codRich, String tipo) {
        
        String jpql = " SELECT p.codPrel, " +
                        "   CASE " +
                        "       WHEN :tipoParam = 'rich' THEN p.pdfRich " +
                        "       ELSE p.pdfResp " +
                        "   END " +
                        "FROM DnaProtocollo p " +
                        "WHERE p.codRich = :codRichParam";

        TypedQuery<Object[]> query = em.createQuery(jpql, Object[].class);
        query.setParameter("tipoParam", tipo);
        query.setParameter("codRichParam", codRich);

        Object[] rigaRisultato;
        try {
            rigaRisultato = query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }

        String[] datipdf = new String[2];
        datipdf[0] = (rigaRisultato[0] != null) ? rigaRisultato[0].toString() : null;
        datipdf[1] = (rigaRisultato[1] != null) ? rigaRisultato[1].toString() : null;
        
        return datipdf;
    }

}
