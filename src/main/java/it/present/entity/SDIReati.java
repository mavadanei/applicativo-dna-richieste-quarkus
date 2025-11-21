package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "SDIReati")
public class SDIReati {

    @Id
    @Column(name = "IdReato", length = 6)
    private String idReato;

    @Column(name = "Articolo", length = 10)
    private String articolo;

    @Column(name = "IdNorma", length = 10)
    private String idNorma;

    @Column(name = "Descrizione", length = 200)
    private String descrizione;
}