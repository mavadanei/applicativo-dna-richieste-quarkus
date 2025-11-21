package it.present.ricerca.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record MessageRispostaOperazioneDB(
        @JsonProperty("esitoOperazioneDB")
        List<EsitoOperazioneDB> esitoOperazioneDB
) {}