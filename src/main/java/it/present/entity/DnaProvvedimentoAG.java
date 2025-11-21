package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_provvedimento_ag")
public class DnaProvvedimentoAG {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dna_provvedimento_ag", nullable = false)
    private Long idDnaProvvedimentoAg;

    @Column(name = "cod_autorita_giudiziaria", length = 150)
    private String codAutoritaGiudiziaria;

    @Column(name = "protocollo_provvedimento", length = 50)
    private String protocolloProvvedimento;

    @Column(name = "data_provvedimento", length = 8, nullable = false)
    private String dataProvvedimento;

    @Column(name = "data_inserimento", length = 8, nullable = false)
    private String dataInserimento;

    @Column(name = "cod_prel", length = 12)
    private String codPrel;

    @Column(name = "CodAfis", length = 7)
    private String codAfis;

    @Column(name = "cod_rich", nullable = false)
    private Long codRich;

    @Column(name = "id_motivo_ripetizione", columnDefinition = "char(2)")
    private String idMotivoRipetizione;
}
