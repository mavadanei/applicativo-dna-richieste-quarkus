package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_distruzione")
public class DnaDistruzione {

    @Id
    @Column(name = "codprelievo", nullable = false, length = 12)
    private String codPrelievo;

    @Column(name = "codrich", nullable = false)
    private Long codRich;

    @Column(name = "tipizzazione", columnDefinition = "char(2)")
    private String tipizzazione;

    @Column(name = "dataprelievo", nullable = false, columnDefinition = "char(10)")
    private String dataPrelievo;

    @Column(name = "datadistruzione", nullable = false, columnDefinition = "char(10)")
    private String dataDistruzione;

    @Column(name = "dataoperazione", nullable = false, columnDefinition = "char(10)")
    private String dataOperazione;

    @Column(name = "operatore", length = 100)
    private String operatore;
}
