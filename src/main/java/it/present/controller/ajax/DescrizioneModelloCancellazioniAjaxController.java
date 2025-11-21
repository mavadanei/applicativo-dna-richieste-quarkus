package it.present.controller.ajax;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.jboss.logging.Logger;

import it.present.service.DatabaseService;

@Path("/getDescrizioneModelloCancellazioni")
@Produces(MediaType.APPLICATION_JSON)
public class DescrizioneModelloCancellazioniAjaxController {

    private static final Logger log = Logger.getLogger(DescrizioneModelloCancellazioniAjaxController.class);

    @Inject
    DatabaseService database;

    @GET
    public String getDescrizioneModelloCancellazioni(@QueryParam("ID_MODELLO") String idModello) {
        String descrizione = "";
        try {
            descrizione = database.getDescrizioneMotivoCancellazione(idModello);
            if (descrizione == null) {
                descrizione = "";
            }
        } catch (Exception e) {
            log.error("Errore in getDescrizioneModelloCancellazioni", e);
        }
        return descrizione;
    }
}
