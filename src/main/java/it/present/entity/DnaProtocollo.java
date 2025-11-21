package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_protocollo")
public class DnaProtocollo {

    @Id
    @Column(name = "cod_rich", nullable = false)
    private Long codRich;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "cod_rich")
    private DnaRichieste dnaRichieste;

    @Column(name = "cod_prel", length = 12, nullable = false)
    private String codPrel;

    @Lob
    @Column(name = "pdf_rich", columnDefinition = "longtext")
    private String pdfRich;

    @Lob
    @Column(name = "pdf_resp", columnDefinition = "longtext")
    private String pdfResp;
}
