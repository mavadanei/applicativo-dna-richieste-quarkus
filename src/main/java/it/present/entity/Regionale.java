package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "regionale")
public class Regionale {

    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "codprovincia", columnDefinition = "char(2)", nullable = false)
    private String codProvincia;

    @Column(name = "codregionale", columnDefinition = "char(2)", nullable = false)
    private String codRegionale;

    @Column(name = "IdUfficio", length = 4)
    private String idUfficio;
}

