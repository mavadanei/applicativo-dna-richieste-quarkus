package it.present.repository;

import it.present.dto.*;
import it.present.entity.*;
import it.present.util.*;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.*;

@ApplicationScoped
public class DnaRichiesteRepository implements PanacheRepositoryBase<DnaRichieste, Integer> {

    @Inject
    EntityManager em;
    
    public List<DnaRichieste> findByCodRich(Long codRich){
        return list("codRich", codRich);
    }

    public ListaRichiesteResponseDTO listaRich(String user, boolean amministratore, String ufficioRichiedente, int offset, int rowCount) {

        ListaRichiesteResponseDTO lrr = new ListaRichiesteResponseDTO();

        Map<String, Object> params = new HashMap<>();
        params.put("flag", "1");
        params.put("annull", "annullConCodPrel");
        params.put("ufficio", ufficioRichiedente);

        StringBuilder whereClause = new StringBuilder();
        if (!amministratore) {
            whereClause.append("a.utente = :user AND ");
            params.put("user", user);
        }

        whereClause.append("a.flagViewRich = :flag AND a.ufficioUtenteRichiedente = :ufficio ");
        whereClause.append("AND (a.tipo='R' OR a.tipo='D' OR (a.tipo='J' AND a.noteRichiesta = :annull)) ");

        String whereJpql = whereClause.toString();

        String countJpql = "SELECT count(a) " +
                          "FROM DnaRichieste a LEFT JOIN a.protocollo b " +
                          "WHERE " + whereJpql;

        TypedQuery<Long> queryTot = em.createQuery(countJpql, Long.class);

        String dataJpql = "SELECT a.codRich, a.codPrel, a.tipo, a.statoCard, a.statoPrec, a.dataRich, a.codBarra, a.flagCancPrel, " +
                          "COALESCE(CASE WHEN COALESCE(b.pdfRich,'0')='0' THEN '0' ELSE '1' END,'0') as pdfrich, " +
                          "COALESCE(CASE WHEN COALESCE(b.pdfResp,'0')='0' THEN '0' ELSE '1' END,'0') as pdfresp, " +
                          "a.flagCard, a.quadrIn, a.quadrOut, a.utente " +
                          "FROM DnaRichieste a LEFT JOIN a.protocollo b " +
                          "WHERE " + whereJpql +
                          "ORDER BY a.codRich DESC";
        
        TypedQuery<Object[]> queryRich = em.createQuery(dataJpql, Object[].class);

        for (Map.Entry<String, Object> entry : params.entrySet()) {
            queryTot.setParameter(entry.getKey(), entry.getValue());
            queryRich.setParameter(entry.getKey(), entry.getValue());
        }

        queryRich.setFirstResult(offset);
        queryRich.setMaxResults(rowCount);
        
        Long totalCount = queryTot.getSingleResult();

        Collection<Object[]> resultsRich = queryRich.getResultList();

        lrr.setNumRichiesteTotaliDaVisualizzare(totalCount.intValue());

        Collection<RichiestaDTO> richieste = resultsRich.stream().map(r -> {
            RichiestaDTO dto = new RichiestaDTO();
            dto.setCodRich(r[0] != null ? ( r[0]).toString() : null);
            dto.setCodPrel(r[1] != null ? r[1].toString() : null);
            dto.setCodTipo(r[2] != null ? r[2].toString() : null);
            dto.setTipo( DnaUtil.desTipo(dto.getCodTipo()) );
            dto.setStatoCard(r[3] != null ? r[3].toString() : null);
            dto.setStatoPrec(r[4] != null ? r[4].toString() : null);
            dto.setDataRich(r[5] != null ? DnaUtil.formatDate(r[5].toString()) : "--/--/----");
            dto.setCodBarra(r[6] != null ? r[6].toString() : null);
            dto.setFlagCancPrel(r[7] != null ? r[7].toString() : null);
            dto.setPdfRich(r[8] != null ? r[8].toString() : "0");
            dto.setPdfResp(r[9] != null ? r[9].toString() : "0");
            dto.setFlagCard(r[10] != null ? r[10].toString() : null);
            dto.setQuadrIn(r[11] != null ? r[11].toString() : null);
            dto.setQuadrOut(r[12] != null ? r[12].toString() : null);
            dto.setOperatore(r[13] != null ? r[13].toString() : null);
            return dto;
        }).toList();

        lrr.setListaRichieste(richieste);
        return lrr;
    }

