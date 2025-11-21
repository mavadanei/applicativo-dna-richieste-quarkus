package it.present.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "dna_uffici_ag")
public class DnaUfficiAGView {

    @Id
    @Column(name = "CodUfficio", columnDefinition = "char(6)")  // anche se è una vista, serve un @Id fasullo per far funzionare JPA
    private String codUfficio;

    @Column(name = "DesUfficio", length = 255)
    private String desUfficio;
}
