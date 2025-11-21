package it.present.util;

import io.quarkus.qute.TemplateGlobal;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AppGlobals {

    @TemplateGlobal
    public final static Integer quadratura_ParentRunner_fixedDelay_in_milliseconds = 60000; // ELIMINARE

    @TemplateGlobal
    //Link Cambio Password
    public final static String link_cambiopassword = "https://servizi.afis.interno.it/cambiopassword/"; // ???

    @TemplateGlobal
    // ???
    public final static String location_href = "https://servizi.afis.interno.it/cambiopassword/";

    @TemplateGlobal
    // OF Implementazione url logout applicativo in properties
    public final static String urlLogOff = "/logoutdnarichieste.html";

    @TemplateGlobal
    public final static String urlPageLogOff = "/jsp/logout.jsp";

    @TemplateGlobal
    // Nome contesto (nel caso volessero cambiarlo in futuro)
    public final static String contextName = "Gestione Prelievo DNA";

    @TemplateGlobal
    // Nome applicativo
    public final static String appName = "Portale Richieste";

    @TemplateGlobal
    public final static String appVersion = "20252908000000";

    @TemplateGlobal
    // Ministero
    public final static String dealer = "Ministero dell'Interno - Dipartimento di Pubblica Sicurezza - Direzione Centrale per la Polizia Scientifica e la Sicurezza Cibernetica - Servizio di Polizia Scientifica Divisione II";
    
    @TemplateGlobal
    // Ufficio da contattare
    public final static String helpOffice = "Contattare l'Amministratore di Sistema";

    @TemplateGlobal
    // Msg cancellazione con proroga
    public final static String msgCancPrelConProroga = "Il prelievo DNA indicato non pu&ograve; essere cancellato in quanto &egrave; presente almeno una proroga della sua validit&agrave;.<br/>Si prega di esporre la richiesta con nota formale da inviare a:<br/><br/>Ministero dell'Interno - Dipartimento della Pubblica Sicurezza<br/>Direzione Centrale per la Polizia Scientifica e la Sicurezza Cibernetica della Polizia di Stato<br/>Servizio Polizia Scientifica - II Divisione - Roma<br/><br/>Ministero dell'Interno - Dipartimento della Pubblica Sicurezza<br/>Direzione Centrale della Polizia Criminale<br/>Servizio per il Sistema Informativo Interforze - IV Divisione - Roma<br/><br/>Ministero della Giustizia - Dipartimento dell'Amministrazione Penitenziaria<br/>Direzione Generale dei Detenuti e del Trattamento<br/>Ufficio VI - Laboratorio Centrale banca dati DNA - Roma";

    @TemplateGlobal
    public final static String prelievo = "Richiesta per codice prelievo";

    @TemplateGlobal
    public final static String anagrafica = "Richiesta per dati anagrafici";

    @TemplateGlobal
    // #tempo archiviazione richieste
    public final static String tempoarchivia = "trenta giorni";

    @TemplateGlobal
    // label & pulsanti
    public final static String codiceprelievoAlt = "Inserisci un carattere per utilizzare La Guida in Linea contestuale";

    /* ---------- OP. DECODIFICA PRELIEVO ---------- */
    @TemplateGlobal
    public final static String decodifica = "Richiesta di decodifica prelievo";

    @TemplateGlobal
    public final static String decodificaHome = "Decodifica prelievo";

    @TemplateGlobal
    public final static String decodificaAlt = "Decodifica il codice prelievo";

    @TemplateGlobal
    public final static String decodificaInvio = "Invia Richiesta di decodifica";

    @TemplateGlobal
    public final static String RichDecodifica = "Richiesta di Decodifica";

    @TemplateGlobal
    public final static String InserimentoDeco1 = "Inserimento di una Richiesta di Decodifica (1 di 3)";

    @TemplateGlobal
    public final static String InserimentoDeco2 = "Inserimento dell'ufficio di lavorazione (2 di 3)";

    @TemplateGlobal
    public final static String InserimentoDeco3 = "Risposta ricevuta (3 di 3)";

    /* --------------------------------------------- */

    /* ---------- OP. CODIFICA PRELIEVO ---------- */
    @TemplateGlobal
    public final static String codifica = "Richiesta di codifica prelievo";

    @TemplateGlobal
    public final static String codificaHome = "Codifica prelievo";

    @TemplateGlobal
    public final static String codificaAlt = "Codifica il codice prelievo";

    @TemplateGlobal
    public final static String InviaRichiestaCodifica = "Invia Richiesta Codifica";

    @TemplateGlobal
    public final static String RichCodifica = "Richiesta di Codifica";

    @TemplateGlobal
    public final static String InserimentoCodi1 = "Inserimento di una Richiesta di Codifica (1 di 4)";

    @TemplateGlobal
    public final static String InserimentoCodi2 = "Selezione del/dei risultati (2 di 4)";

    @TemplateGlobal
    public final static String InserimentoCodi3 = "Inserimento dell'ufficio di lavorazione (3 di 4)";

    @TemplateGlobal
    public final static String InserimentoCodi4 = "Risposta ricevuta (4 di 4)";

    /* ------------------------------------------- */

    /* ---------- OP. CANCELLAZIONE PRELIEVO ---------- */

    @TemplateGlobal
    public final static String cancellazione = "Richiesta di cancellazione prelievo";

    @TemplateGlobal
    public final static String cancellazioneHome = "Cancellazione prelievo";

    @TemplateGlobal
    public final static String cancellazioneAlt = "Cancella il codice prelievo";

    @TemplateGlobal
    public final static String cancellazioneInvio = "Invia Richiesta di cancellazione";

    @TemplateGlobal
    public final static String RichCanc = cancellazione;

    @TemplateGlobal
    public final static String InserimentoCanc1 = "Inserimento di una Richiesta di Cancellazione Prelievo (1 di 3)";

    @TemplateGlobal
    public final static String InserimentoCanc2 = "Inserimento dell'ufficio di lavorazione (2 di 3)";

    @TemplateGlobal
    public final static String InserimentoCanc3 = "Risposta ricevuta (3 di 3)";

    /* ------------------------------------------------ */

    /* ---------- OP. CANCELLAZIONE PROROGA ---------- */

    @TemplateGlobal
    public final static String RichCancPro = "Richiesta di cancellazione Proroga";

    @TemplateGlobal
    public final static String RichCancProroga = RichCancPro;

    @TemplateGlobal
    public final static String CancellazioneProroga = "Cancellazione Proroga";

    @TemplateGlobal
    public final static String InserimentoCancPro1 = "Inserimento di una Richiesta di Cancellazione Proroga (1 di 4)";

    @TemplateGlobal
    public final static String InserimentoCancPro2 = "Selezione dei risultati (2 di 4)";

    @TemplateGlobal
    public final static String InserimentoCancPro3 = "Inserimento dell'ufficio di lavorazione (3 di 4)";

    @TemplateGlobal
    public final static String InserimentoCancPro4 = "Risposta ricevuta (4 di 4)";

    /* ----------------------------------------------- */

    /* ---------- OP. ANNULLAMENTO PRELIEVO ---------- */

    @TemplateGlobal
    public final static String annullamento = "Richiesta di annullamento prelievo";

    @TemplateGlobal
    public final static String annullamentoHome = "Annullamento prelievo";

    @TemplateGlobal
    public final static String annullamentoAlt = "Annulla il codice prelievo";

    @TemplateGlobal
    public final static String annullamentoInvio = "Invia Richiesta di annullamento";

    @TemplateGlobal
    public final static String InviaRichiestaAnnullamento = "Invia Richiesta Annullamento";

    @TemplateGlobal
    public final static String RichAnn = "Richiesta di annullamento Prelievo";

    @TemplateGlobal
    public final static String RichAnnullamento = "Richiesta di annullamento Prelievo";

    @TemplateGlobal
    public final static String InserimentoAnn1 = "Inserimento di una Richiesta di Annullamento Prelievo (1 di 3)";

    @TemplateGlobal
    public final static String InserimentoAnn2 = "Selezione dell'ufficio di lavorazione e motivo prelievo (2 di 3)";

    @TemplateGlobal
    public final static String InserimentoAnn3 = "Risposta ricevuta (3 di 3)";

    /* ----------------------------------------------- */

    /* ---------- OP. MODIFICA CONVALIDA ---------- */

    @TemplateGlobal
    public final static String RichModificaConvalida = "Richiesta di modifica Motivo della convalida";

    @TemplateGlobal
    public final static String InserimentoModiCon1 = "Inserimento Richiesta di Modifica del motivo della convalida (1 di 4)";

    @TemplateGlobal
    public final static String InserimentoModiCon2 = "Selezione del/dei risultati (2 di 4)";

    @TemplateGlobal
    public final static String InserimentoModiCon3 = "Inserimento dell'ufficio di lavorazione (3 di 4)";

    @TemplateGlobal
    public final static String InserimentoModiCon4 = "Risposta ricevuta (4 di 4)";

    @TemplateGlobal
    public final static String ModificaMotivoConvalida = "Modifica motivo della convalida";

    /* -------------------------------------------- */

    /* ---------- OP. RIPETIZIONE PRELIEVO ---------- */

    @TemplateGlobal
    public final static String RichRipetizione = "Richiesta di ripetizione Prelievo";

    @TemplateGlobal
    public final static String InserimentoRipeti1 = "Inserimento di una Richiesta di ripetizione prelievo (1 di 5)";

    @TemplateGlobal
    public final static String InserimentoRipeti2 = "Selezione del/dei risultati (2 di 5)";

    @TemplateGlobal
    public final static String InserimentoRipeti3 = "Inserimento dell'ufficio di lavorazione (3 di 5)";

    @TemplateGlobal
    public final static String InserimentoRipeti4 = "Inserimento dati del provvedimento di Autorit&agrave; Giudiziaria (4 di 5)";

    @TemplateGlobal
    public final static String InserimentoRipeti5 = "Risposta ricevuta (5 di 5)";

    @TemplateGlobal
    public final static String InviaRichiestaRipetizione = "Invia Richiesta Ripetizione";

    /* ---------------------------------------------- */

    @TemplateGlobal
    public final static String invio = "Si, invia la richiesta";

    @TemplateGlobal
    public final static String procIno = "Procedura di inoltro";

    @TemplateGlobal
    public final static String ricerca = "Ricerca";

    /* ---------- ICONE STATO RICHIESTE / CARTELLINI / PRECEDENTI ---------- */

    @TemplateGlobal
    public final static String Ricerca = "<i class='fa fa-search fa-2x verde' aria-hidden='true'></i>&nbsp;";

    @TemplateGlobal
    public final static String richAttesaQuadratura = "<i class='fa fa-hourglass fa-lg giallo' aria-hidden='true' title='Stato Richiesta: Attesa Quadratura automatica'></i>";

    @TemplateGlobal
    public final static String richInoltrata = "<i class='fa fa-envelope fa-lg giallo' aria-hidden='true' title='Stato Richiesta: Inoltrata'></i>";

    @TemplateGlobal
    public final static String richEvasa = "<i class=\"fa fa-envelope-open fa-lg verde\" aria-hidden='true' title='Stato Richiesta: Evasa'></i>";

    @TemplateGlobal
    public final static String richNonEvasa = "<i class='fa fa-envelope fa-lg rosso' title='Stato Richiesta: Rifiutata' aria-hidden='true'></i>";

    @TemplateGlobal
    public final static String richBloccata = "<i class='fa fa-ban fa-lg rosso' title='Stato Richiesta: Bloccata' aria-hidden='true'></i>";

    @TemplateGlobal
    public final static String cartAttesaQuadratura = "<i class='fa fa-hourglass fa-lg giallo' aria-hidden='true' title='Stato Richiesta: Attesa Quadratura automatica'></i>"; //no usages

    @TemplateGlobal
    public final static String cartInoltrata = "<i class='fa fa-address-card-o fa-lg giallo' aria-hidden='true' title='Richiesta dati Cartellino: Inoltrata'></i>";

    @TemplateGlobal
    public final static String cartEvasa = "<i class=\"fa fa-address-card fa-lg verde\" aria-hidden=\"true\" title='Richiesta dati Cartellino: Evasa'></i>";

    @TemplateGlobal
    public final static String cartNonEvasa = "<i class='fa fa-address-card fa-lg rosso' title='Richiesta dati Cartellino: Rifiutata' aria-hidden='true'></i>";

    @TemplateGlobal
    public final static String cartBloccata = "<i class='fa fa-ban fa-lg rosso' title='Richiesta dati Cartellino: Bloccata' aria-hidden='true'></i>";

    @TemplateGlobal
    public final static String precAttesaQuadratura = "<i class='fa fa-hourglass fa-lg giallo' aria-hidden='true' title='Stato Richiesta: Attesa Quadratura automatica'></i>";

    @TemplateGlobal
    public final static String precInoltrata = "<i class='fa fa-address-book-o fa-lg giallo' aria-hidden='true' title='Richiesta dati Precedenti: Inoltrata'></i>";

    @TemplateGlobal
    public final static String precEvasa = "<i class=\"fa fa-address-book fa-lg verde\" aria-hidden=\"true\" title='Richiesta dati Precedenti: Disponibili'></i>";

    @TemplateGlobal
    public final static String precNonEvasa = "<i class='fa fa-address-book fa-lg rosso' title='Richiesta dati Precedenti: non Disponibili' aria-hidden='true'></i>";

    @TemplateGlobal
    public final static String precBloccata = "<i class='fa fa-ban fa-lg rosso' title='Richiesta dati Precedenti: Bloccata' aria-hidden='true'></i>";

    @TemplateGlobal
    public final static String datoAssente = "<i class='fa fa-question fa-lg rosso' title='Dato: Non presente' aria-hidden='true'></i>";

    @TemplateGlobal
    public final static String pdfLettere = "<i class='fa fa-download fa-lg verde' aria-hidden='true' title='Consulta lettera'></i>";

    @TemplateGlobal
    public final static String pdfDati = "<i class='fa fa-download fa-lg blu' aria-hidden='true' title='Consulta documenti cartellino / precedenti'></i>";

    @TemplateGlobal
    public final static String iconaHelp = "<i class='fa fa-info fa-2x verde' aria-hidden='true' title='Informazioni utili'></i>&nbsp;";

    @TemplateGlobal
    public final static String azione = "<i class='fa fa-arrow-circle-o-right fa-2x verde' aria-hidden='true'></i>&nbsp;";

    /* --------------------------------------------------------------------- */

    @TemplateGlobal
    // Nome applicativo MONITOR (si ripete sei milioni di volte)
    public final static String AppMon = "<u>applicazione MONITOR</u>";

    @TemplateGlobal
    public final static String Generico1 = "Le richieste";

    @TemplateGlobal
    public final static String Generico2 = "Le operazioni";

    @TemplateGlobal
    public final static String Generico3 = "La guida contestuale";

    @TemplateGlobal
    public final static String Generico4 = "Gestione delle liste";

    @TemplateGlobal
    public final static String Generico5 = "Tipi dei risultati di ricerca";

    @TemplateGlobal
    public final static String annullaRichiesta = "Annulla invio Richiesta";

    @TemplateGlobal
    public final static String annullaRichiestaAlt = "Annulla l'operazione corrente tornando alla schermata precedente";

    @TemplateGlobal
    public final static String annulla = "Annulla";

    @TemplateGlobal
    public final static String annullaAlt = "Annulla l'operazione corrente";

    @TemplateGlobal
    public final static String elimina = "Archivia una Richiesta";

    @TemplateGlobal
    public final static String eliminaAlt = "Archivia una richiesta COMPLETATA dalla lista delle richieste";

    @TemplateGlobal
    public final static String aggiorna = "Aggiorna Lista Richieste";

    @TemplateGlobal
    public final static String aggiornaAlt = "Aggiorna la lista delle richieste";

    @TemplateGlobal
    public final static String RichBlock = "Per abilitare la funzionalit&agrave; selezionare prima un risultato dalla lista";

    @TemplateGlobal
    public final static String Faq = "Domande frequenti (F.A.Q.)";

    @TemplateGlobal
    public final static String RicercaAnagrafica = "Ricerca per dati anagrafici";

    @TemplateGlobal
    public final static String RicercaAnagrafica2 = "Invia ricerca per dati anagrafici";

    @TemplateGlobal
    public final static String selUff = "Selezionare un ufficio al quale inviare la";

    @TemplateGlobal
    public final static String invia = "Invia";

    @TemplateGlobal
    public final static String RicercaAFIS = "Invia ricerca per Codice AFIS";

    @TemplateGlobal
    public final static String RicercaCUI = "Invia ricerca per Codice CUI";

    @TemplateGlobal
    public final static String WarnCanc = "NOTA BENE: Se al prelievo sono associate delle proroghe, la cancellazione non &egrave; effettuabile e al termine del tentativo di invio della richiesta, il sistema fornisce indicazioni sulle modalit&agrave; da seguire. In questo caso, la richiesta <u>non viene inserita a sistema</u>.";

    @TemplateGlobal
    public final static Integer record4page = 20;

    @TemplateGlobal
    public final static String urlReverseProxyPage = "https://servizi.afis.interno.it/dna";

    @TemplateGlobal
    public final static String urlTestReverseProxyPage = "https://servizitest.afis.interno.it/dna";
}
