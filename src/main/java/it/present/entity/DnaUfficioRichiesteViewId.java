package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;

@Embeddable
@Data
@EqualsAndHashCode
public class DnaUfficioRichiesteViewId implements Serializable {

    @Column(name = "ufficio_richiedente")
    private String ufficioRichiedente;

    @Column(name = "ufficio_lavorazione")
    private String ufficioLavorazione;
}