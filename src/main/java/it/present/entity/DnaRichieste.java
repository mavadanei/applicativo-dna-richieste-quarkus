package it.present.entity;

import jakarta.persistence.*;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_richieste")
public class DnaRichieste {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_rich", nullable = false)
    private Long codRich;

    @Column(name = "cod_prel", length = 12)
    private String codPrel;

    @Column(name = "codbarra", length = 7)
    private String codBarra;

    @Column(name = "tipo", columnDefinition = "char(1)", nullable = false)
    private String tipo;

    @Column(name = "stato_card", columnDefinition = "char(1)", nullable = false)
    private String statoCard;

    @Column(name = "stato_prec", columnDefinition = "char(1)")
    private String statoPrec;

    @Column(name = "data_rich", columnDefinition = "char(10)")
    private String dataRich;

    @Column(name = "flag_view_rich", columnDefinition = "char(1)")
    private String flagViewRich;

    @Column(name = "flag_view_risp", columnDefinition = "char(1)")
    private String flagViewRisp;

    @Column(name = "flag_canc_prel", columnDefinition = "char(1)")
    private String flagCancPrel;

    @Column(name = "flag_card", columnDefinition = "char(1)", nullable = false)
    private String flagCard;

    @Column(name = "quadr_in", columnDefinition = "char(1)")
    private String quadrIn;

    @Column(name = "quadr_out", columnDefinition = "char(1)")
    private String quadrOut;

    @Column(name = "utente", length = 50)
    private String utente;

    @Column(name = "utente_monitor", length = 50)
    private String utenteMonitor;

    @Column(name = "ufficio_di_lavorazione", length = 150)
    private String ufficioDiLavorazione;

    @Column(name = "ufficio_utente_richiedente", length = 150)
    private String ufficioUtenteRichiedente;

    @Column(name = "nome_utente_richiedente", length = 50)
    private String nomeUtenteRichiedente;

    @Column(name = "cognome_utente_richiedente", length = 50)
    private String cognomeUtenteRichiedente;

    @Column(name = "titolo_utente_richiedente", length = 50)
    private String titoloUtenteRichiedente;

    @Column(name = "nome_utente_lavorazione", length = 50)
    private String nomeUtenteLavorazione;

    @Column(name = "cognome_utente_lavorazione", length = 50)
    private String cognomeUtenteLavorazione;

    @Column(name = "titolo_utente_lavorazione", length = 50)
    private String titoloUtenteLavorazione;

    @Column(name = "note_richiesta", length = 500)
    private String noteRichiesta;

    @Column(name = "note_monitor", length = 500)
    private String noteMonitor;

    @Column(name = "id_motivo_cancellazione", columnDefinition = "char(2)")
    private String idMotivoCancellazione;

    @Column(name = "no_risp")
    private Boolean noRisp;

    @OneToOne(
        mappedBy = "dnaRichieste",
        fetch = FetchType.LAZY,
        cascade = CascadeType.ALL,
        orphanRemoval = true 
    )
    private DnaProtocollo protocollo;

    @OneToOne(
        mappedBy = "dnaRichieste",
        fetch = FetchType.LAZY,
        cascade = CascadeType.ALL,
        orphanRemoval = true 
    )
    private DnaRichiesteAna richiesteAna;

}