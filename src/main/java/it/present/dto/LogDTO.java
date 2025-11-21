package it.present.dto;

import java.io.Serializable;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.Data;

@Data
@ApplicationScoped
public class LogDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codRich;
    private String codPrel;
    private String codAfis;
    private String utente;
    private String operazione;
    private String note;
    private String nomeUtente;
    private String cognomeUtente;
    private String ufficioRichiedente;
    private String ufficioEvasore;
    private String ufficioEvasoreDesc;
    private String tipoRichiesta;
    private String numeroRichiesta;
    private String gradoOperatore;
    private String MotivoPrelievo;
    private String MotivoCancellazione;
    private boolean autorizzata;
    private String dataSegnalamento = "";

    private String motivoRipetizione;
    private String descrizioneUfficioAG;
    private String dataRichiesta;
    private String dataProvvedimento;
    private String numeroProvvedimento;

    private String motivoAnnullamento;
    private String modelloMotivoAnnullamento;

    private String nomeAna;
    private String cognomeAna;
    private String dataNascita = "(Non registrata su cartaceo)";

    private String nomeEvasore;
    private String cognomeEvasore;
    private String gradoEvasore;
}
