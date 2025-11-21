package it.present.service;

import it.present.dto.*;
import it.present.repository.*;
import it.present.ricerca.entity.OutboxEvent;
import it.present.ricerca.entity.SearchRequest;
import it.present.ricerca.enums.StatoOperazione;
import it.present.ricerca.model.RicercaAnagraficaDTO;
import it.present.ricerca.model.TransactionMessageReq;
import it.present.ricerca.repository.OutboxEventRepository;
import it.present.ricerca.repository.SearchRequestRepository;
import it.present.util.*;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.LocalTime;
import java.util.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@ApplicationScoped
@SuppressWarnings("unchecked")
public class DatabaseService {

    private final String classe = this.getClass().getName();

    public static final String TABELLA_DNA_MOTIVI_PRELIEVO = "SDIReati";
    public static final String TABELLA_COMUNE = "comune";
    public static final String TABELLA_DNA_CARTELLINO = "dna_card";
    public static final String TABELLA_DNA_DISTRUZIONE = "dna_distruzione";
    public static final String TABELLA_DNA_FOTO = "dna_foto";
    public static final String TABELLA_DNA_LOG = "dna_log";
    public static final String TABELLA_DNA_MOTIVO_ANNULLAMENTO = "dna_motivo_annullamento";
    public static final String TABELLA_DNA_MOTIVO_CANCELLAZIONE = "dna_motivo_cancellazione";
    public static final String TABELLA_DNA_MOTIVO_RIPETIZIONE = "dna_motivo_ripetizione";
    public static final String TABELLA_DNA_PRECEDENTI = "dna_precedenti";
    public static final String TABELLA_DNA_PROTOCOLLO = "dna_protocollo";
    public static final String TABELLA_DNA_PROVVEDIMENTO_AG = "dna_provvedimento_ag";
    public static final String TABELLA_DNA_RICHIESTE = "dna_richieste";
    public static final String TABELLA_DNA_RICHIESTE_ANA = "dna_richieste_ana";
    public static final String TABELLA_REGIONALE = "regionale";
    public static final String TABELLA_TIPI_UFFICIO = "tabtipiufficio";
    public static final String TABELLA_UFFICI = "tabuffici";
    
    public static final String VISTA_DNA_UFFICI_AG = "dna_uffici_ag";
    public static final String VISTA_DNA_UFFICI_CONSULTAZIONE = "dna_ufficio_richieste";

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Inject
    EntityManager em;

    @Inject
    DnaRichiesteRepository dnaRichRepo;

    @Inject
    TabUfficiRepository tabUfficiRepo;

    @Inject
    DnaMotivoCancellazioneRepository motiviCancRepo;

    @Inject
    DnaMotivoAnnullamentoRepository motiviAnnRepo;

    @Inject
    DnaMotivoRipetizioneRepository motiviRipetizRepo;

    @Inject
    SDIReatiRepository SDIReatiRepo;

    @Inject
    DnaProtocolloRepository dnaProtoRepo;

    @Inject
    DnaProvvedimentoAGRepository dnaProvvAGRepo;

    @Inject
    SearchRequestRepository searchReqRepo;

    @Inject
    OutboxEventRepository outboxEventRepo;

    @Inject
    ObjectMapper mapper;    

    public ListaRichiesteResponseDTO getListaRich(String user, boolean amministratore, String ufficioRichiedente, int offset, int rowCount) {
        return dnaRichRepo.listaRich(user, amministratore, ufficioRichiedente, offset, rowCount);
    }


    public ListaRichiesteResponseDTO getListaRichAna(String user, boolean amministratore, String ufficioRichiedente, int offset, int rowCount){
        return dnaRichRepo.listaRichAna(user, amministratore, ufficioRichiedente, offset, rowCount);
    }


    public Collection<ModelloCommonDTO> getUfficiLavorazione(String IdUfficio) {
        return tabUfficiRepo.findUfficiLavorazione(IdUfficio);
    }
    

