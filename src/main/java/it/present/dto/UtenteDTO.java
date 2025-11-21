package it.present.dto;

import java.util.Set;

import lombok.Getter;
import lombok.Setter;

public class UtenteDTO {

    @Setter
    @Getter
    private String username;

    @Setter
    @Getter
    private String password;

    @Setter
    @Getter
    private String nome;

    @Setter
    @Getter
    private String cognome;

    @Setter
    @Getter
    private String titolo;

    @Setter
    @Getter
    private String IdUfficio;

    @Setter
    @Getter
    private String ufficioDescrizione;

    @Getter
    private Set<String> profili;

    @Setter
    @Getter
    private String messaggioLogin;

    @Setter
    @Getter
    private boolean amministratore;

    @Setter
    @Getter
    private boolean Utente;

    @Setter
    @Getter
    private Integer utentenorisp;

    @Setter
    @Getter
    private Integer utentedecodifica;

    @Setter
    @Getter
    private Integer utentenondecodifica;

    @Setter
    @Getter
    private String code;

    private String AMMINISTRATORE = "AMMINISTRATORE-DNARICH";
    private String UTENTE = "UTENTE-DNARICH";
    private String UTENTENORISP = "UTENTENORISP-DNARICH";
    private String UTENTEDECODIFICARICH = "UTENTEDECODIFICA-DNARICH";

    private String DECODIFICA = "DECODIFICA-DNARICH";
    private String CANCELLAZIONE = "CANCELLAZIONE-DNARICH";
    private String MODIFICA = "MODIFICA-DNARICH";
    private String CODIFICA = "CODIFICA-DNARICH";
    private String RIPETIZIONE = "RIPETIZIONE-DNARICH";


    @Setter
    @Getter
    private Integer decodifica;

    @Setter
    @Getter
    private Integer cancellazione;

    @Setter
    @Getter
    private Integer modifica;

    @Setter
    @Getter
    private Integer codifica;
    @Setter
    @Getter
    private Integer ripetizione;

    public void setProfili(Set<String> profili) {
        this.profili = profili;
        if (profili != null) {

            this.setAmministratore(this.profili.contains(AMMINISTRATORE));

            if (this.profili.contains(DECODIFICA))
                this.setDecodifica(1);
            else
                this.setDecodifica(0);

            if (this.profili.contains(CODIFICA))
                this.setCodifica(1);
            else
                this.setCodifica(0);

            if (this.profili.contains(MODIFICA))
                this.setModifica(1);
            else
                this.setModifica(0);

            if (this.profili.contains(CANCELLAZIONE))
                this.setCancellazione(1);
            else
                this.setCancellazione(0);

            if (this.profili.contains(RIPETIZIONE))
                this.setRipetizione(1);
            else
                this.setRipetizione(0);

            if (this.profili.contains(UTENTE))
                this.setUtentenondecodifica(1);
            else
                this.setUtentenondecodifica(0);

            if (this.profili.contains(UTENTENORISP))
                this.setUtentenorisp(1);
            else
                this.setUtentenorisp(0);

            if (this.profili.contains(UTENTEDECODIFICARICH))
                this.setUtentedecodifica(1);
            else
                this.setUtentedecodifica(0);
        }
    }

}
