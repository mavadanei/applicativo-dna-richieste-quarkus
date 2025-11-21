package it.present.controller;

import it.present.dto.*;
import it.present.ricerca.model.*;
import it.present.service.*;
import it.present.util.*;

import com.fasterxml.jackson.core.JsonProcessingException;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.Session;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.time.LocalDate;
import java.util.*;

import org.jboss.logging.Logger;

@Path("/")
@RequestScoped
public class NewRichAnaController {

    private static final Logger log = Logger.getLogger(NewRichAnaController.class);

    private final Integer record4Page = AppGlobals.record4page ;

    Collection<ViewDTO> clUser;

    @Inject
    Template menuTab;

    @Inject
    Template error;

    @Inject
    DatabaseService database;

    UtenteDTO loggedUser = null;

    @POST
    @Path("/newRichAna")
    @Produces(MediaType.TEXT_HTML)
    public Response handlePostRequest(@QueryParam("richAna") String codRichAna,
                                    @QueryParam("operazione") String operazione,
                                    @QueryParam("flagIns") String flagIns,
                                    @QueryParam("flagControlloCheckUser") String flagControlloCheckUser,
                                    @QueryParam("flag_EliminaAna") String flag_EliminaAna,
                                    @BeanParam NuovaListaAnagraficaForm form,
                                    @Context RoutingContext ctx) throws JsonProcessingException {
        Session session = ctx.session();
        if (DnaUtil.sessionExpired(session)) {
            return error(session, "Sessione scaduta, necessario effettuare nuovamente il login.");
        }
        this.loggedUser = (UtenteDTO)session.get("loggedUser");
        try{
            String username = this.loggedUser.getUsername();
            Set<String> groups = loggedUser.getProfili();
            String userGroupsStr = String.join(",", groups);

            if ("1".equals(flagControlloCheckUser)) {
                String uuid = UUID.randomUUID().toString(); // TODO: deve arrivare dal frontend
                String nome = form.getNomeAna().toUpperCase();
                String cognome = form.getCognomeAna().toUpperCase();
                String dataNasc = DnaUtil.converterDate(form.getDatanascita());
                String dataPrel = DnaUtil.converterDate(form.getDataprelievo());
                String codBarra = form.getAFISana();
                String cui = form.getCUIana();
                RicercaAnagraficaDTO datiRicerca = new RicercaAnagraficaDTO(uuid, nome, cognome, dataNasc, dataPrel, codBarra, cui);
                database.saveResearch(datiRicerca, username, userGroupsStr);
            }
            
        }catch(Exception e){
            log.error("error: " + e.getMessage(), e);
            return error(session, e.getMessage());
        }
        return Response.seeOther(URI.create("/")).build();
    }

    private Response error(Session session, String errorMessage){

        TemplateInstance instance = error.data("test",1)
                .data("nowYear",LocalDate.now().getYear())
                .data("sessionId", session.id())
                .data("errorMessage", (errorMessage != null ? errorMessage : "Errore generico" ) )
                .data("loggedUser", session.get("loggedUser"));

        return Response.ok(instance.render())
                        .type(MediaType.TEXT_HTML)
                        .build();
    }


}
