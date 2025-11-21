package it.present.form;

import lombok.Data;
import jakarta.ws.rs.FormParam;

@Data
public class NuovaListaAnagraficaForm {

    @FormParam("uid")
    private String uid;

    @FormParam("codPrelAna")
    private String codPrelAna;

    @FormParam("codBarra")
    private String codBarra;

    @FormParam("dataSegnalamento")
    private String dataSegnalamento;

    @FormParam("UfficioSegnalamento")
    private String UfficioSegnalamento;

    @FormParam("FlagTipoPrelievo")
    private String FlagTipoPrelievo;

    @FormParam("UfficioLavorazioneAna")
    private String UfficioLavorazioneAna;

    @FormParam("MotivoPrelievo")
    private String MotivoPrelievo;

    @FormParam("UfficioPrelievo")
    private String UfficioPrelievo;

    @FormParam("motivoCancellazioneProroga")
    private String motivoCancellazioneProroga;

    @FormParam("noteCancellazione")
    private String noteCancellazione;

    @FormParam("motivoRipetizionePrelievo")
    private String motivoRipetizionePrelievo;

    @FormParam("codUfficioAG")
    private String codUfficioAG;

    @FormParam("motivoAnnullamentoPrelievo")
    private String motivoAnnullamentoPrelievo;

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

    private String dataProvvedimento;

    private String numeroProvvedimento;

}