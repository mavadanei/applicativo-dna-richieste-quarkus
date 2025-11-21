/*FILE DI SCRIPTING RELATIVO ALLA SOLA PAGINA NUOVA LISTA RICHIESTE ANA*/
//var idxSel;


/* globals */
var id_RichSel;
var idx_StatoCard_;
var idxStatoPrec;
var idxTipoRich;
var utente;
var amministratore;
var nomeUfficioCompleto;
var idUfficio
var utentenorisp;
var utentedecodifica;
var ULTIMA_RICHIESTA_SELEZIONATA_ANA;
var idmotivoSegnalamento = "";

/* icons */
var richInoltrataA = "<i class='fa fa-envelope fa-lg giallo' aria-hidden='true' title='Stato Richiesta: inoltrata'></i>";
var richEvasaA = "<i class='fa fa-envelope-open fa-lg verde' aria-hidden='true' title='Stato Richiesta: Evasa'></i>";
var richNonEvasaA = "<i class='fa fa-envelope fa-lg rosso' title='Stato Richiesta: Rifiutata' aria-hidden='true'></i>";
var richBloccataA = "<i class='fa fa-envelope fa-lg rosso' title='Stato Richiesta: Bloccata' aria-hidden='true'></i>";

/* richieste */
var pdfLettere = "<i class='fa fa-download fa-lg verde' aria-hidden='true' title='consulta lettera'></i>";

var richCancPro = "Cancellazione proroga";
var richMoPre = "Modifica motivo prelievo";
var richMoPro = "Modifica motivo proroga";
var richCodifica = "Codifica";
var richRipetizione = "Ripetizione prelievo";
var richAnnullamento = "Annullamento prelievo";
/*
    R=Decodifica,
	A=Codifica,
	M=Modifica motivo prelievo,
	P=Modifica motivo proroga,
	D=Cancellazione prelievo,
	E=Cancellazione proroga,
	I=Ripetizione prelievo,
	J=Annullamento prelievo*/
var SIZE_COD_PRELIEVO = 12;
var UFFICIO = false;//utilizzata per il controllo della combo sulla maschera
var valoriTdModificati = false;
var ID_MOTIVO_PRELIEVO; //VARIABILE USATA PER INCAPSULARE IL VOLORE DELL'ID SELEZIONATO DALLA MASCHERA DI MODIFICA MOTIVO PRELIEVO
var idNomeAna = "";

var numRecord4Page;

function setReloadingNuovaListaRichiesteAna(user, admin, idufficio, norisp, numrec) {

	utente = user;
	amministratore = admin;
	idUfficio = idufficio;
	utentenorisp = norisp;
	numRecord4Page = numrec;

    reloadNuovaListaRichiesteAna();

	setReloadLoadListaDescrizioniMotivoCancellazioneProroga();
	setListaDescrizioniUfficiAna(idUfficio);
	setListaMotiviPrelievo();
	setReloadLoadListaDescrizioniMotivoRipetizionePrelievo();
}

function setReloadLoadListaDescrizioniMotivoCancellazioneProroga() {


    $.ajax({
                type: "GET",
                contentType: "application/json; charset=utf-8",
                data: {
                },
                dataType: "json",
                cache: false,
                timeout: 600000,
                url: "getListaModelloDescrizioniCancellazioneProroga",
                success: function(result) {
                    LoadListaDescrizioniMotivoCancellazioneProroga(result);
                }
            });
}

function LoadListaDescrizioniMotivoCancellazioneProroga(listaDescrizioniMotivoCancellazioneProroga) {
	// alert("LoadListaDescrizioniMotivoCancellazioneProroga ");
	var comboBox = document.getElementById("idMotivoCancellazioneProroga");

	// Default Option Selected
	var primoElementoLista = listaDescrizioniMotivoCancellazioneProroga[0];

	var oOptionIndex = document.createElement("OPTION");
	oOptionIndex.value = primoElementoLista.idValue;
	oOptionIndex.text = primoElementoLista.value;
	//popoliamo la textarea
	var text_area = document.getElementById("idTextareaMotivoCancellazioneProroga");
	text_area.rows = "1";
	text_area.cols = "140";
	text_area.value = primoElementoLista.descrizione;
	comboBox.add(oOptionIndex);

	for (var i = 1; i < listaDescrizioniMotivoCancellazioneProroga.length; i++) {
		var motivoCanc = listaDescrizioniMotivoCancellazioneProroga[i];
		var oOption = document.createElement("OPTION");
		oOption.value = motivoCanc.idValue;
		oOption.text = motivoCanc.value;
		comboBox.add(oOption);
	}

}


function setListaDescrizioniUfficiAna(idUfficio) {

    $.ajax({
                type: "GET",
                contentType: "application/json; charset=utf-8",
                data: {
                    "IdUfficio": idUfficio
                },
                dataType: "json",
                cache: false,
                timeout: 600000,
                url: "getListaDescrizioneUfficio",
                success: function(result) {
                    LoadListaUffici(result);
                }
            });

}


function LoadListaUffici(listaDescrizioniUffici) {

	var comboBox = document.getElementById("idSelectUfficioConsultazioneAna");
	var comboBox2 = document.getElementById("idSelectUfficioConsultazioneAna2");
	var comboBox3 = document.getElementById("SelectUfficioConAnaCanc");
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	var comboBox4 = document.getElementById("idSelectUfficioRipetizioneAna");
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	var comboBox5 = document.getElementById("idSelectUfficioAnnullamentoAna");
	// Default Option Selected
	var primoElementoLista = listaDescrizioniUffici[0];

	var oOptionIndex = document.createElement("OPTION");
	var oOptionIndex2 = document.createElement("OPTION");
	var oOptionIndex3 = document.createElement("OPTION");
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	var oOptionIndex4 = document.createElement("OPTION");
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
    var oOptionIndex5 = document.createElement("OPTION");

	oOptionIndex.value = primoElementoLista.idValue;
	oOptionIndex.text = primoElementoLista.value;

	oOptionIndex2.value = primoElementoLista.idValue;
	oOptionIndex2.text = primoElementoLista.value;

	oOptionIndex3.value = primoElementoLista.idValue;
	oOptionIndex3.text = primoElementoLista.value;

	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	oOptionIndex4.value = primoElementoLista.idValue;
	oOptionIndex4.text = primoElementoLista.value;
	// Stefano Paganini 27/07/2021 - FINE MODIFICA

	oOptionIndex5.value = primoElementoLista.idValue;
    oOptionIndex5.text = primoElementoLista.value;

	comboBox.add(oOptionIndex);
	comboBox2.add(oOptionIndex2);
	comboBox3.add(oOptionIndex3);
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	comboBox4.add(oOptionIndex4);
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	comboBox5.add(oOptionIndex5);
	for (var i = 1; i < listaDescrizioniUffici.length; i++) {
		var ufficio = listaDescrizioniUffici[i];
		var oOption = document.createElement("OPTION");
		var oOption2 = document.createElement("OPTION");
		var oOption3 = document.createElement("OPTION");
		// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
		var oOption4 = document.createElement("OPTION");
		// Stefano Paganini 27/07/2021 - FINE MODIFICA
		var oOption5 = document.createElement("OPTION");
		oOption.value = ufficio.idValue;
		oOption.text = ufficio.value;
		oOption2.value = ufficio.idValue;
		oOption2.text = ufficio.value;
		oOption3.value = ufficio.idValue;
		oOption3.text = ufficio.value;
		// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
		oOption4.text = ufficio.value;
		// Stefano Paganini 27/07/2021 - FINE MODIFICA
		oOption5.value = ufficio.idValue;
		oOption5.text = ufficio.value;

		comboBox.add(oOption);
		comboBox2.add(oOption2);
		comboBox3.add(oOption3);
		// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
		comboBox4.add(oOption4);
		// Stefano Paganini 27/07/2021 - FINE MODIFICA
		comboBox5.add(oOption5);
	}

}



function setListaMotiviPrelievo() {

    $.ajax({
        type: "GET",
        contentType: "application/json; charset=utf-8",
        data: {
        },
        dataType: "json",
        cache: false,
        timeout: 600000,
        url: "getListaMotiviDescrizioniPrelievo",
        success: function(result) {
            LoadListaDescrizioniMotiviPrelievo(result);
        }
    });
}


