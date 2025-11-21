package it.present.dto;

import lombok.Data;

@Data
public class LetteraDTO {

    private String titolo;

    private String testo;

    private String codPrelievo;

    private String nomeRichiedente;

    private String cognomeRichiedente;

    private String ufficioRichiedente;

    private String titoloRichiedente;

    private String tipoLettera;

    private String tipoRichiesta;

    private String ufficioEvasore;
    //valori che permettono di settare la lettera nel caso di richiesta di tipo A=Anagrafica

    private String nomeAna;

    private String cognomeAna;

    private String dataConvalida;

    private String dataNascita;

    private String motivoRipetizione;

    private String motivoAnnullamento;
}
