// package it.present.controller;

// import it.present.bean.LogBean;
// import it.present.bean.Utente;
// import it.present.util.Common;
// import io.smallrye.config.ConfigMapping;
// import jakarta.enterprise.context.RequestScoped;
// import jakarta.inject.Inject;
// import jakarta.servlet.ServletException;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpSession;
// import jakarta.ws.rs.GET;
// import jakarta.ws.rs.Path;
// import jakarta.ws.rs.Produces;
// import jakarta.ws.rs.core.Context;
// import jakarta.ws.rs.core.MediaType;
// import jakarta.ws.rs.core.Response;
// import jakarta.ws.rs.core.UriInfo;
// import jakarta.ws.rs.core.HttpHeaders;
// import io.vertx.ext.web.RoutingContext;

// import org.eclipse.microprofile.config.inject.ConfigProperty;
// import org.jboss.logging.Logger;

// import java.io.IOException;
// import java.net.URI;
// import java.util.*;

// /**
//  * Porting completo dello Spring @Controller in Quarkus RESTEasy Classic,
//  * con supporto a HttpSession, Siteminder e testing locale.
//  */
// @RequestScoped
// @Path("/auth")
// @Produces(MediaType.TEXT_HTML)
// public class AuthController {

//     private static final Logger log = Logger.getLogger(AuthController.class);

//     private static final String LOGGED_USER = "loggedUser";
//     private static final String UFFICI_CONSULTAZIONE = "uffici_consultazione";
//     private static final String UFFICI_CANCELLAZIONE = "uffici_cancellazione";
//     private static final String MOTIVI_PRELIEVO = "motivi_prelievo";

//     /* gruppi operazioni DNA */
//     private static final String AMMINISTRATORE = "AMMINISTRATORE-DNARICH";
//     private static final String UTENTE = "UTENTE-DNARICH";
//     private static final String UTENTEDECODIFICARICH = "UTENTEDECODIFICA-DNARICH";
//     private static final String CODIFICA = "CODIFICA-DNARICH";
//     private static final String DECODIFICA = "DECODIFICA-DNARICH";
//     private static final String MODIFICA = "MODIFICA-DNARICH";
//     private static final String CANCELLAZIONE = "CANCELLAZIONE-DNARICH";
//     private static final String RIPETIZIONE = "RIPETIZIONE-DNARICH";

//     @ConfigProperty(name = "sviluppo")
//     String locale; // "0" = prod/test con header Siteminder; "1" = testing locale

//     @ConfigProperty(name = "helpOffice")
//     String ufficioAiuto;

//     @GET
//     public Response execute(@Context HttpHeaders headers,
//                             @Context UriInfo uriInfo,
//                             @Context RoutingContext ctx) throws IOException, ServletException {
//         String metodo = this.getClass().getName() + ".execute() - ";
//         Map<String, String> headersMap = new HashMap<>();

//         // Lettura degli header
//         headers.getRequestHeaders().forEach((key, values) -> {
//             String value = values != null && !values.isEmpty() ? values.get(0) : null;
//             headersMap.put(key.toLowerCase(), value);
//             log.debugf("%s = %s", key, value);
//         });

//         // Recupero UID e preparazione utente
//         String uid = headersMap.get("sm_universalid");
//         Utente loggedUser = new Utente();
//         List<String> profiliUtente = new ArrayList<>();
//         String goTo = "forward:/listaRichieste";

//         // PRODUZIONE/TEST: Siteminder
//         if ("0".equals(locale)) {
//             if (uid == null) {
//                 log.error(metodo + "Id utente nullo / Non ricevuto da autenticazione utente");
//                 ctx.put("error", "Id utente nullo / Non ricevuto da autenticazione utente");
//                 ctx.put("supporto", "Ritentare Login | " + ufficioAiuto);
//                 return redirect("error");
//             } else {
//                 // parsing gruppi utente da Siteminder
//                 String memberOf = headersMap.get("sm_memberof");
//                 if (memberOf != null) {
//                     String[] groups = memberOf.split("\\^");
//                     for (String group : groups) {
//                         int p = group.indexOf(',');
//                         if (p > 3) {
//                             String g = group.substring(3, p).toUpperCase();
//                             profiliUtente.add(g);
//                             log.debugf("Gruppo utente: %s", g);
//                         }
//                     }
//                 }
//                 loggedUser.setCognome(headersMap.get("sm_cognome"));
//                 loggedUser.setNome(headersMap.get("sm_nome"));
//                 loggedUser.setTitolo(headersMap.get("sm_titolo"));
//                 loggedUser.setIdUfficio(headersMap.get("sm_idufficio"));
//                 // aggiunte forzate
//                 profiliUtente.add(AMMINISTRATORE);
//                 profiliUtente.add(RIPETIZIONE);

