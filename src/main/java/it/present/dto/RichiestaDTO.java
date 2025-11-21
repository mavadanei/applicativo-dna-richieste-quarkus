package it.present.dto;

import lombok.Data;

@Data
public class RichiestaDTO {

    private String codRich;
    private String codPrel;
    private String tipo;
    private String codTipo;
    private String statoCard;
    private String statoPrec;
    private String dataRich;
    private String codBarra;
    private String flagCancPrel;

    private String pdfRich;
    private String pdfResp;
    
    private String flagCard;
    private String quadrIn;
    private String quadrOut;
    private String operatore;

    private String nome;
    private String cognome;
    private String dataNascita;
    private String dataPrelievo;
    private String ufficioSegnalamento;
    private String motivoSegnalamento;

    public RichiestaDTO() {
    }

    public RichiestaDTO(String statoCard, String flagCard, String tipo) {
        this.statoCard = statoCard;
        this.flagCard = flagCard;
        this.tipo = tipo;
    }
    
}