    public ListaRichiesteResponseDTO listaRichAna(String user, boolean amministratore, String ufficioRichiedente, int offset, int rowCount) {

        ListaRichiesteResponseDTO lrr = new ListaRichiesteResponseDTO();
        String flag = "1";
        String annullConCodPrel = "annullConCodPrel";

        Map<String, Object> params = new HashMap<>();
        params.put("flag", flag);
        params.put("ufficio", ufficioRichiedente);
        params.put("annull", annullConCodPrel);

        StringBuilder whereClause = new StringBuilder();
        if (!amministratore) {
            whereClause.append("a.utente = :user AND ");
            params.put("user", user);
        }

        whereClause.append("a.flagViewRich = :flag AND a.ufficioUtenteRichiedente = :ufficio ");
        whereClause.append("AND (a.tipo='A' OR a.tipo='M' OR a.tipo='P' OR a.tipo='E' OR a.tipo='I' OR (a.tipo='J' AND (a.noteRichiesta is null OR a.noteRichiesta != :annull ))) ");

        String whereJpql = whereClause.toString();

        String countJpql = "SELECT count(a) " +
                          "FROM DnaRichieste a " +
                          "LEFT JOIN a.richiesteAna b " +
                          "LEFT JOIN a.protocollo c " +
                          "WHERE " + whereJpql;

        TypedQuery<Long> queryTot = em.createQuery(countJpql, Long.class);

        String dataJpql = "SELECT a.codRich, a.statoCard, a.dataRich, a.flagCard, b.nome, b.cognome, b.dataNascita, a.tipo, " +
                          "COALESCE(CASE WHEN COALESCE(c.pdfRich,'0')='0' THEN '0' ELSE '1' END,'0') as pdfrich, " +
                          "COALESCE(CASE WHEN COALESCE(c.pdfResp,'0')='0' THEN '0' ELSE '1' END,'0') as pdfresp, " +
                          "a.utente, b.dataPrelievo, b.ufficioSegnalamento, b.motivoSegnalamento " +
                          "FROM DnaRichieste a " +
                          "LEFT JOIN a.richiesteAna b " +
                          "LEFT JOIN a.protocollo c " +
                          "WHERE " + whereJpql +
                          "ORDER BY a.codRich DESC";
        
        TypedQuery<Object[]> queryRich = em.createQuery(dataJpql, Object[].class);

        for (Map.Entry<String, Object> entry : params.entrySet()) {
            queryTot.setParameter(entry.getKey(), entry.getValue());
            queryRich.setParameter(entry.getKey(), entry.getValue());
        }

        queryRich.setFirstResult(offset);
        queryRich.setMaxResults(rowCount);
        
        Long totalCount = queryTot.getSingleResult();
        Collection<Object[]> resultsRich = queryRich.getResultList();

        lrr.setNumRichiesteTotaliDaVisualizzare(totalCount.intValue());

        Collection<RichiestaDTO> richieste = resultsRich.stream().map(r -> {
            RichiestaDTO dto = new RichiestaDTO();
            dto.setCodRich(r[0] != null ? ( r[0]).toString() : null);
            dto.setStatoCard(r[1] != null ? r[1].toString() : null);
            dto.setDataRich(r[2] != null ? DnaUtil.formatDateAna(r[2].toString()) : "--/--/----");
            dto.setFlagCard(r[3] != null ? r[3].toString() : null);
            dto.setNome(r[4] != null ? r[4].toString() : null);
            dto.setCognome(r[5] != null ? r[5].toString() : null);
            dto.setDataNascita(r[6] != null ? DnaUtil.formatDateAna(r[6].toString()) : "--/--/----");
            dto.setTipo(r[7] != null ? r[7].toString() : null);
            dto.setPdfRich(r[8] != null ? r[8].toString() : "0");
            dto.setPdfResp(r[9] != null ? r[9].toString() : "0");
            dto.setOperatore(r[10] != null ? r[10].toString() : null);
            dto.setDataPrelievo(r[11] != null ? DnaUtil.formatDateAna(r[11].toString()) : "--/--/----");
            dto.setUfficioSegnalamento(r[12] != null ? r[12].toString() : null);
            dto.setMotivoSegnalamento(r[13] != null ? r[13].toString() : null);
            return dto;
        }).toList();

        lrr.setListaRichieste(richieste);
        return lrr;
    }

