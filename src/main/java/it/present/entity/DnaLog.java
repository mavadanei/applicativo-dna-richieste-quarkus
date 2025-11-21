package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_log")
public class DnaLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_log", nullable = false)
    private Integer idLog;

    @Column(name = "cod_rich", nullable = false, precision = 22, scale = 0)
    private java.math.BigDecimal codRich;

    @Column(name = "cod_prel", nullable = false, length = 12)
    private String codPrel;

    @Column(name = "codbarra", nullable = false, length = 7)
    private String codBarra;

    @Column(name = "operazione", nullable = false, length = 200)
    private String operazione;

    @Column(name = "data_oper", nullable = false, columnDefinition = "char(14)")
    private String dataOper;

    @Column(name = "utente", nullable = false, length = 50)
    private String utente;

    @Column(name = "utente_ufficio", length = 150)
    private String utenteUfficio;
}
