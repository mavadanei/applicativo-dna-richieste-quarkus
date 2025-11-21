package it.present.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.present.entity.DnaProvvedimentoAG; // La tua entità
import it.present.util.DB;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
// Usa 'Long' come tipo dell'ID (idDnaProvvedimentoAg)
public class DnaProvvedimentoAGRepository implements PanacheRepositoryBase<DnaProvvedimentoAG, Long> {

    @Inject
    EntityManager em;


    public String findDescrizioneMotivo(Long codRich, String tabella) {

        if ("annullamento".equals(tabella))
            tabella = "DnaMotivoAnnullamento";
        else if ("ripetizione".equals(tabella))
            tabella = "DnaMotivoRipetizione";
        else
            return "";

        String jpql = "SELECT mr.descrizione " +
                        "FROM DnaProvvedimentoAG pag " +
                        "JOIN " + tabella + " mr ON pag.idMotivoRipetizione = mr.idMotivo " +
                        "WHERE pag.codRich = :codRich ";

        TypedQuery<String> query = em.createQuery(jpql, String.class);
        query.setParameter("codRich", codRich);

        return query.getResultStream()
                    .findFirst()
                    .orElse(null);
    }
}