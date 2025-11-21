package it.present.dto;

import lombok.Data;

@Data
public class ModelloCommonDTO {

    private String idValue;
    private String value;
    private String descrizione;

    public ModelloCommonDTO() {

    }

    public ModelloCommonDTO(String idValue, String value, String descrizione) {
        this.idValue = idValue;
        this.value = value;
        this.descrizione = descrizione;
    }
    
    
}
