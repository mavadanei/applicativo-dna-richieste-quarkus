package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Immutable;

@Data
@EqualsAndHashCode(callSuper=false)
@Entity
@Table(name = "dna_ufficio_richieste") 
@Immutable // sola lettura
public class DnaUfficioRichiesteView {

    @EmbeddedId
    private DnaUfficioRichiesteViewId id;

    // Questi campi sono già mappati nell'ID, 

    // @Column(name = "ufficio_richiedente")
    // private String ufficioRichiedente;
    
    // @Column(name = "ufficio_lavorazione")
    // private String ufficioLavorazione;

    @Column(name = "provincia")
    private String provincia;

    @Column(name = "regionale")
    private String regionale;
}