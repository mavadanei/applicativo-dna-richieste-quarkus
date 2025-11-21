package it.present.pdf;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;

import com.itextpdf.text.*;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.*;

import it.present.dto.*;

import jakarta.enterprise.context.Dependent;

import java.net.URL;
import java.util.Date;

import lombok.Setter;

import org.jboss.logging.Logger;

@Dependent
public class StampaLetteraPDF {

    private static final Logger log = Logger.getLogger(StampaLetteraPDF.class);


    @Setter
    private LetteraDTO lettera = null;

    @Setter
    private RichiestaDTO richiesta = null;

    private final String dataSegnalamento = null;

    static class MyFooter extends PdfPageEventHelper {
        Font fontTNR9 = new Font(FontFamily.TIMES_ROMAN, 9f, Font.NORMAL, BaseColor.BLACK);

        public void onEndPage(PdfWriter writer, Document document) {
            PdfContentByte cb = writer.getDirectContent();
            Phrase footer = new Phrase("ORIGINALE FIRMATO E CONSERVATO AGLI ATTI DI QUESTO UFFICIO", fontTNR9);
            ColumnText.showTextAligned(cb, Element.ALIGN_RIGHT,
                    footer,
                    (document.right() - document.left()) / 2 + document.leftMargin() + 35,
                    document.bottom() + 5, 0);
        }
    }


    public ByteArrayOutputStream generate(Boolean flagAnn) {
        ByteArrayOutputStream os = null;
        try {

            Document document = new Document(PageSize.A4);
            os = new ByteArrayOutputStream();
            PdfWriter writer = PdfWriter.getInstance(document, os);
            writer.setEncryption(null, ("DNA" + (new Date())).getBytes(), PdfWriter.ALLOW_PRINTING, PdfWriter.STANDARD_ENCRYPTION_128);
            document.open();
            getDocumentBody(document, flagAnn);
            writer.setPageEvent(new MyFooter());
            document.close();
        } catch (Exception ex) {
            log.error("Errore: " + ex.getMessage(), ex);
        }
        return os;
    }

    public void getDocumentBody(Document doc, Boolean flagAnn) throws Exception {
    try {
        doc.newPage();
        
        // 1. Definisci il percorso della risorsa come si trova in src/main/resources
        //    (senza 'classpath:')
        String resourcePath = "META-INF/resources/img/ImmagineTestataPdf.png";
        
        // 2. Usa il ClassLoader per ottenere l'URL della risorsa
        URL imageUrl = Thread.currentThread().getContextClassLoader().getResource(resourcePath);
        
        // 3. Verifica che la risorsa sia stata trovata
        if (imageUrl == null) {
            String errorMsg = "Impossibile trovare la risorsa: " + resourcePath;
            log.error(errorMsg);
            // Lancia un'eccezione chiara se l'immagine non esiste
            throw new FileNotFoundException(errorMsg); 
        }
        
        // 4. Passa l'URL direttamente a iText
        //    Image.getInstance() sa come leggere da un URL (sia 'file:' che 'jar:')
        Image img = Image.getInstance(imageUrl);
        
        img.setAlignment(Image.ALIGN_CENTER);
        doc.add(img);

        log.debug("Tipo Lettera " + lettera.getTipoLettera());
        log.debug("Evasore " + lettera.getUfficioEvasore());
        log.debug("Richiedente " + lettera.getUfficioRichiedente());
        log.debug("StatoCard " + richiesta.getStatoCard());
        
        if ("rich".equals(this.lettera.getTipoLettera())) {
            getIntestazioneLetteraRich(doc, flagAnn);
        } else {
            getIntestazioneLetteraRisp(doc, flagAnn);
        }
        
    } catch (Exception ex) {
        // È buona norma loggare l'intera eccezione, non solo il messaggio
        log.error("StampaLetteraPDF::getDocumentBody:: Errore durante la creazione del corpo del documento", ex);
        throw ex; // Rilancia l'eccezione
    }
}