function LoadListaDescrizioniMotiviPrelievo(listaDescrizioniMotiviPrelievo) {

	var comboBox = document.getElementById("idSelectMotivo");

	// Default Option Selected
	var primoElementoLista = listaDescrizioniMotiviPrelievo[0];
	var oOptionIndex = document.createElement("OPTION");
	oOptionIndex.value = primoElementoLista.idValue;
	oOptionIndex.text = primoElementoLista.value;
	//popoliamo la textarea
	//var text_area = document.getElementById("idMotivoDiCancellazione");
	//text_area.rows = "8";
	//text_area.value=primoElementoLista.descrizione;
	comboBox.add(oOptionIndex);

	for (var i = 1; i < listaDescrizioniMotiviPrelievo.length; i++) {
		var motivoPrel = listaDescrizioniMotiviPrelievo[i];
		var oOption = document.createElement("OPTION");
		oOption.value = motivoPrel.idValue;
		oOption.text = motivoPrel.value;
		comboBox.add(oOption);
	}

}


function setReloadLoadListaDescrizioniMotivoRipetizionePrelievo() {

    $.ajax({
        type: "GET",
        contentType: "application/json; charset=utf-8",
        data: {
        },
        dataType: "json",
        cache: false,
        timeout: 600000,
        url: "getListaCompletaDescrizioniMotivoRipetizione",
        success: function(result) {
            LoadListaDescrizioniMotivoRipetizionePrelievo(result);
        }
    });
}

function LoadListaDescrizioniMotivoRipetizionePrelievo(listaDescrizioniMotivoRipetizione) {
	var comboBox = document.getElementById("MotivoRipetizionePrelievo");

	// Default Option Selected
	var primoElementoLista = listaDescrizioniMotivoRipetizione[0];
	var oOptionIndex = document.createElement("OPTION");
	oOptionIndex.value = primoElementoLista.idValue;
	oOptionIndex.text = primoElementoLista.value;
	//popoliamo la textarea
	//	    var text_area = document.getElementById("idMotivoDiRipetizione");
	//	    text_area.rows = "1";
	//	    text_area.cols = "30";
	//	    text_area.value=primoElementoLista.descrizione;
	comboBox.add(oOptionIndex);

	for (var i = 1; i < listaDescrizioniMotivoRipetizione.length; i++) {
		var motivoRipetizione = listaDescrizioniMotivoRipetizione[i];
		var oOption = document.createElement("OPTION");
		oOption.value = motivoRipetizione.idValue;
		oOption.text = motivoRipetizione.value;
		comboBox.add(oOption);
	}

}


function setReloadModelloMotivoAnnullamentoAna(){

    ID_MOTIVO_ANNULLAMENTO = document.getElementById("idModelloMotivoAnnullamentoAna").value;

    $.ajax({
        type: "GET",
        contentType: "application/json; charset=utf-8",
        data: {
            "ID_MODELLO": ID_MOTIVO_ANNULLAMENTO
        },
        dataType: "text",
        cache: false,
        timeout: 600000,
        url: "getDescrizioneModelloAnnullamenti",
        success: function(result) {
            LoadDescrizioneMotivoAnnullamentoAna(result);
        }
    });

}

function LoadDescrizioneMotivoAnnullamentoAna(descrizione){
    var text_area = document.getElementById("idMotivoDiAnnullamentoAna");
    text_area.value=descrizione;
}





function reloadNuovaListaRichiesteAna()
{
    $.ajax({
            type: "GET",
            contentType: "application/json; charset=utf-8",
            data: {
                "user": utente,
                "amministratore": amministratore,
                "ufficio": idUfficio,
                "offset": offsetAna,
                "rowCount": numRecord4Page
            },
            dataType: "json",
            cache: false,
            timeout: 600000,
            url: "getListaRichiesteAna",
            success: function(result) {
                aggiornaListaRichiesteAna(result);
            }
        });

}

/*dg: funzione per il reloading delle lista richieste per anagrafica*/
function aggiornaListaRichiesteAna(result) {
    var prec = document.getElementById("precAna");
    var succ = document.getElementById("succAna");
    var listaRichieste = result.listaRichieste;

	/* OF check sulla tab attivata correttamente */
	var tabellaRichieste = document.getElementById("tabAna");
	/*var tabellaRichieste = document.getElementById("tab");*/
	var tabellaRichiesteINT = document.getElementById("idTabellaIntestazioneAna");

    var totaleRichiesteAna = result.numRichiesteTotaliDaVisualizzare;
    document.getElementById("idTotaleRecordAna").innerText = totaleRichiesteAna;

	if (tabellaRichieste != null && tabellaRichiesteINT != null) {
		var numeroRichieste;
		if (listaRichieste != null) {
			numeroRichieste = listaRichieste.length;
            if(numeroRichieste === 0) {
                if(numPaginaAna !== 1) {
                    giraPaginaAna(-1);
                    return;
                }
            }
            prec.disabled = (numPaginaAna === 1);

            succ.disabled = ((numPaginaAna * numRecord4Page) >= totaleRichiesteAna);

            richiestaInizialeAna = offsetAna + 1;
            richiestaFinaleAna = offsetAna + numeroRichieste;

            document.getElementById("richiestaInizialeAna").innerText = richiestaInizialeAna;
            document.getElementById("richiestaFinaleAna").innerText = richiestaFinaleAna;
            document.getElementById("idCurrPageAna").innerText = numPaginaAna;
		} else {
			numeroRichieste = 0;
		}
		var vecchiaLunghezza = tabellaRichieste.rows.length;
		var diffLength = numeroRichieste - vecchiaLunghezza;
		var i;
		var row;
		if (diffLength < 0) {
			for (i = tabellaRichieste.rows.length; i > numeroRichieste; i--) {
				tabellaRichieste.deleteRow(i - 1);
			}
		} else {
			for (i = tabellaRichieste.rows.length; i < numeroRichieste; i++) {
				row = tabellaRichieste.insertRow(i);
				var intestazioni = tabellaRichiesteINT.rows[1].cells;
				//alert("Intestazioni 1 :"+tabellaRichiesteINT.rows[0].cells[i]);
				//alert("Intestazioni 2 :"+tabellaRichiesteINT.rows[0].cells[i].innerHTML);
				for (var k = 0; k < intestazioni.length; k++) {
					row.insertCell(k);
				}
			}
		}

		/*INSERITE LE NUOVE O ELIMINATE LE VECCHIE RIGHE, POSSIAMO PARTIRE CON IL POPOLARE
		 * LA TABELLA*/
		for (i = 0; i < numeroRichieste; i++) {

			var richiesta = listaRichieste[i];
			row = tabellaRichieste.rows[i];
			/*CREIAMO IL RADIO BUTTON*/
			var radioButt = document.createElement("input");
			radioButt.className = "lista";
			radioButt.type = "radio";
			radioButt.name = "lista";
			radioButt.title = "lista";
			radioButt.onclick = (function(indiceRichiesta, codiceRich) {
				return function() {
					selRich_Ana(indiceRichiesta, codiceRich);
				};
			})(i, richiesta.codRich);
			var radioSelected = getRadioChecked(richiesta.codRich);
			radioButt.checked = radioSelected;
			/*CREIAMO I CAMPI NASCOSTI NEL RADIO BUTTON*/
			var inputCodRich = document.createElement("input");
			inputCodRich.type = "hidden";
			inputCodRich.id = "idAna_" + i;
			inputCodRich.name = "idRich";
			inputCodRich.value = richiesta.codRich;

			var inputStatoCard = document.createElement("input");
			inputStatoCard.type = "hidden";
			inputStatoCard.id = "idStatoCard_" + i;
			inputStatoCard.name = "statoCard";
			inputStatoCard.value = richiesta.statoCard;

			/*var inputCodTipo = document.createElement("input");
			inputCodTipo.type = "hidden";
			inputCodTipo.id = "id_tipoRich_" + i;
			inputCodTipo.name = "tipoRich";
			inputCodTipo.value = richiesta.codTipo;*/
			pulisciFigliElemento(row.cells[0]);


			// DEBUG ALERTS
			//alert("tipo: "+richiesta.codRich);
			//alert("InputCodRich: "+richiesta.radioButt);
			//alert("InputCodRich: "+richiesta.codRich);



			//indiceRichiesta
			/*INSERIAMO I FIGLI NELLA PRIMA CELLA DELLA RIGA*/
			row.cells[0].appendChild(radioButt);
			row.cells[0].appendChild(inputCodRich);
			row.cells[0].appendChild(inputStatoCard);
			//row.cells[0].appendChild(inputCodTipo);
			row.cells[0].id = "tda1_"+i;

			/* progressivo */

			pulisciFigliElemento(row.cells[1]);
			row.cells[1].innerHTML = richiesta.codRich;
			row.cells[1].id = "tda2_"+i;

			/* operatore */
			pulisciFigliElemento(row.cells[2]);
			row.cells[2].innerHTML = richiesta.operatore;
			row.cells[2].id = "tda3_"+i;

			pulisciFigliElemento(row.cells[3]);
			row.cells[3].innerHTML = richiesta.dataRich.substring(0, 10);
			row.cells[3].id = "tda4_"+i;

			pulisciFigliElemento(row.cells[4]);
			switch (richiesta.tipo) {

				case 'A':
					row.cells[4].innerHTML = richCodifica;
					break;

				case 'M':
					row.cells[4].innerHTML = richMoPre;
					break;

				case 'P':
					row.cells[4].innerHTML = richMoPro;
					break;

				case 'E':
					row.cells[4].innerHTML = richCancPro;
					break;

				/* Stefano Paganini 28/07/2021 - INIZIO MODIFICA */
				case 'I':
					row.cells[4].innerHTML = richRipetizione;
					break;
				/* Stefano Paganini 28/07/2021 - FINE MODIFICA */
                case 'J':
                	row.cells[4].innerHTML = richAnnullamento;
                	break;
				/* 	
				R=Decodifica,
				A=Codifica,
				M=Modifica motivo prelievo,
				P=Modifica motivo proroga,
				D=Cancellazione prelievo,
				E=Cancellazione proroga,
				I=Ripetizione prelievo,
				J=Annullamento prelievo */
			}
			row.cells[4].id = "tda5_"+i;

			/* stato */
			row.cells[5].id = "tda6_"+i;

			pulisciFigliElemento(row.cells[5]);
			switch (richiesta.statoCard) {

				case '0':
					row.cells[5].innerHTML = richInoltrataA;
					break;

				case '1':
					row.cells[5].innerHTML = richInoltrataA;
					break;

				case '2':
					row.cells[5].innerHTML = richEvasaA;
					break;

				case '3':
					row.cells[5].innerHTML = richNonEvasaA;
					break;

				case '4':
					row.cells[5].innerHTML = ricBloccataA;
					break;

				default:
					row.cells[5].innerHTML = richiesta.statoCard + " Errore";
			}


			/* ******* richiesta.nome **/
			pulisciFigliElemento(row.cells[6]);
			row.cells[6].innerHTML = richiesta.nome;
			row.cells[6].id = "tda7_"+i;

			pulisciFigliElemento(row.cells[7]);
			row.cells[7].innerHTML = richiesta.cognome;
			row.cells[7].id = "tda8_"+i;
			/* **richiesta.datanascita*********richiesta.dataRich */
			pulisciFigliElemento(row.cells[8]);
			row.cells[8].innerHTML = richiesta.dataNascita;
			row.cells[8].id = "tda9_"+i;

			/* data proroga */
			pulisciFigliElemento(row.cells[9]);
			row.cells[9].innerHTML = richiesta.dataPrelievo;
			row.cells[9].id = "tda10_"+i;

			/* data ufficio */
			pulisciFigliElemento(row.cells[10]);
			row.cells[10].innerHTML = richiesta.ufficioSegnalamento;
			row.cells[10].id = "tda11_"+i;

			/* lettera richiesta */
			row.cells[11].id = "tda12_"+i;
			pulisciFigliElemento(row.cells[11]);
			var inputPdfRichAna = document.createElement("input");
			inputPdfRichAna.type = "hidden";
			inputPdfRichAna.id = "idPdfRichAna_" + i;
			inputPdfRichAna.name = "idPdfRichAna";
			if (richiesta.pdfRich === "1") {
				row.cells[11].cursor = "pointer";
				row.cells[11].onclick = (function(codiceRichiesta) { return function() { viewLettera(true, 'rich', codiceRichiesta); }; })(richiesta.codRich);
				row.cells[11].innerHTML = pdfLettere;
			} else {
				row.cells[11].cursor = "not-allowed";
				row.cells[11].innerHTML = '';
				inputPdfRichAna.value = "0";
				row.cells[11].appendChild(inputPdfRichAna);
			}
			/* lettera risposta */

			row.cells[12].id = "tda13_"+i;
			pulisciFigliElemento(row.cells[12]);
			var inputPdfRispAna = document.createElement("input");
			inputPdfRispAna.type = "hidden";
			inputPdfRispAna.id = "idPdfRispAna_" + i;
			inputPdfRispAna.name = "idPdfRispAna";
			if (richiesta.pdfResp === "1") {
				inputPdfRispAna.value = "1";
				row.cells[12].onclick = (function(codiceRichiesta, statoCard) { return function() { viewLettera(true, 'risp', codiceRichiesta, statoCard); }; })(richiesta.codRich, richiesta.statoCard);
				row.cells[12].innerHTML = pdfLettere;
			} else {
				row.cells[12].innerHTML = '';
				row.cells[12].cursor = "not-allowed";
				inputPdfRispAna.value = "0";
				row.cells[12].appendChild(inputPdfRispAna);
			}
			/*SE ABBIAMO UN RADIO BUTTON SELEZIONATO, RICHIAMIAMO LA FUNZIONE CHE ABILITA
			 * DISABILITA I PULSANTI*/
			if (radioSelected) {
				selRich_Ana(i, richiesta.codRich);
			}
			//}//if prova stato
		}/* fine numero richieste*/
	}
}
/* **********Fine******************* */
function getRadioChecked(codiceRichiesta) {
	return (codiceRichiesta === ULTIMA_RICHIESTA_SELEZIONATA_ANA);
}



