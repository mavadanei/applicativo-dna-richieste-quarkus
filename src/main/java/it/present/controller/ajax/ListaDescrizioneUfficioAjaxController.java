package it.present.controller.ajax;

import it.present.dto.ModelloCommonDTO;
import it.present.service.DatabaseService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.jboss.logging.Logger;

import java.util.List;

@ApplicationScoped
@Path("/getListaDescrizioneUfficio")
@Produces(MediaType.APPLICATION_JSON)
public class ListaDescrizioneUfficioAjaxController {

    private static final Logger log = Logger.getLogger(ListaDescrizioneUfficioAjaxController.class);

    @Inject
    DatabaseService database;

    @GET
    public List<ModelloCommonDTO> getListaDescrizioneUfficio(@QueryParam("IdUfficio") String IdUfficio) {
        List<ModelloCommonDTO> listaUffici = null;
        try {
            listaUffici = (List<ModelloCommonDTO>) database.getUfficiLavorazione(IdUfficio);
        } catch (Exception e) {
            log.error("Errore durante il recupero della lista uffici: " + e.getMessage(), e);
        }
        return listaUffici;
    }
}
