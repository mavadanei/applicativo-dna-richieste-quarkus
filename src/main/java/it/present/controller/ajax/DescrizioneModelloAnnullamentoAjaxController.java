package it.present.controller.ajax;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.jboss.logging.Logger;

import it.present.service.DatabaseService;

@Path("/getDescrizioneModelloAnnullamenti")
@Produces(MediaType.APPLICATION_JSON)
public class DescrizioneModelloAnnullamentoAjaxController {

    private static final Logger log = Logger.getLogger(DescrizioneModelloAnnullamentoAjaxController.class);

    @Inject
    DatabaseService database;

    @GET
    public String getDescrizioneModelloAnnullamenti(@QueryParam("ID_MODELLO") String idModello) {
        String descrizione = "";
        try {
            descrizione = database.getDescrizioneMotivoAnnullamento(idModello);
            if (descrizione == null) {
                descrizione = "";
            }
        } catch (Exception e) {
            log.error("Errore in getDescrizioneModelloAnnullamento", e);
        }
        return descrizione;
    }
}