    /**
     * Aggiorna il flag di visibilità di una richiesta:
     * tipo=R indica la visibilità nella lista del Richiedente;
     * tipo=M indica la visibilità nella lista del Monitor;
     * tipo=T indica la visibilità nella lista del Richiedente e del Monitor;
     * val: valore dello stato da aggiornare: 0 = non visibile; 1 = visibile;
     */
    public int updateViewFlags(Long codRich, String tipo, String val, String codPrel, 
                               Long daRich, Long aRich, LocalDateTime daData, 
                               LocalDateTime aData, String uid) {

        String fieldStato;
        if ("R".equalsIgnoreCase(tipo)) {
            fieldStato = "r.flagViewRich = :flag ";
        } else if ("M".equalsIgnoreCase(tipo)) {
            fieldStato = "r.flagViewRisp = :flag ";
        } else if ("T".equalsIgnoreCase(tipo)) {
            fieldStato = "r.flagViewRich = :flag, r.flagViewRisp = :flag ";
        } else {
            throw new IllegalArgumentException("Tipo non valido: " + tipo);
        }

        Map<String, Object> params = new HashMap<>();
        StringBuilder sWhere = new StringBuilder();

        params.put("flag", val);
        params.put("uid", uid);

        sWhere.append(" (r.statoCard = '3' OR r.statoCard = '2') AND r.utente = :uid ");

        if (codRich != null) {
            sWhere.append(" AND r.codRich = :codRich ");
            params.put("codRich", codRich);
        } else {
            if (daRich != null) {
                sWhere.append(" AND r.codRich >= :daRich ");
                params.put("daRich", daRich);
            }
            if (aRich != null) {
                sWhere.append(" AND r.codRich <= :aRich ");
                params.put("aRich", aRich);
            }
            if (daData != null) {
                sWhere.append(" AND r.dataRich >= :daData ");
                params.put("daData", daData);
            }
            if (aData != null) {
                sWhere.append(" AND r.dataRich <= :aData ");
                params.put("aData", aData);
            }
            if (codPrel != null && !codPrel.trim().isEmpty()) {
                sWhere.append(" AND r.codPrel = :codPrel");
                params.put("codPrel", codPrel.toUpperCase());
            }
        }
        
        String jpql = "UPDATE DnaRichieste r SET " + fieldStato + " WHERE " + sWhere.toString();

        return update(jpql, params);
    }


    public RichiestaDTO findDatiRichDTO(Long codRich) {
        
        String jpql = "SELECT new it.present.dto.RichiestaDTO( " + 
                        "    r.statoCard, " +
                        "    r.flagCard, " +
                        "    r.tipo " +
                        ") " +
                        "FROM DnaRichieste r " +
                        "WHERE r.codRich = :codRich";

        TypedQuery<RichiestaDTO> query = em.createQuery(jpql, RichiestaDTO.class);
        query.setParameter("codRich", codRich);

        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    
    public Tuple findDatiPerLettera(Long codRich) {
        
        String jpql = "SELECT " +
                        "    r.ufficioUtenteRichiedente as ufficio, " +
                        "    r.nomeUtenteRichiedente as nomeR, " +
                        "    r.cognomeUtenteRichiedente as cognomeR, " +
                        "    r.titoloUtenteRichiedente as titoloR, " +
                        "    r.tipo as tipo, " +
                        "    ra.nome as nomeAna, " +
                        "    ra.cognome as cognomeAna, " +
                        "    ra.dataNascita as dataNascita, " +
                        "    ra.dataPrelievo as dataPrelievo " +
                        "FROM DnaRichieste r " +
                        "LEFT JOIN r.richiesteAna ra " +
                        "WHERE r.codRich = :codRich";
        
        TypedQuery<Tuple> query = em.createQuery(jpql, Tuple.class);
        query.setParameter("codRich", codRich);

        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
