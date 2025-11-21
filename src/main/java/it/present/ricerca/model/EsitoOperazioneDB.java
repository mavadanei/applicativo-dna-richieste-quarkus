package it.present.ricerca.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record EsitoOperazioneDB(
        @JsonProperty("rispostaQuery")
        List<RispostaQuery> rispostaQuery
) {}