function pulisciFigliElemento(elemento) {
	if (elemento != null) {
		while (elemento.firstChild != null) {
			elemento.removeChild(elemento.firstChild);
		}
	}
}
/*********************************************************************************************************
 * OF Carica la lista dei Motivi di Cancellazione PARZIALI per la maschera relativa alla cancellazione del prelievo  *
 * *******************************************************************************************************/



/* OF callback del nuovo service per i motivi di cancellazione della proroga (solo 2) */




//Funzione per la selezione del motivo di cancellazione 23/10/2013 permette di caricare la descrizione del motivo selezionato

function setReloadModelloCancellazioniProroga() {
	/*dwr.engine.setActiveReverseAjax(true);

	DwrAjaxServiceImplDescrizioneModelloCancellazioniProroga.getDescrizioneModelloCancellazioniProroga(dwr.util.getValue("MotivoCancellazioneProroga"), {
		callback: LoadDescrizioneProroga
	});*/
	/* modifica 08012020 */
	//ID_MOTIVO_CANCELLAZIONE_PROROGA = dwr.util.getValue("TextareaMotivoCancellazioneProroga");
    ID_MOTIVO_CANCELLAZIONE_PROROGA = document.getElementById("idMotivoCancellazioneProroga").value;
    $.ajax({
            type: "GET",
            contentType: "application/json; charset=utf-8",
            data: {
                "ID_MODELLO": ID_MOTIVO_CANCELLAZIONE_PROROGA
            },
            dataType: "text",
            cache: false,
            timeout: 600000,
            url: "getDescrizioneModelloCancellazioniProroga",
            success: function(result) {
                LoadDescrizioneProroga(result);
            }
        });
    ID_MOTIVO_CANCELLAZIONE_PROROGA = document.getElementById("idMotivoCancellazioneProroga").value;
}
// popola la textarea del motivo 

function LoadDescrizioneProroga(descrizione) {
	var text_area = document.getElementById("idTextareaMotivoCancellazioneProroga");
	text_area.value = descrizione;
}

/***************************************************************************************************
 * FINE MOTIVI DI CANCELLAZIONE PROROGA
 ************************************************************************************************






/*******************************************************************************************************
 ****************************************LOAD COMBO*****************************************************
 *******************************************************************************************************/

/********************************************************LOAD COMBO FINE *************************************/

/**Lettura del pdf al click sul nome di un elemento della
 * lista del risultato di ricerca anagrafica*/
function view_PDF_Ana_(codice_Afis, flag_Card) {
	var url_ = "/servlet/viewPDFCardAna?uid=" + utente + "&flagCard=" + flag_Card + "&codiceAfis=" + codice_Afis;
	//var url_ = "/servlet/viewPDFCardAna?codRich="+idR+"&uid="+utente+"&flagCard="+flag_Card+"&codiceAfis="+codice_Afis;
	document.forms[1].action = url_;
	document.forms[1].submit();
}

