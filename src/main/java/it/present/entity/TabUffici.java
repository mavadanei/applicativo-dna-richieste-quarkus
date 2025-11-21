package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "tabuffici")
public class TabUffici {

    @Id
    @Column(name = "IDUfficio", length = 8, nullable = false)
    private String idUfficio;

    @Column(name = "Descrizione", length = 150)
    private String descrizione;

    @Column(name = "IdComune", length = 4)
    private String idComune;

    @Column(name = "IdTipoUfficio", length = 50)
    private String idTipoUfficio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdTipoUfficio", referencedColumnName = "IdTipoUfficio", insertable = false, updatable = false)
    private TabTipiUfficio tipoUfficio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdComune", referencedColumnName = "CodComune", insertable = false, updatable = false)
    private Comune comune;

}
