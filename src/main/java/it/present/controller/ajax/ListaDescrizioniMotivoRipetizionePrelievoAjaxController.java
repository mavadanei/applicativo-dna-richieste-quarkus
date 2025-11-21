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

@Path("/getListaCompletaDescrizioniMotivoRipetizione")
@Produces(MediaType.APPLICATION_JSON)
public class ListaDescrizioniMotivoRipetizionePrelievoAjaxController {

    private static final Logger LOG = Logger.getLogger(ListaDescrizioniMotivoRipetizionePrelievoAjaxController.class);

    @Inject
    DatabaseService database;

    @GET
    @Transactional
    public List<ModelloCommonDTO> getListaCompletaDescrizioniMotivoRipetizione() {
        try {
            return (List<ModelloCommonDTO>) database.getListaCompletaDescrizioniMotivoRipetizionePrelievo();
        } catch (Exception e) {
            LOG.error("Errore durante il recupero delle descrizioni motivi ripetizione", e);
            return List.of(); // ritorna lista vuota in caso di errore
        }
    }
}
