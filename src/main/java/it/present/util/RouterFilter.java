package it.present.util;

import io.vertx.core.Vertx;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.SessionHandler;
import io.vertx.ext.web.sstore.LocalSessionStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class RouterFilter {

    /**
     * Questo metodo osserva l'inizializzazione del Router di Vert.x
     * e installa il SessionHandler su tutte le rotte.
     */
    public void init(@Observes Router router, Vertx vertx) {
        // 1. Crea uno store per le sessioni in memoria locale.
        LocalSessionStore sessionStore = LocalSessionStore.create(vertx);

        // 2. Crea il gestore delle sessioni (SessionHandler).
        SessionHandler sessionHandler = SessionHandler.create(sessionStore);

        // 3. Applica il gestore a OGNI richiesta in arrivo.
        //    Questa è la riga che risolve il problema: viene eseguita
        //    prima di qualsiasi controller, garantendo che ctx.session()
        //    non sia mai nullo.
        router.route().handler(sessionHandler);
        
        System.out.println("SessionHandler registrato manualmente su tutte le rotte.");
    }
}