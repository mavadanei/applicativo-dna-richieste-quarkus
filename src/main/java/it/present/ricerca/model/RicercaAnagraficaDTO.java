package it.present.ricerca.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO per la richiesta di ricerca dall'FE
 */
@Data
public class RicercaAnagraficaDTO {

    @NotBlank(message = "UUID è obbligatorio")
    @Size(min = 36, max = 36, message = "UUID deve essere di 36 caratteri")
    private String uuid;

    @Pattern(regexp = "^[A-Za-z0-9]{7}$", message = "Nome deve contenere solo caratteri alfanumerici")
    private String nome;

    @Pattern(regexp = "^[A-Za-z0-9]{7}$", message = "Cognome deve contenere solo caratteri alfanumerici")
    private String cognome;
    
    @Pattern(regexp = "^[0-9]{8}$", message = "DataNascita deve essere in formato AAAAMMGG")
    private String dataNascita;

    @Pattern(regexp = "^[0-9]{8}$", message = "DataPrelievo deve essere in formato AAAAMMGG")
    private String dataPrelievo;

    @Size(min = 7, max = 7, message = "Codbarra deve essere di 7 caratteri")
    @Pattern(regexp = "^[A-Za-z0-9]{7}$", message = "Codbarra deve contenere solo caratteri alfanumerici")
    private String codbarra;

    @Size(min = 7, max = 7, message = "CUI deve essere di 7 caratteri")
    @Pattern(regexp = "^[A-Za-z0-9]{7}$", message = "CUI deve contenere solo caratteri alfanumerici")
    private String CUI;

    public RicercaAnagraficaDTO(String uuid, String nome, String cognome, String dataNasc, String dataPrel, String codBarra, String cui){
        this.uuid = uuid;
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNasc;
        this.dataPrelievo = dataPrel;
        this.codbarra = codBarra;
        this.CUI = cui;
    }
}