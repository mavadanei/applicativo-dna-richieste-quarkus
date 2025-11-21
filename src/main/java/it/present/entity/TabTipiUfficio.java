package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "tabtipiufficio")
public class TabTipiUfficio {

    @Id
    @Column(name = "IdTipoUfficio", length = 2, nullable = false)
    private String idTipoUfficio;

    @Column(name = "IdEnte", length = 2)
    private String idEnte;

    @Column(name = "Descrizione", length = 100)
    private String descrizione;
}
