package it.present.dto;

import java.io.Serializable;
import lombok.Data;

/**
 * Bean utilizzato per la visualizzazione del risultato
 */
@Data
public class ViewDTO implements Serializable {

    private static final long serialVersionUID = 6987785553248516709L;

    private String Esito;
    private String Count;
    private String CodPrel;
    private String CodBarra;
    private String Cognome;
    private String Nome;
    private String DataNasc;
    private String CodUffprel;
    private String DescUffprel;
    private String CodMotivConv;
    private String DescMotivConv;
    private String Tipo;
    private String DataPrel;

    /*
     * R=Decodifica,
     * A=Codifica,
     * M=modifica motivo prelievo,
     * P=modifica motivo proroga,
     * D=cancellazione prelievo,
     * E=cancellazione proroga,
     * I=Ripetizione prelievo,
     * J=Annullamento prelievo
     */
    private String Operazione;

    private String id_motivo_cancellazione;
    private String Utente;

    private String NomeRichiedente;
    private String CognomeRichiedente;
    private String TitoloRichiedente;
    private String UfficioRichiedente;
    private String UfficioLavorazione;

    private Integer NoRisp;

    private String id_motivo_ripetizione;
    private String cod_ufficio_AG;
    private String dataRichiesta;
    private String dataProvvedimento;
    private String numeroProvvedimento;

    private String id_motivo_annullamento;
}
