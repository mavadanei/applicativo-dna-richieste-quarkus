package it.present.util;

import lombok.Data;
import jakarta.ws.rs.FormParam;

@Data
public class NuovaListaAnagraficaForm {

    @FormParam("uidAna")
    private String uid;
    
    @FormParam("codPrelAna")
    private String codPrelAna;
    
    @FormParam("codBarra")
    private String codBarra;
    
    @FormParam("dataSegnalamento")
    private String dataSegnalamento;
    
    @FormParam("UfficioSegnalamento")
    private String ufficioSegnalamento;
    
    @FormParam("FlagTipoPrelievo")
    private String flagTipoPrelievo;
    
    @FormParam("UfficioLavorazioneAna")
    private String ufficioLavorazioneAna;
    
    @FormParam("MotivoPrelievo")
    private String motivoPrelievo;
    
    @FormParam("UfficioPrelievo")
    private String ufficioPrelievo;
    
    @FormParam("motivoCancellazioneProroga")
    private String motivoCancellazioneProroga;
    
    @FormParam("noteCancellazioneAna")
    private String noteCancellazione;
    
    @FormParam("motivoRipetizionePrelievo")
    private String motivoRipetizionePrelievo;
    
    @FormParam("motivoAnnullamentoPrelievo")
    private String motivoAnnullamentoPrelievo;
    
    @FormParam("codUfficioAG")
    private String codUfficioAG;


    @FormParam("nomeAna")
    private String nomeAna;
    
    @FormParam("cognomeAna")
    private String cognomeAna;
    
    @FormParam("datanascita")
    private String datanascita;
    
    @FormParam("dataprelievo")
    private String dataprelievo;

    
    @FormParam("AFISana")
    private String AFISana;

    @FormParam("CUIana")
    private String CUIana;

    
    @FormParam("uidAna")
    private String dataProvvedimento;
    
    @FormParam("uidAna")
    private String numeroProvvedimento;

}