    public void getIntestazioneLetteraRich(Document document, Boolean flagAnn) throws Exception {
        try {
            Font fontTNR12Bold = new Font(FontFamily.TIMES_ROMAN, 12f, Font.BOLD, BaseColor.BLACK);
            Font fontTNR12 = new Font(FontFamily.TIMES_ROMAN, 12f, Font.NORMAL, BaseColor.BLACK);


            Paragraph titoloFotoParagraph = new Paragraph();
            titoloFotoParagraph.setFont(fontTNR12Bold);
            titoloFotoParagraph.setAlignment(Element.ALIGN_CENTER);
            titoloFotoParagraph.add(splitUfficio2(lettera.getUfficioRichiedente()));

            Paragraph spazioDopoFotoParagrafo = new Paragraph("\n\n\n", fontTNR12);
            spazioDopoFotoParagrafo.setAlignment(Element.ALIGN_JUSTIFIED);

            Paragraph destinatarioParagrafo = new Paragraph();
            Phrase destinatarioPhrase = new Phrase("A: ", fontTNR12Bold);
            Phrase contenutoDestinatarioPhrase = new Phrase(splitUfficio2(this.lettera.getUfficioEvasore()), fontTNR12);
            destinatarioParagrafo.setAlignment(Paragraph.ALIGN_LEFT);
            destinatarioParagrafo.setIndentationLeft(300f);
            destinatarioParagrafo.setFirstLineIndent(-16f);
            destinatarioParagrafo.add(destinatarioPhrase);
            destinatarioParagrafo.add(contenutoDestinatarioPhrase);
            destinatarioParagrafo.add("\n\n\n\n");

            Paragraph paragrafoOggetto = new Paragraph();
            paragrafoOggetto.setIndentationLeft(68f);
            paragrafoOggetto.setFirstLineIndent(-68f);
            paragrafoOggetto.setAlignment(Paragraph.ALIGN_LEFT);
            Phrase oggettoPhrase = new Phrase("OGGETTO: ", fontTNR12Bold);
            Phrase contenutoOggettoPhrase = null;


            switch (lettera.getTipoRichiesta()) {
                case "A":
                    contenutoOggettoPhrase = new Phrase("Consultazione del codice prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Richiesta.", fontTNR12);
                    break;
                case "R":
                    contenutoOggettoPhrase = new Phrase("Consultazione dei dati associati al codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Richiesta informazioni.", fontTNR12);
                    break;
                case "M":
                    contenutoOggettoPhrase = new Phrase("Motivo del prelievo acquisito il " + lettera.getDataConvalida() + " per " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ".", fontTNR12);

                    break;
                case "P":
                    contenutoOggettoPhrase = new Phrase("Motivo della proroga registrata il " + lettera.getDataConvalida() + " per " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ".", fontTNR12);

                    break;
                case "E":
                    contenutoOggettoPhrase = new Phrase("Proroga del prelievo del campione biologico registrata il " + lettera.getDataConvalida() + " per " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ".", fontTNR12);

                    break;
                case "D":
                    contenutoOggettoPhrase = new Phrase("Codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Richiesta di cancellazione.", fontTNR12);
                    break;

                case "I":
                    contenutoOggettoPhrase = new Phrase("Richiesta annullamento del prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Motivo: " + lettera.getMotivoRipetizione() + ".", fontTNR12);

                    break;
                case "J":
                    if(flagAnn)
                        contenutoOggettoPhrase = new Phrase("Codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Richiesta di annullamento.", fontTNR12);
                    else
                        contenutoOggettoPhrase = new Phrase("Richiesta annullamento del prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Motivo: " + lettera.getMotivoAnnullamento() + ".", fontTNR12);
                    break;
            }

            paragrafoOggetto.add(oggettoPhrase);
            paragrafoOggetto.add(contenutoOggettoPhrase);
            paragrafoOggetto.add("\n\n");

            Paragraph primoParagrafo = new Paragraph();
            primoParagrafo.setFont(fontTNR12);
            primoParagrafo.setAlignment(Paragraph.ALIGN_JUSTIFIED);
            primoParagrafo.add(lettera.getTesto());
            primoParagrafo.add("\n\n");

            Paragraph direttoreParagrafo = new Paragraph();
            direttoreParagrafo.setFont(fontTNR12Bold);
            direttoreParagrafo.setAlignment(Paragraph.ALIGN_LEFT);
            direttoreParagrafo.setIndentationLeft(350f);
            direttoreParagrafo.add("IL DIRIGENTE");

            document.add(titoloFotoParagraph);
            document.add(spazioDopoFotoParagrafo);
            document.add(destinatarioParagrafo);
            document.add(paragrafoOggetto);
            document.add(primoParagrafo);
            document.add(direttoreParagrafo);
        } catch (Exception ex) {
            log.error("StampaLetteraPDF::getIntestazione::" + ex.getMessage());
            throw ex;
        }
    }

