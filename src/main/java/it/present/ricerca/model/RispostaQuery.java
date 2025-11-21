package it.present.ricerca.model;

import java.util.List;
import java.util.Optional;

import it.present.dto.PrelievoResponseDTO;

public record RispostaQuery(
        String queryName,
        String esito,
        String descrizioneEsito,
        Optional<String> righeLavorate,
        String sqlCode,
        List<PrelievoResponseDTO> queryResult,
        String nodo
) {

}