package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_richieste_ana")
public class DnaRichiesteAna {

    @Id
    @Column(name = "cod_rich", nullable = false)
    private Long codRich;

    @Column(name = "Nome", length = 40)
    private String nome;

    @Column(name = "Cognome", length = 50)
    private String cognome;

    @Column(name = "Data_Nascita", length = 14)
    private String dataNascita;

    @Column(name = "Ufficio_prelievo", length = 6)
    private String ufficioPrelievo;

    @Column(name = "Data_prelievo", length = 8)
    private String dataPrelievo;

    @Column(name = "Ufficio_segnalamento", length = 250)
    private String ufficioSegnalamento;

    @Column(name = "Data_segnalamento", length = 8)
    private String dataSegnalamento;

    @Column(name = "Motivo_Segnalamento", length = 1100)
    private String motivoSegnalamento;

    @Column(name = "Id_Motivo_Prelievo", length = 6)
    private String idMotivoPrelievo;

    @Column(name = "CUI", length = 7)
    private String cui;

    @Column(name = "CodAfis", length = 7)
    private String codAfis;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "cod_rich")
    private DnaRichieste dnaRichieste;
}