    public Collection<ModelloCommonDTO> getListaCompletaDescrizioniMotivoCancellazione() {
        return motiviCancRepo.findMotiviCancellazione();
    }


    public String getDescrizioneMotivoCancellazione(String idMotivo) {
        return motiviCancRepo.findDescrizioneById(idMotivo);
    }


    public Collection<ModelloCommonDTO> getListaCompletaDescrizioniMotivoAnnullamento() {
        return motiviAnnRepo.findMotiviAnnullamento();
    }


    public String getDescrizioneMotivoAnnullamento(String idMotivo) {
        return motiviAnnRepo.findDescrizioneById(idMotivo);
    }


    public Collection<ModelloCommonDTO> getListaCompletaDescrizioniMotivoCancellazioneProroga() {
        return motiviCancRepo.findMotiviCancellazioneProroga();
    }


    public Collection<ModelloCommonDTO> getListaCompletaDescrizioniMotiviPrelievo () {
        return SDIReatiRepo.findMotiviPrelievo();
    }


    public Collection<ModelloCommonDTO> getListaCompletaDescrizioniMotivoRipetizionePrelievo() {
        return motiviRipetizRepo.findMotiviRipetizione();
    }
    

    @Transactional
    public Integer upViewRich(String codRichStr, String tipo, String val, String codPrel, 
                              String daDataStr, String aDataStr, String daRichStr, 
                              String aRichStr, String uid) {

        try {
            Long codRich = !Common.isEmpty(codRichStr) ? Long.parseLong(codRichStr) : null;
            Long daRich = !Common.isEmpty(daRichStr) ? Long.parseLong(daRichStr) : null;
            Long aRich = !Common.isEmpty(aRichStr) ? Long.parseLong(aRichStr) : null;

            LocalDateTime daData = null;
            LocalDateTime aData = null;

            if (!Common.isEmpty(daDataStr)) {
                daData = LocalDate.parse(daDataStr, DATE_FORMATTER).atStartOfDay();
            }
            if (!Common.isEmpty(aDataStr)) {
                aData = LocalDate.parse(aDataStr, DATE_FORMATTER).atTime(LocalTime.MAX);
            }

            int righeModificate = dnaRichRepo.updateViewFlags(
                codRich, tipo, val, codPrel, daRich, aRich, daData, aData, uid
            );

            return righeModificate;

        } catch (DateTimeParseException e) {
            System.err.println("Errore nel parsing della data. Formato atteso: 'dd/MM/yyyy'. Errore: " + e.getMessage());
            return -1;
        } catch (NumberFormatException e) {
            System.err.println("Errore nel parsing di un numero: " + e.getMessage());
            return -1;
        } catch (Exception e) {
            System.err.println("Errore durante l'aggiornamento della richiesta: " + e.getMessage());
            return -1; 
        }
    }


    public String[] getPDFLettera(String codRichStr, String tipo){

        Long codRich;
        try {
            codRich = Long.parseLong(codRichStr);
        } catch (NumberFormatException e) {
            System.err.println("Errore: codRich non è un numero valido: " + codRichStr);
            return null;
        }

        return dnaProtoRepo.findPdfDati(codRich, tipo);
    }


    public RichiestaDTO getDatiRich(String codRichStr){

        Long codRich;
        try {
            codRich = Long.parseLong(codRichStr);
        } catch (NumberFormatException e) {
            System.err.println("Errore: codRich non è un numero valido: " + codRichStr);
            return null;
        }

        return dnaRichRepo.findDatiRichDTO(codRich);
    }