/* pulizia su selezione campi form */
function ControllaInvio(num) {

	/*alert (
			"nome " + document.forms[1].nomeAna.value 
			+ " Cognome " + document.forms[1].cognomeAna.value
			+ " datanascita " + document.forms[1].datanascita.value
			+ " datanascita " + document.forms[1].dataprelievo.value
			+ " comune " + document.forms[1].comune.value
			+ " ente " + document.forms[1].ente.value
			+ " tipoufficio " + document.forms[1].tipoufficio.value
			+ " ufficio " + document.forms[1].ufficio.value
			+ " AFIS " + document.forms[1].AFISana.value
			+ " CUI " + document.forms[1].CUIana.value
	);
	*/
	/* CUI */
	if (num == 1) {
		document.forms[1].nomeAna.value = '';
		document.forms[1].cognomeAna.value = '';
		document.forms[1].datanascita.value = '';
		document.forms[1].dataprelievo.value = '';
		document.forms[1].AFISana.value = '';
	}

	/* AFIS */
	else if (num == 2) {
		document.forms[1].nomeAna.value = '';
		document.forms[1].cognomeAna.value = '';
		document.forms[1].datanascita.value = '';
		document.forms[1].dataprelievo.value = '';
		document.forms[1].CUIana.value = '';
	}
	/* ANAGRAFICA */
	else if (num == 3) {
		document.forms[1].CUIana.value = '';
		document.forms[1].AFISana.value = '';
	}
	return;

} // fine ControllaInvio




