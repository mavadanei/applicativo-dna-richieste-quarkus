package it.present.util;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.jboss.logging.Logger;

public class Common {

    private static final Logger log = Logger.getLogger(Common.class);


    public static void scriviFileTrace(String pathDir, String pathFile, String testo, String utente) {
        // scrive il testo nel file di tracing dell'applicazione
        try {
//	    	boolean success = (new File(pathDir)).mkdir();
//	    	/**apertura del file per la scrittura */
//	    	FileWriter fw = new FileWriter(pathFile,true);
//				/** creazione dell'oggetto per la scrittura */
//	    	PrintWriter out = new PrintWriter(fw);
//	    	/**  scrittura del testo su file */
//	    	out.println(formatDateSys("[dd/MM/yyyy HH:mm:ss]")+" utente: "+utente+" - "+testo);
//	    	/** chiusura del file */
//	    	out.close();
            log.info("UTENTE: " + utente + " | " + testo);
        } catch (Exception e) {
            log.error("Errore: " + e.getMessage(), e);
        }
    }

    public static void printStackTrace(Exception e, Logger log) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        e.printStackTrace(ps);
        log.error(new String(baos.toByteArray()));
    }

    public static void scriviFileTrace(String testo, String utente) {

        scriviFileTrace(null, null, testo, utente);
    }

    public static String formatDateSys(String format) {
        /**restituisce la data di sistema secondo il formato di input
         * (es: dd/MM/yyyy HH:mm:ss) */
        SimpleDateFormat formatter = new SimpleDateFormat(format);
        return formatter.format(new Date());
    }

    // rilascio di tutti gli oggetti istanziati

    public static void releaseObject(Object obj, String methodName) {
        if (obj != null) {
            try {
                Class dbObj = obj.getClass();
                @SuppressWarnings("unchecked") Method closeObj = dbObj.getMethod(methodName, (Class<?>[]) null);
                closeObj.invoke(obj, (Object[]) null);
            } catch (NoSuchMethodException e) {
                log.error("Error: " + e.getMessage(), e);
            } catch (IllegalAccessException e) {
                log.error("Error: " + e.getMessage(), e);
            } catch (InvocationTargetException e) {
                log.error("Error: " + e.getMessage(), e);
            } catch (Exception e) {
                log.error("Error: " + e.getMessage(), e);
            }
        }
    }

    // rilascio di tutti gli oggetti istanziati (metodo close)

    public static void releaseObject(Object obj) {

        releaseObject(obj, "close");
    }


    public static boolean isEmpty(String str) {

        return ((str == null) || (str.trim().isEmpty()));
    }

}
