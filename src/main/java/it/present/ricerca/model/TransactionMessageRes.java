package it.present.ricerca.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;

import java.time.LocalDateTime;

public record TransactionMessageRes(
        String uuid,
        String richiedente,

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
        LocalDateTime timestamp,

        @JsonProperty("messageRichiestaOperazioneDB")
        MessageRichiestaOperazioneDB messageRichiestaOperazioneDB,

        @JsonProperty("messageRispostaOperazioneDB")
        MessageRispostaOperazioneDB messageRispostaOperazioneDB,

        // Metadati aggiuntivi da Camel K
        String serviceName,
        String routeId,
        String groupId
) {

}
