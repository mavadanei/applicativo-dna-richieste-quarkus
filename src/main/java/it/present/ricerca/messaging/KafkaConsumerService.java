package it.present.ricerca.messaging;

import it.present.ricerca.service.InboxService;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.smallrye.reactive.messaging.kafka.api.IncomingKafkaRecordMetadata;
import io.smallrye.common.annotation.Blocking;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Message;
import org.jboss.logging.Logger;

import java.util.concurrent.CompletionStage;

/**
 * Consumer Kafka per ricevere le risposte dal ServizioRicerca
 * Gestisce idempotenza e commit manuale
 */
@ApplicationScoped
public class KafkaConsumerService {

    private static final Logger LOG = Logger.getLogger(KafkaConsumerService.class);

    @Inject
    InboxService inboxService;

    @Inject
    ObjectMapper objectMapper;


    /**
     * Consuma messaggi dal topic di risposta ricerca
     * Pattern Inbox: delega il processamento all'InboxService per idempotenza
     */
    @Incoming("ResInRicercaAna")
    @SuppressWarnings("unchecked")
    @Blocking
    public CompletionStage<Void> consumeResponse(Message<String> message) {
        try {
            String payload = message.getPayload();
            
            // Recupera metadata Kafka
            IncomingKafkaRecordMetadata<String, String> metadata = message.getMetadata(IncomingKafkaRecordMetadata.class)
                    .orElseThrow(() -> new RuntimeException("Metadata Kafka non disponibile"));
            
            String messageId = metadata.getKey();
            long offset = metadata.getOffset();
            int partition = metadata.getPartition();
            
            LOG.infof("Ricevuto messaggio Kafka Ricerca - MessageId: %s, Partition: %d, Offset: %d", 
                     messageId, partition, offset);

            // Processa tramite InboxService (idempotente)
            inboxService.processInboxEvent(
                messageId,
                payload
            );

            // ACK solo dopo successo transazione DB
            return message.ack();

        } catch (Exception e) {
            LOG.errorf(e, "Errore durante il processamento del messaggio Kafka Ricerca");
            // NACK - il messaggio verrà riprocessato
            return message.nack(e);
        }
    }

}