    public void getIntestazioneLetteraRisp(Document document, Boolean flagAnn) throws Exception {
        try {
            Font fontTNR12Bold = new Font(FontFamily.TIMES_ROMAN, 12f, Font.BOLD, BaseColor.BLACK);
            Font fontTNR12 = new Font(FontFamily.TIMES_ROMAN, 12f, Font.NORMAL, BaseColor.BLACK);
            new Font(FontFamily.TIMES_ROMAN, 11f, Font.NORMAL, BaseColor.BLACK);


            Paragraph titoloFotoParagraph = new Paragraph();
            titoloFotoParagraph.setFont(fontTNR12Bold);
            titoloFotoParagraph.setAlignment(Element.ALIGN_CENTER);
            titoloFotoParagraph.add(splitUfficio2(lettera.getUfficioEvasore()));

            Paragraph spazioDopoFotoParagrafo = new Paragraph("\n\n\n", fontTNR12);
            spazioDopoFotoParagrafo.setAlignment(Element.ALIGN_JUSTIFIED);

            Paragraph destinatarioParagrafo = new Paragraph();
            Phrase destinatarioPhrase = new Phrase("A: ", fontTNR12Bold);
            Phrase contenutoDestinatarioPhrase = new Phrase(splitUfficio2(this.lettera.getUfficioRichiedente()), fontTNR12);
            destinatarioParagrafo.setAlignment(Paragraph.ALIGN_LEFT);
            destinatarioParagrafo.setIndentationLeft(300f);
            destinatarioParagrafo.setFirstLineIndent(-16f);
            destinatarioParagrafo.add(destinatarioPhrase);
            destinatarioParagrafo.add(contenutoDestinatarioPhrase);
            destinatarioParagrafo.add("\n\n\n\n");

            Paragraph paragrafoOggetto = new Paragraph();
            paragrafoOggetto.setAlignment(Paragraph.ALIGN_LEFT);
            paragrafoOggetto.setIndentationLeft(68f);
            paragrafoOggetto.setFirstLineIndent(-68f);
            Phrase oggettoPhrase = new Phrase("OGGETTO: ", fontTNR12Bold);
            Phrase contenutoOggettoPhrase = null;

            if (richiesta.getStatoCard().equalsIgnoreCase("3")) {
                switch (lettera.getTipoRichiesta()) {
                    case "A":
                        contenutoOggettoPhrase = new Phrase("Consultazione del codice prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Esito negativo.", fontTNR12);
                        break;

                    case "D":
                        contenutoOggettoPhrase = new Phrase("Codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Cancellazione non effettuata.", fontTNR12);
                        break;

                    case "E":
                        contenutoOggettoPhrase = new Phrase("Proroga del prelievo del campione biologico per " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Cancellazione non effettuata.", fontTNR12);
                        break;

                    case "M":
                        contenutoOggettoPhrase = new Phrase("Motivo del prelievo acquisito " + " il " + lettera.getDataConvalida() + " a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Modifica non effettuata.", fontTNR12);
                        break;

                    case "P":
                        contenutoOggettoPhrase = new Phrase("Motivo della proroga registrata " + " il " + lettera.getDataConvalida() + " per " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Modifica non effettuata.", fontTNR12);
                        break;

                    case "R":
                        contenutoOggettoPhrase = new Phrase("Consultazione dei dati associati al codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Esito negativo.", fontTNR12);
                        break;

                    case "I":
                        contenutoOggettoPhrase = new Phrase("Ripetizione del prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Esito negativo.", fontTNR12);
                        break;
                    case "J":
                        if(flagAnn)
                            contenutoOggettoPhrase = new Phrase("Codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Annullamento non effettuato.", fontTNR12);
                        else
                            contenutoOggettoPhrase = new Phrase("Annullamento del prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Esito negativo.", fontTNR12);
                        break;
                }
            } else if ("2".equals(richiesta.getStatoCard())) {
                switch (lettera.getTipoRichiesta()) {
                    case "A":
                        contenutoOggettoPhrase = new Phrase("Consultazione del codice prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Restituzione informazione.", fontTNR12);
                        break;

                    case "D":
                        contenutoOggettoPhrase = new Phrase("Codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Cancellazione effettuata.", fontTNR12);
                        break;

                    case "E":
                        contenutoOggettoPhrase = new Phrase("Codice della proroga del campione biologico acquisito " + " il " + richiesta.getDataPrelievo() + " a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Cancellazione effettuata.", fontTNR12);
                        break;

                    case "M":
                        contenutoOggettoPhrase = new Phrase("Motivo del prelievo acquisito il " + dataSegnalamento + " a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Modifica effettuata.", fontTNR12);
                        break;

                    case "P":
                        contenutoOggettoPhrase = new Phrase("Motivo della proroga registrata il " + dataSegnalamento + " per " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Modifica effettuata.", fontTNR12);
                        break;

                    case "R":
                        contenutoOggettoPhrase = new Phrase("Consultazione dei dati associati al codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Restituzione informazioni.", fontTNR12);
                        break;

                    case "I":
                        contenutoOggettoPhrase = new Phrase("Ripetizione del prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Restituzione informazione.", fontTNR12);
                        break;
                    case "J":
                        if(flagAnn)
                            contenutoOggettoPhrase = new Phrase("Codice del prelievo del campione biologico " + lettera.getCodPrelievo() + ". Annullamento effettuato.", fontTNR12);
                        else
                            contenutoOggettoPhrase = new Phrase("Annullamento del prelievo del campione biologico acquisito a " + lettera.getCognomeAna() + " " + lettera.getNomeAna() + ". Restituzione informazione.", fontTNR12);
                        break;

                }
            }
            paragrafoOggetto.add(oggettoPhrase);
            paragrafoOggetto.add(contenutoOggettoPhrase);
            paragrafoOggetto.add("\n\n");

            Paragraph primoParagrafo = new Paragraph();
            primoParagrafo.setFont(fontTNR12);
            primoParagrafo.setAlignment(Paragraph.ALIGN_JUSTIFIED);
            primoParagrafo.add(lettera.getTesto());
            primoParagrafo.add("\n\n");

            Paragraph direttoreParagrafo = new Paragraph();
            direttoreParagrafo.setFont(fontTNR12Bold);
            direttoreParagrafo.setAlignment(Paragraph.ALIGN_LEFT);
            direttoreParagrafo.setIndentationLeft(350f);
            direttoreParagrafo.add("IL DIRIGENTE");

            document.add(titoloFotoParagraph);
            document.add(spazioDopoFotoParagrafo);
            document.add(destinatarioParagrafo);
            document.add(paragrafoOggetto);
            document.add(primoParagrafo);
            document.add(direttoreParagrafo);
        } catch (Exception ex) {
            log.error("StampaLetteraPDF::getIntestazione::" + ex.getMessage());
            throw ex;
        }
    }


    private String splitUfficio2(String ufficio) {
        String result = "";
        if (ufficio != null) {
            String[] ufficioSplitted = ufficio.split(" - ");

            if (ufficioSplitted.length < 2) {
                result = ufficio;
            } else if (ufficioSplitted.length == 2) {
                result = ufficioSplitted[0].trim() + "\n" + ufficioSplitted[1].trim();
                log.debug(" L2 ");
            } else if (ufficioSplitted.length == 3) {
                log.debug(" L3 ");
                result = ufficioSplitted[0].trim() + "\n" + ufficioSplitted[1].trim() + "\n" + ufficioSplitted[2].trim();

                result.replace('(', ' ');
                result.replace(')', ' ');
            }
        }
        return result;
    }


}
