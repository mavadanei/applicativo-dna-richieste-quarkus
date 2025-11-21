package it.present.util;

import it.present.dto.*;

import io.vertx.ext.web.Session;

import java.time.LocalDateTime;
import java.util.StringTokenizer;

import org.jboss.logging.Logger;

public class DnaUtil {

    private static final Logger log = Logger.getLogger(DnaUtil.class);

    public static String formatDate(String date) {
        String appoDate = date.toString().substring(6, 8) + "/" +
                date.toString().substring(4, 6) + "/" +
                date.toString().substring(0, 4) + " " +
                date.toString().substring(8, 10) + ":" +
                date.toString().substring(10, 12) + ":" +
                date.toString().substring(12);
        return appoDate;
    }

    // formatta la data in formato umano
    public static String formatDateAna(String date) {
        if (date != null && date.length() >= 8) {
            String appoDate = date.substring(6, 8) + "/" +
                    date.substring(4, 6) + "/" +
                    date.substring(0, 4) + " " +
                    date.substring(8);
            return appoDate;
        }
        return "--/--/----";
    }

    public static String desTipo(String tipo) {
        String appoTipo = "";
        switch (tipo) {
            case "R":
                appoTipo = "Decodifica Prelievo";
                break;
            case "A":
                appoTipo = "Codifica Prelievo";
                break;
            case "M":
                appoTipo = "Modifica motivo Prelievo";
                break;
            case "P":
                appoTipo = "Modifica motivo Proroga";
                break;
            case "D":
                appoTipo = "Cancellazione Prelievo";
                break;
            case "E":
                appoTipo = "Cancellazione Proroga";
                break;
            // Stefano Paganini 27/07/2021 - INIZIO MODIFICA
            case "I":
                appoTipo = "Ripetizione Prelievo";
                break;
            // Stefano Paganini 27/07/2021 - FINE MODIFICA
            case "J":
                appoTipo = "Annullamento Prelievo";
                break;

            default:
                // code block
        }
        return appoTipo;
    }

    public static String converterDate(String date) {
        String appoDate = "";
        if (date != null && !date.isEmpty()) {
            appoDate = date.substring(6, 10) + date.substring(3, 5) + date.substring(0, 2) +
                    date.substring(10);
        }
        return appoDate;
    }

    public static LetteraDTO readLetteraRich(String retMsg) {
        String field;
        StringTokenizer st;
        LetteraDTO lettera = null;
        int j = 0;
        String nomeTag0 = "<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>";
        String nomeTag1 = "TITOLO";
        String nomeTag2 = "TESTO";
        String nomeTag3 = "UFFICIO_EVASORE";
        String nomeTag4 = "TIPO_RICHIESTA";
        String nomeTag5 = "UFFICIO_RICHIEDENTE";

        try {
            lettera = new LetteraDTO();
            st = new StringTokenizer(retMsg, "\n");
            while (st.hasMoreTokens()) {
                field = st.nextToken();
                if (!field.contains(nomeTag0) && !field.contains(nomeTag1) && !field.contains(nomeTag2) &&
                        !field.contains(nomeTag3) && !field.contains(nomeTag4) && !field.contains(nomeTag5)) {
                    if (j == 0) {
                        lettera.setTitolo(field);
                    } else if (j == 1) {
                    } else if (j == 2) {
                        lettera.setUfficioRichiedente(field);
                    } else if (j == 3) {
                        lettera.setUfficioEvasore(field);
                    } else {
                        if (lettera.getTesto() == null) {
                            lettera.setTesto(field);
                        } else {
                            lettera.setTesto(lettera.getTesto() + "\n" + field);
                        }
                    }
                    j++;
                }
            }
        } catch (Exception e) {
            log.error("Error: " + e.getMessage(), e);
        }
        return lettera;
    }

    public static LetteraDTO readLetteraRisp(String retMsg) {
        String field;
        StringTokenizer st;
        LetteraDTO lettera = null;
        int j = 0;
        String nomeTag0 = "<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>";
        String nomeTag1 = "TITOLO";
        String nomeTag2 = "TESTO";
        String nomeTag3 = "UFFICIO_EVASORE";

        try {
            lettera = new LetteraDTO();
            st = new StringTokenizer(retMsg, "\n");
            while (st.hasMoreTokens()) {
                field = st.nextToken();
                if (!field.contains(nomeTag0) && !field.contains(nomeTag1) && !field.contains(nomeTag2) && !field.contains(nomeTag3)) {
                    if (j == 0)
                        lettera.setTitolo(field);
                    else if (j == 1) {
                        lettera.setUfficioEvasore(field);
                    } else {
                        if (lettera.getTesto() == null) {
                            lettera.setTesto(field);
                        } else {
                            if (lettera.getTesto() == null) {
                                lettera.setTesto(field);
                            } else {
                                lettera.setTesto(lettera.getTesto() + "\n" + field);
                            }
                        }
                    }
                    j++;
                }
            }
        } catch (Exception e) {
            log.error("Error: " + e.getMessage(), e);
        }
        return lettera;
    }

    /**
     * Controlla se la sessione è scaduta (o non valida).
     * Questo metodo è pensato per essere usato con una Sessione Vert.x
     * iniettata in un endpoint JAX-RS con @Context Session.
     */
    public static boolean sessionExpired(Session session) {
        boolean result = true;

        try {

            if (session != null && session.get("loggedUser") != null) {
                result = false;
            }
            
        } catch (Exception ignored) {

        }

        return result;
    }

}