    public void getDatiRichiedente(LetteraDTO lettera, String codRichStr) {

        Long codRich;
        try {
            codRich = Long.parseLong(codRichStr);
        } catch (NumberFormatException e) {
            System.err.println("Errore: codRich non è un numero valido: " + codRichStr);
            return;
        }

        Tuple dati = dnaRichRepo.findDatiPerLettera(codRich);

        if (dati == null) {
            return;
        }
        
        String ufficioId = dati.get("ufficio", String.class);
        lettera.setUfficioRichiedente(this.getUfficioDescrizione(ufficioId != null ? ufficioId : ""));
        lettera.setNomeRichiedente(dati.get("nomeR", String.class));
        lettera.setCognomeRichiedente(dati.get("cognomeR", String.class));
        lettera.setTitoloRichiedente(dati.get("titoloR", String.class));
        lettera.setTipoRichiesta(dati.get("tipo", String.class));

        lettera.setNomeAna(dati.get("nomeAna", String.class));
        lettera.setCognomeAna(dati.get("cognomeAna", String.class));
        
        lettera.setDataConvalida(dati.get("dataNascita", String.class));
        lettera.setDataNascita(dati.get("dataPrelievo", String.class));
    }

    public String getUfficioDescrizione(String idUfficio){
        return tabUfficiRepo.findDescrizioneCompletaById(idUfficio);
    }

    public String getMotivoAnnullamentoORipetizione(String codRichStr, String tabella) {
        Long codRich;
        try {
            // 1. Il Service pulisce l'input
            codRich = Long.parseLong(codRichStr);
        } catch (NumberFormatException e) {
            System.err.println("Errore: codRich non è un numero valido: " + codRichStr);
            return null;
        }

        // 2. Tutta la logica (incluso l'if/else) è delegata
        //    al metodo pulito e testabile del repository.
        return dnaProvvAGRepo.findDescrizioneMotivo(codRich, tabella);
    }

    @Transactional
    public void saveResearch(RicercaAnagraficaDTO datiRicerca, String username, String userGroupsStr) throws JsonProcessingException {

        try{
            String tipoOperazione = "unknown";
            Map<String,String> parametri = new TreeMap<String,String>();

            if(!datiRicerca.getNome().isEmpty() && !datiRicerca.getCognome().isEmpty() && !datiRicerca.getDataNascita().isEmpty() && !datiRicerca.getDataPrelievo().isEmpty()){
                parametri.put("nome", datiRicerca.getNome());
                parametri.put("cognome", datiRicerca.getCognome());
                parametri.put("dataNascita", datiRicerca.getDataNascita());
                parametri.put("dataPrelievo", datiRicerca.getDataPrelievo());
                tipoOperazione = "DnaRich_RicercaPrelieviConAnagrafica";
            }
            else if(!datiRicerca.getCodbarra().isEmpty()){
                parametri.put("codBarra", datiRicerca.getCodbarra());
                tipoOperazione = "DnaRich_RicercaPrelieviConCodBarra";
            }
            else if(!datiRicerca.getCUI().isEmpty()){
                parametri.put("CUI", datiRicerca.getCUI());
                tipoOperazione = "DnaRich_RicercaPrelieviConCUI";
            }
            else{
                return;
            }
            
            SearchRequest req = new SearchRequest();
            req.setUuid(datiRicerca.getUuid());
            req.setClient("DnaRichieste");
            req.setTipoOperazione(tipoOperazione);
            req.setStato(StatoOperazione.PENDING);
            req.setUsername(username);
            req.setUserGroups(userGroupsStr);

            searchReqRepo.persist(req);

            TransactionMessageReq message = new TransactionMessageReq(datiRicerca.getUuid(), "DnaRichieste", tipoOperazione, parametri, null, LocalDateTime.now());
            String payload = mapper.writeValueAsString(message);

            OutboxEvent outboxEvent = new OutboxEvent();
            outboxEvent.setAggregateId(datiRicerca.getUuid());
            outboxEvent.setEventData(payload);
            outboxEvent.setStatus(OutboxEvent.OutboxStatus.PENDING);
            outboxEvent.setRetryCount(0);

            outboxEventRepo.persist(outboxEvent);

        }
        catch(Exception e){
            
        }
    }
}
