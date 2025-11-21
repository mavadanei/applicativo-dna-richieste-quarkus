package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_precedenti")
public class DnaPrecedenti {

    @Id
    @Column(name = "cod_rich", nullable = false)
    private Long codRich;

    @Column(name = "codbarra", length = 7, nullable = false)
    private String codBarra;

    @Lob
    @Column(name = "dati_prec", nullable = false, columnDefinition = "longtext")
    private String datiPrec;
}