/* OF Check dei 6 campi nella maschera di ricerca prima di inviare alla action */
function goAna(wich) {
	/* globals */
	var xAFIS = document.forms[1].AFISana.value.toUpperCase();
	var nA = xAFIS.length;
	var xCUI = document.forms[1].CUIana.value.toUpperCase();
	var nCUI = xCUI.length;
	// campi per le funzioni	
	//alert(document.forms[1].nomeAna.value);	

	// cui
	if (wich == 1) {
		//alert (xCUI, wich);
		if (document.forms[1].CUIana.value == '' || document.forms[1].CUIana.value == null) {
			errorBar(valorizzaErrore('16'), delay);
			document.forms[1].CUIana.value = "";
			document.forms[1].CUIana.focus();
			return;
		}
		else if (nCUI < 7) {
			errorBar(valorizzaErrore('17'), delay);
			document.forms[1].CUIana.value = "";
			document.forms[1].CUIana.focus();
		}
		else {
			ControllaInvio(1);
			//xCUI.toUpperCase();
			//alert (xCUI, wich);
			document.forms[1].CUIana.value = xCUI;
			document.forms[1].action = "/newRichAna?flagControlloCheckUser=1";
			//document.forms[1].action =  /*[[@{/newRichAna?flagControlloCheckUser=1}]]*/ 'newRichAna?flagControlloCheckUser=1';
			document.forms[1].submit();
		}

	}

	// afis
	else if (wich == 2) {
		if (document.forms[1].AFISana.value == '' || document.forms[1].AFISana.value == null) {
			errorBar(valorizzaErrore('14'), delay);
			document.forms[1].AFISana.value = "";
			document.forms[1].AFISana.focus();
			return;
		}
		else if (nA < 7) {
			errorBar(valorizzaErrore('15'), delay);
			document.forms[1].AFISana.value = "";
			document.forms[1].AFISana.focus();
		}
		else {
			ControllaInvio(2);
			document.forms[1].AFISana.value = xAFIS;
			document.forms[1].action = "/newRichAna?flagControlloCheckUser=1";
			//document.forms[1].action = /*[[@{/newRichAna?flagControlloCheckUser=1}]]*/ 'newRichAna?flagControlloCheckUser=1';
			document.forms[1].submit();
		}
	}

	// anagrafica 
	else if (wich == 3) { 		
		var re_not_all = /^([a-zA-Zàèìòù '])+$/;
		var espressione = /^[0-9]{2}\/[0-9]{2}\/[0-9]{4}$/;

		if (document.forms[1].nomeAna.value == '' ||
			!re_not_all.test(document.forms[1].nomeAna.value)

		) {
			errorBar(valorizzaErrore('4'), delay);
			document.forms[1].nomeAna.focus();
			return;
		}
		else
			if (document.forms[1].cognomeAna.value == '' ||
				!re_not_all.test(document.forms[1].cognomeAna.value)
			) {
				errorBar(valorizzaErrore('5'), delay);
				document.forms[1].cognomeAna.focus();
				return;
			}
			else
				//alert(document.forms[1].datanascita.value);	 
				//Controllo campo data di nascita                
				if (document.forms[1].datanascita.value == '' ||
					document.forms[1].datanascita.value.substring(2, 3) != '/' ||
					document.forms[1].datanascita.value.substring(5, 6) != '/' ||
					isNaN(document.forms[1].datanascita.value.substring(0, 2)) ||
					isNaN(document.forms[1].datanascita.value.substring(3, 5)) ||
					isNaN(document.forms[1].datanascita.value.substring(6, 10))) {
					errorBar(valorizzaErrore('6'), delay);
					/*alert("Inserire la data di nascita in formato gg/mm/aaaa");*/
					document.forms[1].datanascita.value = "";
					document.forms[1].datanascita.focus();
					return;
				}
				else if (document.forms[1].datanascita.value.substring(0, 2) > '31') {
					errorBar(valorizzaErrore('7'), delay);
					document.forms[1].datanascita.focus();
					return;
				}
				else if (document.forms[1].datanascita.value.substring(3, 5) > '12') {
					errorBar(valorizzaErrore('8'), delay);
					document.forms[1].datanascita.focus();
					return;
				}
				else if (document.forms[1].datanascita.value.substring(6, 10) == '' ||
					!espressione.test(document.forms[1].datanascita.value)
				) {
					errorBar(valorizzaErrore('9'), delay);
					document.forms[1].datanascita.focus();
					return;
				}


				// }//Controllo campo data di nascita
				else

					//Controllo campo data prelievo 
					if (document.forms[1].dataprelievo.value == '' ||
						document.forms[1].dataprelievo.value.substring(2, 3) != '/' ||
						document.forms[1].dataprelievo.value.substring(5, 6) != '/' ||
						isNaN(document.forms[1].dataprelievo.value.substring(0, 2)) ||
						isNaN(document.forms[1].dataprelievo.value.substring(3, 5)) ||
						isNaN(document.forms[1].dataprelievo.value.substring(6, 10))) {

						errorBar(valorizzaErrore('10'), delay);

						/*alert("Inserire la data prelievo in formato gg/mm/aaaa");*/

						document.forms[1].dataprelievo.value = "";
						document.forms[1].dataprelievo.focus();
						return;
					}
					else if (document.forms[1].dataprelievo.value.substring(0, 2) > '31' ||
						document.forms[1].dataprelievo.value.substring(0, 2) < '01'
					) {
						errorBar(valorizzaErrore('11'), delay);
						document.forms[1].dataprelievo.focus();
						return;
					}
					else if (document.forms[1].dataprelievo.value.substring(3, 5) > '12' ||
						document.forms[1].dataprelievo.value.substring(3, 5) < '01'
					) {
						errorBar(valorizzaErrore('12'), delay);
						//document.forms[1].datanascita.value = "";
						document.forms[1].dataprelievo.focus();
						return;
					}
					else if (document.forms[1].dataprelievo.value.substring(6, 10) == '' ||
						!espressione.test(document.forms[1].dataprelievo.value)
					) {
						errorBar(valorizzaErrore('13'), delay);
						document.forms[1].dataprelievo.focus();
						return;
					}
					//}

					// finally submit                   
					else {
						ControllaInvio(3);
						document.forms[1].action = "/newRichAna?flagControlloCheckUser=1";
						//document.forms[1].action =/*[[@{/newRichAna?flagControlloCheckUser=1}]]*/ 'newRichAna?flagControlloCheckUser=1';
						document.forms[1].submit();
					}
	} // wich 3

	else if (wich == 4) // codifica
	{
		var XOFFICE2 = document.forms[1].idSelectUfficioConsultazioneAna.value;
		//alert ( "ufficio" + XOFFICE2);
		if ((XOFFICE2 == null) || (XOFFICE2 == "")) {
			errorBar(valorizzaErrore('19'), delay);
			document.forms[1].idSelectUfficioConsultazioneAna.focus();
			return false;
		}
		else
		    checkExistRichAnaDuplicati();
	} // wich 4

	else if (wich == 5) // modifica 19 20 21
	{
		var XMOTIVO = document.forms[1].idSelectMotivo.value;
		var XOFFICEmodifica = document.forms[1].idSelectUfficioConsultazioneAna2.value;

		//alert ( "ufficio: " + XOFFICEmodifica + " ! motivo" + XMOTIVO);

		if ((XMOTIVO == null || XMOTIVO == "") && (XOFFICEmodifica == null || XOFFICEmodifica == "")) {
			errorBar(valorizzaErrore('22'), delay);
			document.forms[1].idSelectUfficioConsultazioneAna2.focus();
			return false;
		}

		else if ((XMOTIVO == null) || (XMOTIVO == "")) {
			errorBar(valorizzaErrore('21'), delay);
			document.forms[1].idSelectMotivo.focus();
			return false;
		}

		else if ((XOFFICEmodifica == null) || (XOFFICEmodifica == "")) {
			errorBar(valorizzaErrore('20'), delay);
			document.forms[1].idSelectUfficioConsultazioneAna2.focus();
			return false;
		}

            checkExistRichAnaDuplicati();

	} // wich 5




	else if (wich == 6) // cancellazione proroga
	{
		var XPROROGA = document.forms[1].idMotivoCancellazioneProroga.value;
		var XOFFICE = document.forms[1].SelectUfficioConAnaCanc.value;

		//alert ( "ufficio: " + XOFFICE + " ! motivo" + XPROROGA);

		if ((XPROROGA == null || XPROROGA == "") && (XOFFICE == null || XOFFICE == "")) {
			errorBar(valorizzaErrore('22'), delay);
			document.forms[1].idSelectUfficioConsultazioneAna2.focus();
			return false;
		}

		else if ((XPROROGA == null) || (XPROROGA == "")) {
			errorBar(valorizzaErrore('21'), delay);
			document.forms[1].idSelectMotivo.focus();
			return false;
		}

		else if ((XOFFICE == null) || (XOFFICE == "")) {
			errorBar(valorizzaErrore('20'), delay);
			document.forms[1].idSelectUfficioConsultazioneAna2.focus();
			return false;
		}
		else
		    checkExistRichAnaDuplicati();
		return;
	} // wich 6

	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	else if (wich == 7) // ripetizione prelievo
	{
		var XOFFICE2 = document.forms[1].idSelectUfficioRipetizioneAna.value;
		if ((XOFFICE2 == null) || (XOFFICE2 == "")) {
			errorBar(valorizzaErrore('35'), delay);
			document.forms[1].idSelectUfficioRipetizioneAna.focus();
			return false;
		}
		else {
		    var idRichSel = document.getElementById('idSelectUfficioRipetizioneAna');
        	if (idRichSel == null || idRichSel == "") {
                alert("Selezionare una Richiesta");
                return false;
            }
            else{
                apriFinestraModale("openRipetizione");
                document.forms[1].MotivoRipetizionePrelievo.focus();
            }
		}
		//		inviaRichiestaAna('I',4);
	} // wich 7
	// Stefano Paganini 27/07/2021 - FINE MODIFICA

	else if (wich == 8) // annullamento prelievo
    	{
    		var XOFFICE3 = document.forms[1].idSelectUfficioAnnullamentoAna.value;
    		var XMOTANN = document.forms[1].idModelloMotivoAnnullamentoAna.value;
    		if ((XOFFICE3 == null) || (XOFFICE3 == "") && (XMOTANN == null) || (XMOTANN == "")) {
    			errorBar(valorizzaErrore('38'), delay);
    			document.forms[1].idSelectUfficioAnnullamentoAna.focus();
    			return false;

    		}
    	    else if ((XOFFICE3 == null) || (XOFFICE3 == "")){
    	        errorBar(valorizzaErrore('36'), delay);
                document.forms[1].idSelectUfficioAnnullamentoAna.focus();
                return false;
    	    }
    	    else if ((XMOTANN == null) || (XMOTANN == "")){
                errorBar(valorizzaErrore('37'), delay);
                document.forms[1].idModelloMotivoAnnullamentoAna.focus();
                return false;
            }
    		else {
    		    var idRichSel = document.getElementById('idSelectUfficioAnnullamentoAna');
                if (idRichSel == null || idRichSel == "") {
                    alert("Selezionare una Richiesta");
                    return false;
                }
                else
    			    checkExistRichAnaDuplicati();
    		}

    	}

}//goAna



/**dg Funzione Esci */
function esci() {
	document.forms[1].action = "/?flgExit=1";
	document.forms[1].submit();
}
/* OF: Chiude la finestra dei risultati*/
function eliminaCloseAna() {
	$("#openUserList").toggle('fade', 100);
	$("#Legenda").toggle('fade', 200);
	$("#divFooterAna").toggle('fade', 300);
	$("#idTabellaIntestazioneAna").toggle('fade', 400);
	$("#SelezionaRicerca").toggle('fade', 500);
}

/**OF: Apre la finestra per la visualizzazione del risultato di ricerca*/
function apriFinestraRisultato(idFinestraRisultato) {
	var finestra = document.getElementById(idFinestraRisultato);

	if (finestra != null) {
		/* FRA Nuovo codice per div in pagina */
		$("#SelezionaRicerca").toggle('fade', 500);
		$("#idTabellaIntestazioneAna").toggle('fade', 400);
		$("#divFooterAna").toggle('fade', 300);
		$("#Legenda").toggle('fade', 200);
		$(finestra).toggle('fade', 100);
	}
}


/**dg:Chiude la finestra dei risultati**/
function chiudiFinestraModale(idFinestraModale) {
	//	alert('chiudiFinestraModale(' + idFinestraModale + ')');
	var finestra = document.getElementById(idFinestraModale);
	if (finestra != null) {
		finestra.style.display = "none";
		disableModalWindow();
	}
}

/* OF A seguito del submit passa qui e decide se aprire la lista o meno */

function apriEsitoRicercaAna(esito, count) {
	//Disabilitiamo il pulsante conferma
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	var pulsanteRichiestaRipetizione = document.getElementById("richiestaRipetizione");
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	var pulsanteRichiestaAnnullamento = document.getElementById("richiestaAnnullamento");
	var pulsanteRichiestaCodifica = document.getElementById("richiestaCodifica");
	var pulsanteModificaMotivoPrelievo = document.getElementById("richiestaModificaPrelievo");
	var pulsanteCancellazioneProroga = document.getElementById("richiestaCancellazioneProroga");

	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	pulsanteRichiestaRipetizione.disabled = true;
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	pulsanteRichiestaAnnullamento.disabled = true;
	pulsanteRichiestaCodifica.disabled = true;
	pulsanteModificaMotivoPrelievo.disabled = true;
	pulsanteCancellazioneProroga.disabled = true;

	if (esito == '0' && count > 0)
		HelpContestuale(6),
			NascondiListaRichieste(3, "openUserList");
	else if (esito == '100')
		errorBar(valorizzaErrore('99'), delay);

}

var idNomeAna;
var idCognomeAna;
var idDatanascita;
var idDataprelievo;
var idUfficio;
var idCodPrelAna;
var idcodBarra;
var idDataSegnalamento;
var idUfficioSegnalamento;
var idFlagTipoPrelievo;
var idMotivoSegnalamento;
var idTipologia;

var tipoRichAna;


function pulsanteDisabilitato() {
	return "Funzione non abilitata per questa selezione del dato";
}

/* OF:Funzione che permette il prelievo dei campi del record selezionato dall'utente*/
function selRichRisp(idx, codiceRichiesta) {   // Gestione dei pulsanti
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	var pulsanteRichiestaRipetizione = document.getElementById("richiestaRipetizione");
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	var pulsanteRichiestaAnnullamento = document.getElementById("richiestaAnnullamento");
	var pulsanteRichiestaCodifica = document.getElementById("richiestaCodifica");
	var pulsanteModificaMotivoPrelievo = document.getElementById("richiestaModificaPrelievo");
	var pulsanteCancellazioneProroga = document.getElementById("richiestaCancellazioneProroga");

	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	pulsanteRichiestaRipetizione.disabled = true;
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	pulsanteRichiestaAnnullamento.disabled = true;
	pulsanteRichiestaCodifica.disabled = true;
	pulsanteModificaMotivoPrelievo.disabled = true;
	pulsanteCancellazioneProroga.disabled = true;






	/* prelievo dei campi del form */

	idNomeAna = document.getElementById("id_nome_" + idx).value;
	idCognomeAna = document.getElementById("id_cognome_" + idx).value;
	idDatanascita = document.getElementById("id_datanascita_" + idx).value;
	idDataprelievo = document.getElementById("id_dataprelievo_" + idx).value;
	idUfficio = document.getElementById("id_ufficioprelievo_" + idx).value;

	idCodPrelAna = document.getElementById("id_CodPrel_" + idx).value;
	idcodBarra = document.getElementById("id_CodBarra_" + idx).value;
	idDataSegnalamento = document.getElementById("id_dataSegnalamento_" + idx).value;
	idUfficioSegnalamento = document.getElementById("id_ufficioSegnalamento_" + idx).value;
	idFlagTipoPrelievo = document.getElementById("id_FlagTipoPrelievo_" + idx).value;
	idMotivoSegnalamento = document.getElementById("id_motivoSegnalamento_" + idx).value;

	idTipologia = document.getElementById("id_tipologia_" + idx).value;
	idDescrizioneUfficioPrelievo = document.getElementById("id_DescrizioneUfficioPrelievo_" + idx).value;
	idDescrizioneMotivoConvalida = document.getElementById("id_DescrizioneMotivoConvalida_" + idx).value;


	//alert("debug " + idTipologia + " " + idNomeAna + " " + idCognomeAna + " " + idDataprelievo + " " + idcodBarra + " " + idDescrizioneUfficioPrelievo + " " + idDescrizioneMotivoConvalida + " flag " + idFlagTipoPrelievo );

	// comandiRichiesteAnagrafica
	var titolopulsanteModificaMotivoPrelievo = "Modifica motivo della convalida";
	var titolopulsanteCancellazioneProroga = "Richiesta di cancellazione Proroga";
	var titolopulsanteRichiestaCodifica = "Richiesta di Codifica";
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	var titolopulsanteRichiestaRipetizione = "Richiesta di Ripetizione Prelievo";
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	var titolopulsanteRichiestaAnnullamento = "Richiesta di Annullamento Prelievo";


	if (idFlagTipoPrelievo != "A") {
		//alert("Flag " + idFlagTipoPrelievo);
		pulsanteModificaMotivoPrelievo.disabled = false;
		pulsanteModificaMotivoPrelievo.style.visibility = "visible";
		pulsanteModificaMotivoPrelievo.title = titolopulsanteModificaMotivoPrelievo;
	}

	if (idTipologia == "PROROGA") {
		//alert ("proroga! " + idTipologia);
		pulsanteCancellazioneProroga.disabled = false;
		pulsanteCancellazioneProroga.title = titolopulsanteCancellazioneProroga;
		pulsanteRichiestaCodifica.disabled = true;
		pulsanteRichiestaCodifica.setAttribute('title', '');
		pulsanteRichiestaCodifica.setAttribute('title', pulsanteDisabilitato());
		// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
		pulsanteRichiestaRipetizione.disabled = true;
		pulsanteRichiestaRipetizione.setAttribute('title', '');
		pulsanteRichiestaRipetizione.setAttribute('title', pulsanteDisabilitato());
		// Stefano Paganini 27/07/2021 - FINE MODIFICA
	}


	else if (idTipologia == "PRELIEVO") {
		//alert ("proroga! " + idTipologia);
		pulsanteCancellazioneProroga.disabled = true;
		pulsanteCancellazioneProroga.setAttribute('title', pulsanteDisabilitato());
		pulsanteRichiestaCodifica.disabled = false;
		// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
		pulsanteRichiestaRipetizione.disabled = false;
		// Stefano Paganini 27/07/2021 - FINE MODIFICA
		pulsanteRichiestaAnnullamento.disabled = false;
	}
	//pulsanteRichiestaCodifica.disabled = false;
	pulsanteRichiestaCodifica.title = titolopulsanteRichiestaCodifica;
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	pulsanteRichiestaRipetizione.title = titolopulsanteRichiestaRipetizione;
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	pulsanteRichiestaAnnullamento.title = titolopulsanteRichiestaAnnullamento;

}


/**Funzione che permette l'eliminazione logica di un record nella tabella dna_richieste per Anagrafica*/
/*function selRich_Ana(idxx,codiceRichiesta)*/
function selRich_Ana(idx, codiceRichiesta) {
	ULTIMA_RICHIESTA_SELEZIONATA_ANA = codiceRichiesta;
	/* OF pare che si debba gestire idx */
	id_RichSel = document.getElementById("idAna_" + idx).value;
	idx_StatoCard_ = document.getElementById("idStatoCard_" + idx).value;

	var pulsanteElimina = document.getElementById("elimina");
	if (pulsanteElimina != null) {

		if (idx_StatoCard_ != 2 && idx_StatoCard_ != 3) {
			/*DISABILITIAMO IL PULSANTE*/
			pulsanteElimina.disabled = true;
		}
		else {
			/*ABILITIAMO IL PULSANTE*/
			pulsanteElimina.disabled = false;
		}
	}
}


function mostraDatiSelezionati(show) {
	if (show == 1) {
		$('#afterResults').show('fade', 600);
		// alert("debug " + idTipologia + " " + idNomeAna + " " + idCognomeAna + " " + idDataprelievo + " " + idcodBarra + " " + idDescrizioneUfficioPrelievo + " " + idDescrizioneMotivoConvalida );

		$('#tipologiaPrelievo').append(idTipologia);
		$('#tdNomeAna').append(idNomeAna);
		$('#tdCognomeAna').append(idCognomeAna);
		$('#codBarra1').append(idcodBarra);
		var nuovadata = formattaData(idDataprelievo);
		$('#dataPrelievo').append(nuovadata);
		//$('#dataPrelievo').append(" " +idDataprelievo);
		$('#ufficioPrelievo').append(idDescrizioneUfficioPrelievo);
		$('#motivoPrelievo').append(idDescrizioneMotivoConvalida);
		$('#flagPrelievo').append(idFlagTipoPrelievo);
	}

	else if (show == 2) {
		clearForms();
		$('#afterResults').hide('fade', 600);
		$('#tipologiaPrelievo').empty();
		$('#tdNomeAna').empty();
		$('#tdCognomeAna').empty();
		$('#codBarra1').empty();
		$('#dataPrelievo').empty();
		$('#ufficioPrelievo').empty();
		$('#motivoPrelievo').empty();
		$('#flagPrelievo').empty();
	}


}

/**Funzione permette di passare tutti i parametri alla Action NewRichActionAna
 * per realizzare l'inserimento della richiesta da parte dell'utente nel db*/
function inviaRichiestaAna(Operazione, QualeUfficio) {
	switch (QualeUfficio) {
		// CODIFICA
		case 1:
			var tagSelect = document.getElementById("idSelectUfficioConsultazioneAna");
			break;

		// MODIFICA MOTIVO PRELIECO O PROROGA
		case 2:
			var tagSelect = document.getElementById("idSelectUfficioConsultazioneAna2");
			break;

		// CANCELLAZIONE PROROGA
		case 3:
			// SelectUfficioConAnaCanc			
			var tagSelect = document.getElementById("SelectUfficioConAnaCanc");
			break;

		// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
		// RIPETIZIONE PRELIEVO
		case 4:
			var tagSelect = document.getElementById("idSelectUfficioRipetizioneAna");
			break;
		// Stefano Paganini 27/07/2021 - FINE MODIFICA
		case 5:
        	var tagSelect = document.getElementById("idSelectUfficioAnnullamentoAna");
        	break;

		default:
			var tagSelect = document.getElementById("idSelectUfficioConsultazioneAna");
	}

	var elementSelected = null;
	var childElem = null;

	var elementSelected1 = null;
	var childElem1 = null;

	var elementSelected2 = null;
	var childElem2 = null;

	var elementSelected3 = null;
	var childElem3 = null;

	var motivoSelezionato = document.getElementById("idSelectMotivo");
	var motivoCancellazioneProroga = document.getElementById("idMotivoCancellazioneProroga");
	// Stefano Paganini 05/08/2021 - INIZIO MODIFICA
	var elementSelected4 = null;
	var childElem4 = null;

	var elementSelected5 = null;
	var childElem5 = null;
	var codUfficioAG = document.getElementById("CodUfficioAG");
	var dataProvvedimento = document.getElementById("dataProvvedimento");
	var numeroProvvedimento = document.getElementById("numeroProvvedimento");
	// Stefano Paganini 05/08/2021 - FINE MODIFICA

	//var tagSelect = document.getElementById("idSelectUfficioConsultazioneAna");
	var noteCancellazioneAna = null;



	/* UFFICIO */
	if (tagSelect != null) {
		for (var i = 0; (i < tagSelect.options.length && elementSelected == null); i++) {
			childElem1 = tagSelect.options[i];
			if (childElem1.selected) {
				elementSelected1 = childElem1.value;
			}
		}
		document.forms[1].UfficioLavorazioneAna.value = elementSelected1;



		//GESTIONE MOTIVO CANCELLAZIONE/////////////////////////////////////////////////////////////////
		if (Operazione == "E") {
			noteCancellazioneAna = document.getElementById("idTextareaMotivoCancellazioneProroga").value;


			if (motivoCancellazioneProroga != null) {
				for (var i = 0; (i < motivoCancellazioneProroga.options.length && elementSelected2 == null); i++) {
					childElem2 = motivoCancellazioneProroga.options[i];
					if (childElem2.selected)
						elementSelected2 = childElem2.value;
				}
				/*QUI ABBIAMO IL MOTIVO SELEZIONATO*/
				document.forms[1].idMotivoCancellazioneProroga.value = elementSelected2;

			}
			else
				motivoCancellazioneProroga = null;


		}




		//GESTIONE MOTIVO MODIFICA CONVALIDA/////////////////////////////////////////////////////////////////


		if (motivoSelezionato != null && Operazione == "MP") {

			for (var i = 0; (i < motivoSelezionato.options.length && elementSelected3 == null); i++) {
				childElem3 = motivoSelezionato.options[i];
				if (childElem3.selected)
					elementSelected3 = childElem3.value;
			}
			//alert ( elementSelected3 );
			//document.forms[1].motivoSelezionato = elementSelected3;

			if (idTipologia == "PROROGA" && Operazione == "MP") {
				Operazione = "P";
			}
			else if (idTipologia == "PRELIEVO" && Operazione == "MP") {
				Operazione = "M";
			}
		}
		else
			motivoSelezionato = null;

		// Stefano Paganini 06/08/2021 - INIZIO MODIFICA
		//GESTIONE MOTIVO RIPETIZIONE /////////////////////////////////////////////////////////////////
		if (Operazione == "I") {
			dataProvvedimento = document.getElementById("dataProvvedimento").value;
			numeroProvvedimento = document.getElementById("numeroProvvedimento").value;
			codUfficioAG = document.getElementById("CodUfficioAG").value;

            if (codUfficioAG == '' || codUfficioAG == null) {
                errorBar(valorizzaErrore('32'), delay);
                document.forms[1].searchTerm.value = '';
                document.forms[1].codUfficioAG.value = '';
                document.forms[1].searchTerm.focus();
                return;
            }

            if (numeroProvvedimento == '' || numeroProvvedimento == null) {
                errorBar(valorizzaErrore('33'), delay);
                document.forms[1].numeroProvvedimento.value = '';
                document.forms[1].numeroProvvedimento.focus();
                return;
            }

            if (dataProvvedimento == '' || dataProvvedimento == null) {
                errorBar(valorizzaErrore('34'), delay);
                document.forms[1].dataProvvedimento.value = '';
                document.forms[1].dataProvvedimento.focus();
                return;
            }

	        var motivoRipetizionePrelievo = document.getElementById("MotivoRipetizionePrelievo");

			if (motivoRipetizionePrelievo != null) {
				for (var i = 0; (i < motivoRipetizionePrelievo.options.length && elementSelected4 == null); i++) {
					childElem4 = motivoRipetizionePrelievo.options[i];
					if (childElem4.selected) {
						elementSelected4 = childElem4.value;
					}
				}
				document.forms[1].motivoRipetizionePrelievo.value = elementSelected4;
			}
			else {
				motivoRipetizionePrelievo = null;
			}
		}
		// Stefano Paganini 06/08/2021 - FINE MODIFICA

		//////////////////////////////

        var motivoAnnullamentoPrelievo = null;

        // GESTIONE ANNULLAMENTO RICHIESTA PRELIEVO
        if (Operazione == "J") {

            motivoAnnullamentoPrelievo = document.getElementById("idModelloMotivoAnnullamentoAna");

            if (motivoAnnullamentoPrelievo != null) {
            	for (var i = 0; (i < motivoAnnullamentoPrelievo.options.length && elementSelected5 == null); i++) {
            		childElem5 = motivoAnnullamentoPrelievo.options[i];
            		if (childElem5.selected) {
            			elementSelected5 = childElem5.value;
            		}
            	}
            	document.forms[1].motivoAnnullamentoPrelievo.value = elementSelected5;
            }

        }

		/*impostazione dei campi prelevati dal record*/
		document.forms[1].nomeAna.value = idNomeAna.toUpperCase();  
		document.forms[1].cognomeAna.value = idCognomeAna.toUpperCase(); 		

		document.forms[1].datanascita.value = idDatanascita;
		document.forms[1].dataprelievo.value = idDataprelievo;
		document.forms[1].UfficioPrelievo.value = idUfficio;
		document.forms[1].codPrelAna.value = idCodPrelAna;
		document.forms[1].codBarra.value = idcodBarra;
		document.forms[1].dataSegnalamento.value = idDataSegnalamento;
		document.forms[1].UfficioSegnalamento.value = idDescrizioneUfficioPrelievo;
		document.forms[1].FlagTipoPrelievo.value = idFlagTipoPrelievo;
		document.forms[1].idMotivoCancellazioneProroga.value = elementSelected2;
		document.forms[1].noteCancellazioneAna.value = noteCancellazioneAna;
		document.forms[1].MotivoPrelievo.value = elementSelected3;

		//		Stefano Paganini 05/08/2021 - INIZIO MODIFICA
		//		document.forms[1].codUfficioAG.value = elementSelected5;
		document.forms[1].codUfficioAG.value = codUfficioAG;
		document.forms[1].motivoRipetizionePrelievo.value = elementSelected4;
		document.forms[1].dataProvvedimento.value = dataProvvedimento;
		document.forms[1].numeroProvvedimento.value = numeroProvvedimento;
		document.forms[1].motivoAnnullamentoPrelievo.value = elementSelected5;
		//		Stefano Paganini 05/08/2021 - FINE MODIFICA

		//Facciamo la submit verso l'Action newRichAna
		//.do?elimina=1&rich="+idRichSel

		document.forms[1].action = "/newRichAna?flagIns=1&Operazione=" + Operazione;
		document.forms[1].submit();
		//Ripuliamo tutti i campi

		// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
		chiudiFinestraModale("richiestaRipetizioneAna");
		// Stefano Paganini 27/07/2021 - FINE MODIFICA
		chiudiFinestraModale("richiestaDecodificaAna");
		chiudiFinestraModale("idSelezionaMotivo");
		chiudiFinestraModale("richiestaAnnullamentoAna");

		document.forms[1].UfficioLavorazioneAna.value = "";
		document.forms[1].nomeAna.value = "";
		document.forms[1].cognomeAna.value = "";
		document.forms[1].datanascita.value = "";
		document.forms[1].dataprelievo.value = "";
		document.forms[1].UfficioPrelievo.value = "";
		document.forms[1].codPrelAna.value = "";
		document.forms[1].codBarra.value = "";
		document.forms[1].dataSegnalamento.value = "";
		document.forms[1].UfficioSegnalamento.value = "";
		document.forms[1].FlagTipoPrelievo.value = "";
		document.forms[1].idSelectMotivo.value = "";
		document.forms[1].idSelectUfficioConsultazioneAna.value = "";
		document.forms[1].idMotivoCancellazioneProroga.value = "";
		document.forms[1].TextareaMotivoCancellazioneProroga.value = "";
		document.forms[1].noteCancellazioneAna.value = "";
		document.forms[1].MotivoPrelievo.value = "";
		// Stefano Paganini 05/08/2021 - INIZIO MODIFICA
		document.forms[1].codUfficioAG.value = "";
		document.forms[1].MotivoRipetizionePrelievo.value = "";
		// Stefano Paganini 05/08/2021 - FINE MODIFICA
		document.forms[1].motivoAnnullamentoPrelievo.value = "";
	}
}


// DescMotivConv

function preEliminaRichiestaAna(opss) {
	if (id_RichSel != null && id_RichSel != "") {
		//alert (id_RichSel);	
		if (opss == 1) {
			$('#Menu').hide();
			$('#selezionaRicerca').hide();
			$('#confermaEliminazioneAna').show();
			$('#numeroAna').text(id_RichSel);
		}
		else if (opss == 2) {
			$('#Menu').show();
			$('#selezionaRicerca').show();
			$('#confermaEliminazioneAna').hide();
			$('#numeroAna').text(id_RichSel);
		}
	}
	else { errorBar(valorizzaErrore('26'), delay); }
};



function eliminaAna() {
	if (id_RichSel != null && id_RichSel != "") {
		document.forms[1].action = "/newRichAna?flag_EliminaAna=1&richAna=" + id_RichSel;
		document.forms[1].submit();
	}
	else {
		return;
	}
}

function pulisciCampiFormAna() {
	document.forms[1].UfficioLavorazioneAna.value = "";
	document.forms[1].MotivoPrelievo.value = "";
	document.forms[1].nomeAna.value = "";
	document.forms[1].cognomeAna.value = "";
	document.forms[1].datanascita.value = "";
	document.forms[1].dataprelievo.value = "";
	document.forms[1].UfficioPrelievo.value = "";
	document.forms[1].codPrelAna.value = "";
	document.forms[1].codBarra.value = "";
	document.forms[1].dataSegnalamento.value = "";
	document.forms[1].UfficioSegnalamento.value = "";
	document.forms[1].FlagTipoPrelievo.value = "";
	flagIns = "";
}



function aggiornaLista() {
	document.forms[1].nomeAna.value = "";
	document.forms[1].cognomeAna.value = "";
	document.forms[1].datanascita.value = "";
	document.forms[1].dataprelievo.value = "";
	/* TODO passare se possibile solo la tab */
	document.forms[1].action = "/newRichAna";
	document.forms[1].submit();
}



function resizeTableAna() {
	var tabellaRichieste = document.getElementById("idTabellaIntestazioneAna");
	var divFooter = document.getElementById("divFooterAna");
	if (tabellaRichieste != null && divFooter != null) {
		var altezzaFooter = divFooter.offsetTop;
		var altezzaTabella = tabellaRichieste.offsetTop;
		var nuovaAltezza = (altezzaFooter - altezzaTabella);
		if (nuovaAltezza >= 0) {
			var divScrollBody = document.getElementById("scrollBodyAna");
			if (divScrollBody != null) {
				nuovaAltezza = (nuovaAltezza - divFooter.offsetHeight);
				divScrollBody.style.height = nuovaAltezza + "px";
			}
		}
	}

	var tabella = document.getElementById("tabAna");
	var div = parent.document.getElementById("scrollBodyAna");
	if (tabella != null && div != null) {
		if (tabella.clientHeight >= div.clientHeight) {
			/*Regoliamo le larghezze delle td della tabella*/
			for (var i = 0; i < tabella.rows.length; i++) {
				var row = tabella.rows[i];
				for (var j = 0; j < row.cells.length; j++) {
					if (row.cells[j].id == TDa_DATA) {
						row.cells[j].style.width = NUOVO_VALORE_TDa_DATA;
					} else if (row.cells[j].id == TDa_LETTERA_RICH) {
						row.cells[j].style.width = NUOVO_VALORE_TDa_LETTERA_RICH;
					} else if (row.cells[j].id == TDa_LETTERA_RISP) {
						row.cells[j].style.width = NUOVO_VALORE_TDa_LETTERA_RISP;
					}
				}
			}
			valoriTdModificati = true;
		}
	}
}
/**setta la posizione dei bottone elimina ed aggiorna, nonche la legenda*/


function disabilitaPosizioneAssolutaAna() {
	var footerButtons = document.getElementById("divFooterAna");
	var legenda = document.getElementById("legendaColoriAna");
	if (footerButtons != null && legenda != null) {
		footerButtons.style.position = "relative";
		footerButtons.style.bottom = "-10px";
		legenda.style.position = "relative";
		legenda.style.marginTop = "-1.99%";
	}
}


/*Funzione di messaggio*/
function stampaMessaggioServerAna(messaggio) {
	if (messaggio != null && messaggio != "") {
		//alert(messaggio);
	}
	document.forms[1].nomeAna.value = "";
	document.forms[1].cognomeAna.value = "";
	document.forms[1].datanascita.value = "";
	document.forms[1].dataprelievo.value = "";
}


function formattaData(data) {
	// yyyymmgg
	// 01234567	
	var gg = data.substr(6, 2);
	var mm = data.substr(4, 2);
	var yy = data.substr(0, 4);
	var nuovadata = gg + "/" + mm + "/" + yy;
	return nuovadata
}

function hndChar(campo) {
	campi = "&><";
	valore = campo.value;
	for (i = 0; i < valore.length; i++) {
		if (campi.indexOf(valore.charAt(i)) != -1) {
			alert("Non utilizzare i caratteri: & < >");
			campo.value = valore.substr(0, i);
			if (valore.length > i) {
				campo.value = valore.substr(0, i) + valore.substr(i + 1, valore.length);
			}
			campo.focus();
			break;
		}
	}
}

// Stefano Paganini 04/08/2021 - INIZIO MODIFICA
function checkExistRichAnaDuplicati() {
    console.log("controllo duplicati ana");

    tipoRichAna = document.forms[0].tipo.value;

	$.ajax({
        type: "GET",
        contentType: "application/json; charset=utf-8",
        data: {
            "codPrel": idCodPrelAna,
            "tipoRich": tipoRichAna,
            "ufficio": idUfficio
        },
        dataType: "json",
        cache: false,
        timeout: 600000,
        url: "getRichiesteCodPrel",
        success: function(result) {
            LoadControlloRichiestaAnaDupl(result);
        }
    });
}

function LoadControlloRichiestaAnaDupl(nrRich){
    console.log("n rich ana dupl trovate:", nrRich);
    if(nrRich!=null && parseInt(nrRich)>0){
    	if(tipoRichAna=='I')
            chiudiFinestraModale("openRipetizione");
    	apriFinestraModale("controlloRichiesteAnaDupl");
    	console.log("Esistono duplicati ana");
    }else {
        checkExistRichAnaGen();
    }

}

function checkExistRichAnaGen(){
    console.log("Non esistono duplicati ana, controllo altre richieste.");

    var tipoRich = "-";

    $.ajax({
                type: "GET",
                contentType: "application/json; charset=utf-8",
                data: {
                    "codPrel": idCodPrelAna,
                    "tipoRich": tipoRich,
                    "ufficio": idUfficio
                },
                dataType: "json",
                cache: false,
                timeout: 600000,
                url: "getRichiesteCodPrel",
                success: function(result) {
                    LoadControlloRichiestaAnaGen(result);
                }
            });

}

function LoadControlloRichiestaAnaGen(nrRich){
   console.log("n rich ana gen trovate:", nrRich);
    if(nrRich!=null && parseInt(nrRich)>0){
    	if(tipoRichAna=='I')
            chiudiFinestraModale("openRipetizione");
    	apriFinestraModale("controlloRichiesteAnaGen");
    	console.log("esistono altre richieste ana");
    }
    else{
        console.log("non esistono altre richieste ana, invio ");
        okInviaRichiesta();
    }

}

function okInviaRichiesta(){

    switch(tipoRichAna){

        case 'A':
            inviaRichiestaAna('A', 1);
            break;

        case 'MP':
            inviaRichiestaAna('MP', 2);
            break;

        case 'E':
            inviaRichiestaAna('E', 3);
            break;

        case 'I':
            chiudiFinestraModale("openRipetizione");
            inviaRichiestaAna('I',4);
            break;

        case 'J':
            inviaRichiestaAna('J',5);
            break;
    }


}

function apriFinestraModale(idFinestraModale) {
	var finestra = document.getElementById(idFinestraModale);
	if (finestra != null) {
		finestra.style.display = "block";
		enableModalWindow();
	}
}

function ripetizioneClose() {
	//	document.forms[1].MotivoRipetizionePrelievo.value="";
	document.forms[1].CodUfficioAG.value = "";
	document.forms[1].searchTerm.value = "";
	document.forms[1].numeroProvvedimento.value = "";
	document.forms[1].dataProvvedimento.value = "";
	chiudiFinestraModale("openRipetizione");
}





function setReloadModelloMotivoRipetizionePrelievo() {
	/*dwr.engine.setActiveReverseAjax(true);
	DwrAjaxServiceImplDescrizioneModelloRipetizioniPrelievo.getDescrizioneModelloRipetizioniPrelievo(dwr.util.getValue("MotivoRipetizionePrelievo"), {
		callback: LoadDescrizioneRipetizione
	});
	ID_MOTIVO_RIPETIZIONE = dwr.util.getValue("MotivoRipetizionePrelievo");*/
    //TODO capire il funzionamento di dwr.util.getValue
    ID_MOTIVO_RIPETIZIONE = document.getElementById("MotivoRipetizionePrelievo").value;
    $.ajax({
            type: "GET",
            contentType: "application/json; charset=utf-8",
            data: {
                "ID_MODELLO": ID_MOTIVO_RIPETIZIONE
            },
            dataType: "json",
            cache: false,
            timeout: 600000,
            url: "getDescrizioneModelloRipetizioniPrelievo",
            success: function(result) {
                LoadDescrizioneRipetizione(result);
            }
        });
    ID_MOTIVO_RIPETIZIONE = document.getElementById("MotivoRipetizionePrelievo").value;
}

function LoadDescrizioneRipetizione(descrizione) {
	var text_area = document.getElementById("MotivoRipetizionePrelievo");
	text_area.value = descrizione;
}

$(function() {
	$('.autocomplete').autocomplete(
		{
			cache: false,
			minLength: 5,
			source: function(request, response) {

                $.ajax({
                    type: "GET",
                    contentType: "application/json; charset=utf-8",
                    data: {
                        term: request.term
                    },
                    dataType: "json",
                    cache: false,
                    timeout: 600000,
                    url: "getListaModelloDescrizioniUfficiAG",
                    success: function(result) {
                        response(result.slice(0, 500));
                    }
                });


				/*var input = request.term;
				DwrAjaxServiceImplListaDescrizioniUfficiAG
					.get_ListaModelloDescrizioni(
						input, function(list) {
							response(list.slice(0, 500));
						});*/
			},
			select: function(event, ui) {
				$('#CodUfficioAG').val(ui.item.idValue);
			}

		});
});



function reloadMainPage(){
	document.location.href = "/";
}


