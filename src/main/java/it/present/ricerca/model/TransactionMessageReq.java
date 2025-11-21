package it.present.ricerca.model;

import java.time.LocalDateTime;
import java.util.*;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;

public record TransactionMessageReq(
    String uuid,
    String client,
    String tipoOperazione,
    Map<String,String> parametri,
    Map<String,String> parametriFS,

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    LocalDateTime timestamp
) {

}
