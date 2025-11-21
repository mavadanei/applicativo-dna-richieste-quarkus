package it.present.dto;

import java.util.Collection;
import lombok.Data;

@Data
public class ListaRichiesteResponseDTO {

    private Collection<RichiestaDTO> listaRichieste;
    private Integer numRichiesteTotaliDaVisualizzare;

}
