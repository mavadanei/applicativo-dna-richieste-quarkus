package it.present.controller.ajax;


import it.present.dto.ListaRichiesteResponseDTO;
import it.present.service.DatabaseService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.jboss.logging.Logger;

@RequestScoped
@Path("/getListaRichiesteAna")
@Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
public class ListaRichiesteAnaAjaxController {

    private static final Logger log = Logger.getLogger(ListaRichiesteAnaAjaxController.class);

    @Inject
    DatabaseService database;

    @GET
    public ListaRichiesteResponseDTO getListaRichiesteAna(@QueryParam("user") String user,
                                                       @QueryParam("amministratore") boolean amministratore,
                                                       @QueryParam("ufficio") String ufficio,
                                                       @QueryParam("offset") int offset,
                                                       @QueryParam("rowCount") int rowCount) {
        ListaRichiesteResponseDTO res = null;
        try {
            res = database.getListaRichAna(user, amministratore, ufficio, offset, rowCount);
        } catch (Exception e) {
            log.error("Errore in getListaRichiesteAna: " + e.getMessage(), e);
        }

        return res;
    }
}
