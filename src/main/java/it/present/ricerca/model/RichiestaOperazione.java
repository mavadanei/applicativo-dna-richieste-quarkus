package it.present.ricerca.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public record RichiestaOperazione(
        String queryType,
        boolean queryIsCrypted,
        String queryName,

        // Query SQL con parametri (es: "SELECT * FROM users WHERE id = :userId AND status = :userStatus")
        String querySQL,

        // Mappa dei parametri da sostituire
        @JsonProperty("queryParameters")
        Map<String, String> queryParameters,

        boolean queryMustBeExecuted
) {
    public RichiestaOperazione(
            String queryType,
            String queryName,
            String querySQL,
            Map<String, String> queryParameters
    ) {
        this(queryType, false, queryName, querySQL, queryParameters, true);
    }

}