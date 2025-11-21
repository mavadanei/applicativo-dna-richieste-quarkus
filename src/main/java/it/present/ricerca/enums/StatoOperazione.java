package it.present.ricerca.enums;

/**
 * Stati possibili di un'operazione di ricerca nel pattern Outbox
 */
public enum StatoOperazione {
    /**
     * Operazione appena creata, in attesa di essere processata
     */
    PENDING,
    
    /**
     * Operazione in fase di elaborazione
     */
    PROCESSING,
    
    /**
     * Messaggio inviato correttamente su Kafka
     */
    SENT,
    
    /**
     * Errore durante l'invio del messaggio
     */
    ERROR,
    
    /**
     * Operazione completata con successo (risposta ricevuta)
     */
    COMPLETED
}
