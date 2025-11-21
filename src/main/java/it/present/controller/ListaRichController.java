package it.present.controller;

import it.present.dto.*;
import it.present.service.DatabaseService;
import it.present.util.AppGlobals;
import it.present.util.DnaUtil;
import it.present.util.NuovaListaAnagraficaForm;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.Session;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDate;
import java.util.*;

import org.jboss.logging.Logger;

@Path("/")
@RequestScoped
public class ListaRichController {

    private static final Logger log = Logger.getLogger(ListaRichController.class);

    private final String UFFICI_CONSULTAZIONE = "uffici_consultazione";
    private final String UFFICI_CANCELLAZIONE = "uffici_cancellazione";

    /* gruppi operazioni DNA */
    private final String AMMINISTRATORE = "AMMINISTRATORE-DNARICH";
    private final String UTENTE = "UTENTE-DNARICH";
    // OF Step 1: Setto una stringa ulteriore per la gestione del nuovo gruppo
    private final String UTENTEDECODIFICARICH = "UTENTEDECODIFICA-DNARICH";
    /* gruppi operazioni DNA */
    private final String CODIFICA = "CODIFICA-DNARICH";
    private final String DECODIFICA = "DECODIFICA-DNARICH";
    private final String MODIFICA = "MODIFICA-DNARICH";
    private final String CANCELLAZIONE = "CANCELLAZIONE-DNARICH";
    private final String RIPETIZIONE = "RIPETIZIONE-DNARICH";

    private final Integer record4Page = AppGlobals.record4page ;

    String uid = "oliverif";

    @Inject
    Template menuTab;

    @Inject
    Template error;

    @Inject
    DatabaseService database;

    UtenteDTO loggedUser = null;

    @GET
    @Path("/")
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance handleGetRequest(@Context RoutingContext ctx) {
        
        Session session = ctx.session();

        prepareLoggedUser();

        session.put("uid", uid);
        session.put("loggedUser", loggedUser);
        if (DnaUtil.sessionExpired(session)) {
            return error(session.id(), "Sessione scaduta, necessario effettuare nuovamente il login.");
        }
        
        return prepareAndRenderPage(session);
    }


    @POST
    @Path("/")
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance handlePostRequest(@QueryParam("elimina") String flgElimina,
                                            @QueryParam("rich") String codRich,
                                            @QueryParam("codPrelEl") String codPrelEl,
                                            @QueryParam("daRich") String daRich,
                                            @QueryParam("aRich") String aRich,
                                            @QueryParam("daData") String daData,
                                            @QueryParam("aData") String aData,
                                            @Context RoutingContext ctx) {
        Session session = ctx.session();
        if (DnaUtil.sessionExpired(session)) {
            return error(session.id(), "Sessione scaduta, necessario effettuare nuovamente il login.");
        }

        this.loggedUser = (UtenteDTO) session.get("loggedUser");

        String sessionId = (session != null ? session.id() : "no-session");
        
        if("1".equals(flgElimina)) {
            int righeModificate = database.upViewRich(codRich, "R", "0", codPrelEl, daRich, aRich, daData, aData, uid);
            if(righeModificate < 1)
                return error(sessionId, "Errore durante l'archiviazione della richiesta.");
        }

        return prepareAndRenderPage(session);

    }

    private void prepareLoggedUser(){

        Set<String> profiliUtente = new HashSet<>();
        profiliUtente.add(AMMINISTRATORE);
        profiliUtente.add(UTENTE);
        profiliUtente.add(CODIFICA);
        profiliUtente.add(DECODIFICA);
        profiliUtente.add(MODIFICA);
        profiliUtente.add(CANCELLAZIONE);
        profiliUtente.add(RIPETIZIONE);

        
        this.loggedUser = new UtenteDTO();
        this.loggedUser.setCognome("Oliveri");
        this.loggedUser.setNome("Franco");
        this.loggedUser.setTitolo("operatore");
        this.loggedUser.setIdUfficio("0013");
        this.loggedUser.setUsername(uid);
        this.loggedUser.setMessaggioLogin("Utente connesso");
        this.loggedUser.setUfficioDescrizione("GABINETTO INTERREGIONALE DI POLIZIA SCIENTIFICA - ANCONA");
        this.loggedUser.setProfili(profiliUtente);

    }

    private TemplateInstance prepareAndRenderPage(@Context Session session ){
        
        ListaRichiesteResponseDTO listaRichiesteResponse = database.getListaRich(uid, loggedUser.isAmministratore(), loggedUser.getIdUfficio(), 0, record4Page);
        ListaRichiesteResponseDTO listaRichiesteResponseAna = database.getListaRichAna(uid, loggedUser.isAmministratore(), loggedUser.getIdUfficio(), 0, record4Page);
        
        Collection<ViewDTO> user = new ArrayList<>();

        NuovaListaAnagraficaForm nuovaListaAnagraficaForm = new NuovaListaAnagraficaForm();
        nuovaListaAnagraficaForm.setUid(uid);

        List<String> motivi_prelievo = new ArrayList<String>();

        String token = session != null ? session.get("TOKEN") : null;

        return menuTab.data("nowYear", LocalDate.now().getYear())
                    .data("error", "errore generico")
                    .data("supporto", "Ritentare Login | Supporto")
                    .data("uid",uid)
                    .data("loggedUser", loggedUser)
                    .data("loggedUser_Username", loggedUser.getUsername())
                    .data("loggedUser_Amministratore", loggedUser.isAmministratore())
                    .data("loggedUser_IdUfficio", loggedUser.getIdUfficio())
                    .data("loggedUser_UtenteNoRisp", loggedUser.getUtentenorisp())
                    .data("code", loggedUser.getCode())
                    .data("tabDefault", "0")
                    .data("msg", "Sessione scaduta,  necessario effettuare nuovamente il login")
                    .data("list4Paging", listaRichiesteResponse.getListaRichieste())
                    .data("numRichDaVisualizzare", listaRichiesteResponse.getNumRichiesteTotaliDaVisualizzare())
                    .data("list4PagingAna", listaRichiesteResponseAna.getListaRichieste())
                    .data("numRichDaVisualizzareAna", listaRichiesteResponseAna.getNumRichiesteTotaliDaVisualizzare())
                    .data("comuni","Lista comuni")
                    .data("AFISana","")
                    .data("CUIana", "")
                    .data("nomeAna", "")
                    .data("cognomeAna","")
                    .data("UserList", user)
                    .data("esito","0")
                    .data("count", "0")
                    .data("msgAna", "")
                    .data("nuovaListaAnagraficaForm", nuovaListaAnagraficaForm)
                    .data("motivi_prelievo", motivi_prelievo)
                    .data("tokenKey","org.apache.struts.action.TOKEN")
                    .data("tokenValue", token);
    }

    private TemplateInstance error(String sessionId, String errorMessage){

        return error.data("test",1)
                .data("nowYear",LocalDate.now().getYear())
                .data("sessionId", sessionId)
                .data("errorMessage", (errorMessage != null ? errorMessage : "Errore generico" ) )
                .data("loggedUser", loggedUser);
    }

}
