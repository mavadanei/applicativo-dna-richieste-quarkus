package it.present.ricerca.messaging;

import io.smallrye.reactive.messaging.kafka.api.OutgoingKafkaRecordMetadata;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Message;
import org.jboss.logging.Logger;

/**
 * Service per l'invio di messaggi su Kafka
 */
@ApplicationScoped
public class KafkaProducerService {

    private static final Logger LOG = Logger.getLogger(KafkaProducerService.class);

    @Inject
    @Channel("ReqOutRicercaAna")
    Emitter<String> ricercaEmitter;


    /**
     * Invia un messaggio su Kafka
     * 
     * @param uuid la chiave del messaggio (per il partizionamento)
     * @param messageJson il payload JSON del messaggio
     * @return true se l'invio è andato a buon fine, false altrimenti
     */
    public boolean sendMessage(String uuid, String messageJson) {
        try {
            LOG.infof("Invio messaggio Kafka - UUID: %s", uuid);
            
            // Crea metadata con la chiave per il partizionamento
            OutgoingKafkaRecordMetadata<String> metadata = OutgoingKafkaRecordMetadata.<String>builder()
                    .withKey(uuid)
                    .build();

            // Crea il messaggio con metadata
            Message<String> message = Message.of(messageJson)
                    .addMetadata(metadata);

            ricercaEmitter.send(message);

            LOG.infof("Messaggio Ricerca inviato con successo - UUID: %s", uuid);
            
            return true;

        } catch (Exception e) {
            LOG.errorf(e, "Errore durante l'invio del messaggio Kafka - UUID: %s", uuid);
            return false;
        }
    }
}