//                 log.infof("Utente: %s Riceve parametri da Siteminder: %s %s %s",
//                         uid, loggedUser.getCognome(), loggedUser.getNome(), loggedUser.getIdUfficio());
//             }
//         }

//         // TEST LOCALE
//         if ("1".equals(locale)) {
//             log.debug("Ingresso in sezione testing locale");
//             uid = "Oliverif";
//             loggedUser.setCognome("OLIVERI");
//             loggedUser.setNome("Franco");
//             loggedUser.setTitolo("operatore");
//             loggedUser.setIdUfficio("0013");

//             profiliUtente.add(AMMINISTRATORE);
//             profiliUtente.add(UTENTE);
//             profiliUtente.add(DECODIFICA);
//             profiliUtente.add(CODIFICA);
//             profiliUtente.add(CANCELLAZIONE);
//             profiliUtente.add(MODIFICA);
//             profiliUtente.add(RIPETIZIONE);

//             log.infof("Utente test: %s | %s | %s | %s | %s",
//                     uid, loggedUser.getNome(), loggedUser.getCognome(), loggedUser.getIdUfficio(), loggedUser.getTitolo());
//         }

//         loggedUser.setUsername(uid);
//         loggedUser.setProfili(profiliUtente);

//         // Controlli gruppi e ufficio
//         if (profiliUtente.isEmpty()) {
//             log.error(metodo + "L'utente " + uid + " non è inserito in nessuno dei gruppi abilitati");
//             ctx.put("error", "L'utente " + uid + " non è inserito in nessuno dei gruppi abilitati");
//             ctx.put("supporto", "Verificare i gruppi utente | " + ufficioAiuto);
//             return redirect("error");
//         }
//         if (loggedUser.getIdUfficio() == null || loggedUser.getIdUfficio().isEmpty()) {
//             log.error(metodo + "L'utente " + uid + " non ha configurato nessun ufficio");
//             ctx.put("error", "L'utente " + uid + " non è inserito in nessuno dei gruppi abilitati");
//             ctx.put("supporto", "Verificare i gruppi utente | " + ufficioAiuto);
//             return redirect("error");
//         }

//         // Gestione logout
//         String flgExit = uriInfo.getQueryParameters().getFirst("flgExit");
//         if ("1".equals(flgExit)) {
//             if (ctx.session() != null) {
//                 ctx.session().destroy();
//             }
//             return redirect("logout");
//         }

//         // Creazione sessione se non esistente
//         ctx.session().put(LOGGED_USER, loggedUser);
//         ctx.put("uid", uid);
//         ctx.session().put("uid", uid);

//         // Impostazioni tab default
//         if (Objects.equals(loggedUser.getDecodifica(), 1) && Objects.equals(loggedUser.getCodifica(), 0)
//                 && Objects.equals(loggedUser.getModifica(), 0) && Objects.equals(loggedUser.getCancellazione(), 0)) {
//             ctx.session().put("tabDefault", "0");
//         }
//         if (Objects.equals(loggedUser.getDecodifica(), 0) && Objects.equals(loggedUser.getCodifica(), 1)
//                 && Objects.equals(loggedUser.getModifica(), 1) && Objects.equals(loggedUser.getCancellazione(), 1)) {
//             ctx.session().put("tabDefault", "1");
//         }

//         // In questo esempio omettiamo chiamate al DAO, ma puoi reinserirle se necessarie
//         ctx.session().put(UFFICI_CONSULTAZIONE, new ArrayList<>());
//         ctx.session().put(UFFICI_CANCELLAZIONE, new ArrayList<>());
//         ctx.session().put(MOTIVI_PRELIEVO, new ArrayList<>());
//         ctx.session().put(CODIFICA, profiliUtente);
//         ctx.session().put(DECODIFICA, profiliUtente);
//         ctx.session().put(CANCELLAZIONE, profiliUtente);
//         ctx.session().put(MODIFICA, profiliUtente);

//         // Logging autenticazione
//         Common.scriviFileTrace("dna_Tracing", "dna_Tracing/dna.txt", "Autenticato correttamente", uid);
//         log.infof("Utente: %s accede con grants: | ADMIN: %s | Utente codifica: %s | Utente DECODIFICA: %s",
//                 uid, AMMINISTRATORE, UTENTE, UTENTEDECODIFICARICH);

//         return redirect("/listaRichieste");
//     }

//     private Response redirect(String target) {
//         String location;
//         switch (target) {
//             case "error": location = "/error"; break;
//             case "logout": location = "/logout"; break;
//             case "forward:/listaRichieste": location = "/listaRichieste"; break;
//             default: location = target;
//         }
//         return Response.seeOther(URI.create(location)).build();
//     }
// }
