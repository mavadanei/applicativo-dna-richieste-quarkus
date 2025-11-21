package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_foto")
public class DnaFoto {

    @Id
    @Column(name = "cod_rich", nullable = false)
    private Integer codRich;

    @Column(name = "codbarra", columnDefinition = "char(7)")
    private String codBarra;

    @Lob
    @Column(name = "foto", columnDefinition = "longtext")
    private String foto;
}
