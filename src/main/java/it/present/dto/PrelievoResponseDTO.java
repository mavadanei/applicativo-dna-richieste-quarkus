package it.present.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO per il risultato di una singola riga della query.
 */
public record PrelievoResponseDTO(

    @JsonProperty("CODPRELIEVO") 
    String codPrelievo,
    
    @JsonProperty("CODBARRA") 
    String codBarra,

    @JsonProperty("COGNOME") 
    String cognome,

    @JsonProperty("NOME") 
    String nome,

    @JsonProperty("DATANASC") 
    String dataNasc,

    @JsonProperty("CODUFFPREL") 
    String codUffprel,

    @JsonProperty("DESCUFFPREL")
    String descUffPrel,

    @JsonProperty("CODMOTIVCONV")
    String codMotivConv,

    @JsonProperty("DESCMOTIVCONV")
    String descMotivConv,

    @JsonProperty("TIPO")
    String tipo,

    @JsonProperty("DATAPREL") 
    String dataPrel,

    @JsonProperty("OPERAZIONE")
    String operazione

) {

}