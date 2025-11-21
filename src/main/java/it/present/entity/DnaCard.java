package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
@Entity
@Table(name = "dna_card")
public class DnaCard {

    @Id
    @Column(name = "cod_rich", nullable = false)
    private Long codRich;

    @Column(name = "codbarra", length = 7, nullable = false)
    private String codBarra;

    @Lob
    @Column(name = "dati_card", nullable = false, columnDefinition = "longtext")
    private String datiCard;
}
