package it.present.controller;

import it.present.dto.*;
import it.present.pdf.StampaLetteraPDF;
import it.present.service.DatabaseService;
import it.present.util.DnaUtil;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.Session;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

import org.jboss.logging.Logger;

@Path("/")
@RequestScoped
public class ViewPDFLetteraController {

    private static final Logger log = Logger.getLogger(ViewPDFLetteraController.class);

    @Inject
    Template menuTab;

    @Inject
    Template error;

    @Inject
    DatabaseService database;

    @Inject
    StampaLetteraPDF stampaLettera;

    UtenteDTO loggedUser = null;

    @POST
    @Path("/servlet/viewPDFLettera")
    public Response viewPDFLettera(@FormParam("flagAnn") boolean flagAnn,
                                @FormParam("idR") String codRich,
                                @FormParam("tipo") String tipo,
                                @Context RoutingContext ctx) throws Exception {
        Session session = ctx.session();
        if (DnaUtil.sessionExpired(session)) {
            return error(session, "Sessione scaduta, necessario effettuare nuovamente il login.");
        }

        loggedUser = session.get("loggedUser");

        LetteraDTO lettera = new LetteraDTO();
        RichiestaDTO richiesta = new RichiestaDTO();
        String nome;

        ByteArrayOutputStream os = null;

        try{
            String[] dati = database.getPDFLettera(codRich, tipo);

            if (dati != null) {
                if ("rich".equals(tipo)) {
                    lettera = DnaUtil.readLetteraRich(dati[1]);
                } else {
                    lettera = DnaUtil.readLetteraRisp(dati[1]);
                }
                lettera.setCodPrelievo(dati[0]);
                lettera.setTipoLettera(tipo);
            }

            richiesta = database.getDatiRich(codRich);

            database.getDatiRichiedente(lettera, codRich);

            String motivoAnnullamento = database.getMotivoAnnullamentoORipetizione(codRich, "annullamento");

            String motivoRipetizione = database.getMotivoAnnullamentoORipetizione(codRich, "ripetizione");

            lettera.setMotivoAnnullamento(motivoAnnullamento != null ? motivoAnnullamento : "Distruzione DAP");
            lettera.setMotivoRipetizione(motivoRipetizione);

            stampaLettera.setLettera(lettera);
            stampaLettera.setRichiesta(richiesta);

            if(flagAnn)
                os = stampaLettera.generate(true);
            else
                os = stampaLettera.generate(false);
            
            if (os == null) {
                return error(session, "Dati non trovati per generare il PDF.");
            }

            if("rich".equals(tipo))
                nome = "Lettera_Richiesta_nr__" + codRich + ".pdf";
            else
                nome = "Lettera_Risposta_nr__" + codRich + ".pdf";
            
            return Response.ok(os.toByteArray())
                    .type("application/pdf")
                    .header("Content-Disposition", "attachment;filename=" + nome)
                    .build();

        } catch (Exception e) {
            log.error("error: " + e.getMessage(), e);
            return error(session,e.getMessage());
        } finally {
            if (os != null) {
                os.close();
            }
        }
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
