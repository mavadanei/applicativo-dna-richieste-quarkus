package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_motivo_cancellazione")
public class DnaMotivoCancellazione {

    @Id
    @Column(name = "id_motivo", nullable = false, columnDefinition = "char(2)")
    private String idMotivo;

    @Column(name = "nome_descrizione", length = 1024, nullable = false)
    private String nomeDescrizione;

    @Column(name = "descrizione", length = 1024, nullable = false)
    private String descrizione;
}
