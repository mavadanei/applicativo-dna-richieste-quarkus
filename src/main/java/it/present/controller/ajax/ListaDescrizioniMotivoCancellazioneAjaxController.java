package it.present.controller.ajax;

import it.present.dto.ModelloCommonDTO;
import it.present.service.DatabaseService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.jboss.logging.Logger;

import java.util.List;

@Path("/getListaModelloDescrizioniCancellazione")
@Produces(MediaType.APPLICATION_JSON)
public class ListaDescrizioniMotivoCancellazioneAjaxController {

    private static final Logger LOG = Logger.getLogger(ListaDescrizioniMotivoCancellazioneAjaxController.class);

    @Inject
    DatabaseService database;

    @GET
    @Transactional
    public List<ModelloCommonDTO> getListaModelloDescrizioniCancellazione() {
        try {
            return (List<ModelloCommonDTO>) database.getListaCompletaDescrizioniMotivoCancellazione();
        } catch (Exception e) {
            LOG.error("Errore durante il recupero delle descrizioni motivo cancellazione", e);
            return List.of(); // ritorna lista vuota in caso di errore
        }
    }
}
