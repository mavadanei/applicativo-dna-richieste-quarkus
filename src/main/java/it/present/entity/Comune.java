package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
@Entity
@Table(name = "comune")
public class Comune {

    @Id
    @Column(name = "CodComune", length = 4, nullable = false)
    private String codComune;

    @Column(name = "Descrizione", length = 50)
    private String descrizione;

    @Column(name = "CodProv", length = 2)
    private String codProv;
}
