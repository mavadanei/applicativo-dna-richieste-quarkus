package it.present.ricerca.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record MessageRichiestaOperazioneDB(
        @JsonProperty("richiestaOperazioneDB")
        List<RichiestaOperazione> richiestaOperazioneDB
) {}