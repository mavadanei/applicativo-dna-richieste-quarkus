/*nuovalistarichieste.js FILE DI SCRIPTING RELATIVO ALLA SOLA PAGINA NUOVA LISTA RICHIESTE*/
var idx;
var idxx;
/* OF aggiunta di una variabile idxx per debugging */
var idxSel; /* Usata da SelRich   */
var idRichSel;
var idxStatoCard;
var idxStatoPrec;
var idxTipoRich;
var utente;
var amministratore;
var nomeUfficioCompleto;
var idUfficio;
var utentenorisp;
var richCancellazione = "richCancellazione";
var ULTIMA_RICHIESTA_SELEZIONATA;
var entrato=0;
var SIZE_COD_PRELIEVO = 12;
var valoriTdModificati = false;
var ID_MOTIVO_CANCELLAZIONE; //VARIABILE USATA PER INCAPSULARE IL VOLORE DELL'ID SELEZIONATO DALLA MASCHERA CANCELLAZIONE PRELIEVO
//Stefano Paganini 17/08/2021 - INIZIO MODIFICA
var ID_MOTIVO_RIPETIZIONE;
//Stefano Paganini 17/08/2021 - FINE MODIFICA
var ID_MOTIVO_ANNULLAMENTO;
var modelloAnn = null;
var motivoAnn = null
var modelloCanc = null;
var motivoCanc = null;
var ufficioSelected = null;

var numRecord4Page;


var messaggio = ''
/* da msda */
	
var	richAttesaQuadratura="<i class='fa fa-hourglass fa-lg giallo' aria-hidden='true' title='Stato Richiesta: Attesa Quadratura automatica'></i>";
var	richInoltrata="<i class='fa fa-envelope fa-lg giallo' aria-hidden='true' title='Stato Richiesta: Inoltrata'></i>";
var	richEvasa="<i class='fa fa-envelope-open fa-lg verde' aria-hidden='true' title='Stato Richiesta: Evasa'></i>";
var	richNonEvasa="<i class='fa fa-envelope fa-lg rosso' title='Stato Richiesta: Rifiutata' aria-hidden='true'></i>";
var	richBloccata="<i class='fa fa-ban fa-lg rosso' title='Stato Richiesta: Bloccata' aria-hidden='true'></i>";

var	cartAttesaQuadratura="<i class='fa fa-hourglass fa-lg giallo' aria-hidden='true' title='Stato Richiesta: Attesa Quadratura automatica'></i>";
var	cartInoltrata="<i class='fa fa-address-card-o fa-lg giallo' aria-hidden='true' title='Richiesta dati Cartellino: Inoltrata'></i>";
var	cartEvasa="<i class='fa fa-address-card fa-lg verde' aria-hidden='true' title='Richiesta dati Cartellino: Evasa'></i>";
var	cartNonEvasa="<i class='fa fa-address-card fa-lg rosso' title='Richiesta dati Cartellino: Rifiutata' aria-hidden='true'></i>";
var	cartBloccata="<i class='fa fa-ban fa-lg rosso' title='Richiesta dati Cartellino: Bloccata' aria-hidden='true'></i>";

var	precAttesaQuadratura="<i class='fa fa-hourglass fa-lg giallo' aria-hidden='true' title='Stato Richiesta: Attesa Quadratura automatica'></i>";
var	precInoltrata="<i class='fa fa-address-book-o fa-lg giallo' aria-hidden='true' title='Richiesta dati Precedenti: Inoltrata'></i>";
var	precEvasa="<i class='fa fa-address-book fa-lg verde' aria-hidden='true' title='Richiesta dati Precedenti: Disponibili'></i>";
var	precNonEvasa="<i class='fa fa-address-book fa-lg rosso' title='Richiesta dati Precedenti: non Disponibili' aria-hidden='true'></i>";
var	precBloccata="<i class='fa fa-ban fa-lg rosso' title='Richiesta dati Precedenti: Bloccata' aria-hidden='true'></i>";

var	datoAssente="<i class='fa fa-question fa-lg rosso' title='Dato: Non presente' aria-hidden='true'></i>";

var	pdfLettere="<i class='fa fa-download fa-lg verde' aria-hidden='true' title='consulta lettera'></i>";
var pdfDati="<i class='fa fa-download fa-lg blu' aria-hidden='true' title='consulta documenti cartellino / precedenti'></i>";
	
function setReloadingNuovaListaRichieste(user,admin,idufficio,norisp, numrecord) {
	utente = user;
	utentenorisp = norisp;
	amministratore = admin;
	idUfficio = idufficio;
	numRecord4Page = numrecord;

	reloadNuovaListaRichieste();

	setReloadLoadListaDescrizioniUffici(idUfficio);
	setReloadLoadListaDescrizioniMotivoCancellazione();
	setReloadLoadListaDescrizioniMotivoAnnullamento();
	
}

function setReloadLoadListaDescrizioniUffici(idUfficio) 
{	
	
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
            LoadListaUfficiRich(result);
        }
    });
}

function LoadListaUfficiRich(listaDescrizioniUfficiRich)
{
	   
	    var comboBox = document.getElementById("idSelectUfficioCancellazione");
	    var comboBox2 = document.getElementById("idSelectUfficioConsultazione");
	    var comboBox3 = document.getElementById("idSelectUfficioAnnullamento");
	    // Default Option Selected
	    var primoElementoLista=listaDescrizioniUfficiRich[0];
	    
	    var oOptionIndex = document.createElement("OPTION");
	    var oOptionIndex2 = document.createElement("OPTION");
	    var oOptionIndex3 = document.createElement("OPTION");
	    
	    oOptionIndex.value = primoElementoLista.idValue;
	    oOptionIndex.text = primoElementoLista.value;

	    oOptionIndex2.value = primoElementoLista.idValue;
	    oOptionIndex2.text = primoElementoLista.value;

	    oOptionIndex3.value = primoElementoLista.idValue;
        oOptionIndex3.text = primoElementoLista.value;

	    comboBox.add(oOptionIndex);
	    comboBox2.add(oOptionIndex2);
	    comboBox3.add(oOptionIndex3);
	    for (var i = 1; i < listaDescrizioniUfficiRich.length; i++)
	    {   
	        var ufficio=listaDescrizioniUfficiRich[i];
	        var oOption = document.createElement("OPTION");
	        var oOption2 = document.createElement("OPTION");
	        var oOption3 = document.createElement("OPTION");
	        oOption.value =ufficio.idValue;
	        oOption.text = ufficio.value;
	        oOption2.value =ufficio.idValue;
	        oOption2.text = ufficio.value;
	        oOption3.value =ufficio.idValue;
            oOption3.text = ufficio.value;
	        comboBox.add(oOption);
	        comboBox2.add(oOption2);
	        comboBox3.add(oOption3);
	    }
	    
}




function setReloadLoadListaDescrizioniMotivoCancellazione() 
{
	
    $.ajax({
               type: "GET",
               contentType: "application/json; charset=utf-8",
               data: {
               },
               dataType: "json",
               cache: false,
               timeout: 600000,
               url: "getListaModelloDescrizioniCancellazione",
               success: function(result) {
                   LoadListaDescrizioniMotivoCancellazione(result);
               }
           });
	
}

function LoadListaDescrizioniMotivoCancellazione(listaDescrizioniMotivoCancellazione){
	   //alert("LoadListaDescrizioniMotivoCancellazione RICHIESTE ");
	    var comboBox = document.getElementById("idModelloMotivoCancellazione");
	    
	    // Default Option Selected
	    var primoElementoLista=listaDescrizioniMotivoCancellazione[0];
	    //alert(primoElementoLista);
	    var oOptionIndex = document.createElement("OPTION"); 
	    oOptionIndex.value = primoElementoLista.idValue;
	    oOptionIndex.text = primoElementoLista.value;
	    //popoliamo la textarea
	    var text_area = document.getElementById("idMotivoDiCancellazione");
	    text_area.rows = "1";
	    text_area.cols = "30";
	    text_area.value=primoElementoLista.descrizione;
	    comboBox.add(oOptionIndex);
	    
	    for (var i = 1; i < listaDescrizioniMotivoCancellazione.length; i++)
	    {   
	        motivoCanc=listaDescrizioniMotivoCancellazione[i];
	        var oOption = document.createElement("OPTION");
	        oOption.value =motivoCanc.idValue;
	        oOption.text = motivoCanc.value;
	        comboBox.add(oOption);
	    }
	    //ID_MOTIVO_CANCELLAZIONE=dwr.util.getValue("idModelloMotivoCancellazione");
}

function setReloadModelloMotivoCancellazione(){

    ID_MOTIVO_CANCELLAZIONE = document.getElementById("idModelloMotivoCancellazione").value;

    $.ajax({
        type: "GET",
        contentType: "application/json; charset=utf-8",
        data: {
            "ID_MODELLO": ID_MOTIVO_CANCELLAZIONE
        },
        dataType: "text",
        cache: false,
        timeout: 600000,
        url: "getDescrizioneModelloCancellazioni",
        success: function(result) {
            LoadDescrizioneMotivoCancellazione(result);
        }
    });
    
}

function LoadDescrizioneMotivoCancellazione(descrizione){
    var text_area = document.getElementById("idMotivoDiCancellazione");
    text_area.value=descrizione;
}



function setReloadLoadListaDescrizioniMotivoAnnullamento()
{

    $.ajax({
               type: "GET",
               contentType: "application/json; charset=utf-8",
               data: {
               },
               dataType: "json",
               cache: false,
               timeout: 600000,
               url: "getListaModelloDescrizioniAnnullamento",
               success: function(result) {
                   LoadListaDescrizioniMotivoAnnullamento(result);
               }
           });

}

function LoadListaDescrizioniMotivoAnnullamento(listaDescrizioniMotivoAnnullamento){

	    var comboBox = document.getElementById("idModelloMotivoAnnullamento");
	    var comboBox2 = document.getElementById("idModelloMotivoAnnullamentoAna");

	    // Default Option Selected
	    var primoElementoLista=listaDescrizioniMotivoAnnullamento[0];
	    //alert(primoElementoLista);
	    var oOptionIndex = document.createElement("OPTION");
	    var oOptionIndex2 = document.createElement("OPTION");
	    oOptionIndex.value = primoElementoLista.idValue;
	    oOptionIndex.text = primoElementoLista.value;
	    oOptionIndex2.value = primoElementoLista.idValue;
        oOptionIndex2.text = primoElementoLista.value;
	    //popoliamo la textarea
	    var text_area = document.getElementById("idMotivoDiAnnullamento");
	    var text_area2 = document.getElementById("idMotivoDiAnnullamentoAna");
	    text_area.rows = "1";
	    text_area.cols = "30";
	    text_area2.rows = "1";
        text_area2.cols = "30";
	    text_area.value=primoElementoLista.descrizione;
	    text_area2.value=primoElementoLista.descrizione;
        comboBox.add(oOptionIndex);
	    comboBox2.add(oOptionIndex2);

	    for (var i = 1; i < listaDescrizioniMotivoAnnullamento.length; i++)
	    {
	        motivoAnn=listaDescrizioniMotivoAnnullamento[i];
	        var oOption = document.createElement("OPTION");
	        oOption.value =motivoAnn.idValue;
	        oOption.text = motivoAnn.value;
	        comboBox.add(oOption);
	        var oOption2 = document.createElement("OPTION");
            oOption2.value =motivoAnn.idValue;
            oOption2.text = motivoAnn.value;
            comboBox2.add(oOption2);
	    }
	    //ID_MOTIVO_CANCELLAZIONE=dwr.util.getValue("idModelloMotivoCancellazione");
}

function setReloadModelloMotivoAnnullamento(){

    ID_MOTIVO_ANNULLAMENTO = document.getElementById("idModelloMotivoAnnullamento").value;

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
            LoadDescrizioneMotivoAnnullamento(result);
        }
    });

}

function LoadDescrizioneMotivoAnnullamento(descrizione){
    var text_area = document.getElementById("idMotivoDiAnnullamento");
    text_area.value=descrizione;
}



function reloadNuovaListaRichieste()
{  


    $.ajax({
            type: "GET",
            contentType: "application/json; charset=utf-8",
            data: {
                "user": utente,
                "amministratore": amministratore,
                "ufficio": idUfficio,
                "offset":offset,
                "rowCount":numRecord4Page
            },
            dataType: "json",
            cache: false,
            timeout: 600000,
            url: "getListaRichieste",
            success: function(result) {
                aggiornaListaRichieste(result);
            }
        });
}

/*dg: funzione per il reloading delle liste richieste per codice prelievo*/
function aggiornaListaRichieste(result) {
	var prec = document.getElementById("prec");
	var succ = document.getElementById("succ");
	var tabellaRichieste = document.getElementById("tab");
	var tabellaRichiesteINT = document.getElementById("idTabellaIntestazione");
	var listaRichieste = result.listaRichieste;
	
	totaleRichieste = result.numRichiesteTotaliDaVisualizzare;
	document.getElementById("idTotaleRecord").innerText= totaleRichieste;
	
if (tabellaRichieste != null && tabellaRichiesteINT != null) {
		var numeroRichieste;
		if (listaRichieste != null) {
			numeroRichieste = listaRichieste.length;
					
			if(numeroRichieste==0){
				if(numPagina != 1){
					giraPagina(-1);
					return;
				}
			}
			
	        if(numPagina == 1){
				prec.disabled = true;		
			}else {
				prec.disabled = false;
			}
			
			if((numPagina*numRecord4Page) >= totaleRichieste){
				succ.disabled = true;	
			}else{
				succ.disabled = false;
			}
		
			richiestaIniziale = offset+1;			
	        richiestaFinale = offset + numeroRichieste;
	        
			document.getElementById("richiestaIniziale").innerText= richiestaIniziale;
			document.getElementById("richiestaFinale").innerText= richiestaFinale;
			document.getElementById("idCurrPage").innerHTML = numPagina;
			
		} else  {
			numeroRichieste = 0;
		}
		var vecchiaLunghezza = tabellaRichieste.rows.length;
		var diffLength = numeroRichieste - vecchiaLunghezza;
		if( diffLength < 0) {
			for(var i = tabellaRichieste.rows.length; i > numeroRichieste ; i--) {
				tabellaRichieste.deleteRow(i-1);
			}
		} else {
			for(var i = tabellaRichieste.rows.length; i < numeroRichieste ; i++) {
				var row = tabellaRichieste.insertRow(i);
				var intestazioni = tabellaRichiesteINT.rows[1].cells;
				for(var k = 0; k < intestazioni.length ; k++) {
					row.insertCell(k);
				}
			}
		}
		
		/*INSERITE LE NUOVE O ELIMINATE LE VECCHIE RIGHE, POSSIAMO PARTIRE CON IL POPOLARE
		 * LA TABELLA*/
		for(var i = 0 ; i < numeroRichieste ; i++) {
			var richiesta = listaRichieste[i];
			var row = tabellaRichieste.rows[i];
			/*CREIAMO IL RADIO BUTTON*/
			var radioButt = document.createElement("input");
			radioButt.className = "lista";
			radioButt.type = "radio";
			radioButt.name = "lista";
			radioButt.title = "lista";
			radioButt.onclick = (function (indiceRichiesta,codiceRich){return function(){selRich(indiceRichiesta,codiceRich);};})(i,richiesta.codRich);
			var radioSelected = getRadioChecked(richiesta.codRich);
			radioButt.checked = radioSelected;
			/*CREIAMO I CAMPI NASCOSTI NEL RADIO BUTTON*/
			var inputCodRich = document.createElement("input");
			inputCodRich.type = "hidden";
			inputCodRich.id = "id_" + i;
			inputCodRich.name = "idRich";
			inputCodRich.value = richiesta.codRich;
			var inputStatoCard = document.createElement("input");
			inputStatoCard.type = "hidden";
			inputStatoCard.id = "id_statoCard_" + i;
			inputStatoCard.name = "statoCard";
			inputStatoCard.value = richiesta.statoCard;
			var inputStatoPrec = document.createElement("input");
			inputStatoPrec.type = "hidden";
			inputStatoPrec.id = "id_statoPrec_" + i;
			inputStatoPrec.name = "statoPrec";
			inputStatoPrec.value = richiesta.statoPrec;
			var inputCodTipo = document.createElement("input");
			inputCodTipo.type = "hidden";
			inputCodTipo.id = "id_tipoRich_" + i;
			inputCodTipo.name = "tipoRich";
			inputCodTipo.value = richiesta.codTipo;
			pulisciFigliElemento(row.cells[0]);
			/*INSERIAMO I FIGLI NELLA PRIMA CELLA DELLA RIGA*/
			row.cells[0].id = "td1_"+i;
			row.cells[0].appendChild(radioButt);
			row.cells[0].appendChild(inputCodRich);
			row.cells[0].appendChild(inputStatoCard);
			row.cells[0].appendChild(inputStatoPrec);
			row.cells[0].appendChild(inputCodTipo);			
			//row.cells[0].id = "td1";
						
			/* <!-- td2 Operatore -> */			
			row.cells[1].id = "td2_"+i;
			row.cells[1].innerHTML = richiesta.codRich;
			
			// td3 codice prelievo 
			row.cells[2].id = "td3_"+i;			
			row.cells[2].innerHTML = richiesta.operatore;
			
			// td5 data richiesta			
			row.cells[3].id = "td4_"+i;			
			pulisciFigliElemento(row.cells[3]);
			row.cells[3].innerHTML = richiesta.dataRich.substring(0,10);			
			
			// td4 tipo			
			row.cells[4].id = "td5_"+i;
			pulisciFigliElemento(row.cells[4]);
			row.cells[4].innerHTML = richiesta.tipo;			
// td 6stato 
			pulisciFigliElemento(row.cells[5]);
			row.cells[5].id = "td6_"+i;		
			switch (richiesta.statoCard) {
		    
			case '0': 
			row.cells[5].innerHTML = richAttesaQuadratura;
		    break;
		    
			case '1': 
			row.cells[5].innerHTML = richInoltrata;
			break;
						
			case '2': 
	    	row.cells[5].innerHTML = richEvasa;
		    break;		
			
		    case '3': 
	    	row.cells[5].innerHTML = richNonEvasa;    
		    break;		
			    
		    case '4': 
	    	row.cells[5].innerHTML = richBloccata;    
		    break;		
		    
		    default:
		    row.cells[5].innerHTML = richBloccata;  
			}
/* fine stato */			
			/* <!-- 3 COLONNA td4 16% --> */	
			pulisciFigliElemento(row.cells[6]);
			row.cells[6].id = "td7_"+i;					
			if (richiesta.codTipo.toUpperCase() != "D") {		
				if(utentenorisp==0)
				{
					//row.cells[3].style.cursor = "pointer";
					row.cells[6].innerHTML = richiesta.codPrel;
					//row.cells[3].onclick = (function (codiceRichiesta,statoCartellino,statoPrecedenti){return function(){viewPDF(codiceRichiesta,statoCartellino,statoPrecedenti);};})(richiesta.codRich,richiesta.statoCard,richiesta.statoPrec);
				}	
			}
			else {
			row.cells[6].innerHTML = richiesta.codPrel;
			row.cells[6].className = richCancellazione;
			}						

/* <!-- 9 COLONNA td9 10% --> */	
			row.cells[7].id = "td8_"+i;
			pulisciFigliElemento(row.cells[9]);			
			var inputPdfRich = document.createElement("input");
			inputPdfRich.type = "hidden";
			inputPdfRich.id = "idPdfRich_" + i;
			inputPdfRich.name = "idPdfRich";
			pulisciFigliElemento(row.cells[7]);
			if (richiesta.pdfRich == "1") {		
				row.cells[7].onclick = (function (codiceRichiesta){return function(){viewLettera(false, 'rich',codiceRichiesta);};})(richiesta.codRich);
				row.cells[7].innerHTML = pdfLettere;
			} else  {
				row.cells[7].innerHTML ='';
				inputPdfRich.value = "0";
				row.cells[7].appendChild(inputPdfRich);
			}
/* <!-- 10 COLONNA td10 10% --> */
			row.cells[8].id = "td9_"+i;
			pulisciFigliElemento(row.cells[8]);			
			var inputPdfRisp = document.createElement("input");
			inputPdfRisp.type = "hidden";
			inputPdfRisp.id = "idPdfRisp_" + i;
			inputPdfRisp.name = "idPdfRisp";
			if (richiesta.pdfResp == "1") {
				inputPdfRisp.value = "1";				
				row.cells[8].onclick = (function (codiceRichiesta){return function(){viewLettera(false, 'risp',codiceRichiesta);};})(richiesta.codRich);
				row.cells[8].innerHTML = pdfLettere;
			} else  {
				row.cells[8].innerHTML ='';
				inputPdfRisp.value = "0";
				row.cells[8].appendChild(inputPdfRisp);
			}
												
			/* download cartellino / precedenti */			
			row.cells[9].id = "td10_"+i;
			pulisciFigliElemento(row.cells[9]);			
			if ( (richiesta.codTipo.toUpperCase() != "R" || richiesta.statoCard != "2") || (utentenorisp==1)) 
					{										
					row.cells[9].style.cursor = "not-allowed";
					}
			else {	
				row.cells[9].style.cursor = "pointer";
				row.cells[9].innerHTML = pdfDati;
				row.cells[9].onclick = (function (codiceRichiesta,statoCartellino,statoPrecedenti,codicePrelievo){return function(){viewPDF(codiceRichiesta,statoCartellino,statoPrecedenti,codicePrelievo);};})(richiesta.codRich,richiesta.statoCard,richiesta.statoPrec,richiesta.codPrel);					
				
				}
								
			/*SE ABBIAMO UN RADIO BUTTON SELEZIONATO, RICHIAMIAMO LA FUNZIONE CHE ABILITA
			 * DISABILITA I PULSANTI*/
			if (radioSelected) {
				selRich(i,richiesta.codRich);
			}
		}
	}	
	
}

function viewLettera(flagAnn, tipo, idR) {
	document.forms[2].flagAnn.value = flagAnn;
	document.forms[2].tipo.value = tipo;
	document.forms[2].idR.value = idR;
	document.forms[2].target = "_blank";
	document.forms[2].submit();
}

function getRadioChecked(codiceRichiesta) {
	return (codiceRichiesta == ULTIMA_RICHIESTA_SELEZIONATA);
}

function pulisciFigliElemento(elemento) {
	if (elemento != null) {
		while(elemento.firstChild != null) {
			elemento.removeChild(elemento.firstChild);
		}
	}
}

function selezionaRichiestaNuovaLista(indice)
{
	idxSel = indice;
	idRichSel = document.getElementById("id_" + indice ).value;
	idxStatoCard = document.getElementById("id_statoCard_" + indice ).value;
	idxStatoPrec = document.getElementById("id_statoPrec_" + indice ).value;
	idxTipoRich = document.getElementById("id_tipoRich_" + indice ).value;
}



/* divs per decodifica e cancellazione */
function validazionePrelievo(act)
{ 		
	/* reset pagina */
	/*$('#ricerca').show('fade', 100);		
	$('#scrollBody').show('fade', 200);		
	$('#idTabellaIntestazione').show('fade', 300);
	$('#tab').show('fade', 400);		
	$('#divFooter').show('fade', 500);
	$('#Legenda').show('fade', 600);
	$('#idMascheraCancellazione').hide();	
	$('#riepilogoDatiDecod').hide('fade', 100);
	$('#riepilogoDatiCanc').hide('fade', 100);
	$('#riepilogoDatiCanc2').hide('fade', 100);*/
	clearRiepilogo();
	$('.CodiceInserito').text('');
	//$('.show_selected').text('');	
	var codicePrelievo = "";
	var ufficioSelezionato = "";
	
	switch(act) {
	  	case 'decodifica':
  		    startHelp();
		    ApriGuidaCorrente('D', 1);
	        break;

	    case 'cancellazione':
		    startHelp();
		    ApriGuidaCorrente('CA', 1);
		    break;

		case 'annullamento':
            startHelp();
        	ApriGuidaCorrente('AN', 1);
            break;

	  default:
	}
		
	if (act == 'decodifica' || act == 'cancellazione' || act=='annullamento')
	{
	   if(document.forms[0].codPrel.value.length==0) 
       {		  
    	   errorBar(valorizzaErrore('1'), delay);    	    	  
    	   document.forms[0].codPrel.value.trim();
    	   document.forms[0].codPrel.focus();    	  
           return;
       }  
       else if(document.forms[0].codPrel.value.length < SIZE_COD_PRELIEVO) 
       {   	   
    	   errorBar(valorizzaErrore('2'), delay);    	   
    	   document.forms[0].codPrel.value.trim();
    	   document.forms[0].codPrel.focus();
           return;
       }        
       else
       {
    	   document.forms[0].codPrel.value.trim();
    	   document.forms[0].codPrel.value=document.forms[0].codPrel.value.toUpperCase();
      	   document.forms[0].action= "/newRich";
      	       	   
      	 if(act == 'decodifica')
         {
      		 /* prendiamoci il valore del field */      		
  		 var codicePrelievo = document.forms[0].codPrel.value;		
  		 var defaultOption = $( "#idSelectUfficioConsultazione option:selected" ).text();	
  		 $( ".show_selected" ).text(defaultOption);		 			     		
  		 $('.CodiceInserito').text(codicePrelievo);
  		 $('#riepilogoDatiDecod').show('fade', 100);
  		 document.forms[0].tipo.value="R";
  		//var ufficio_consultazione = document.getElementById('richiestaDecodifica');	  	      		    
	    //if (ufficio_consultazione != null) {					      				      			
	     NascondiListaRichieste(1,'richiestaDecodifica');	      			      				      						     				      			
	      	//}      			     
         }
      	 else if (act == 'cancellazione')
         {
      		var codicePrelievo = document.forms[0].codPrel.value;		
      		var defaultOption = $( "#idSelectUfficioCancellazione option:selected" ).text();
      		//var modelloCanc = $( "#idModelloMotivoCancellazione option:selected" ).text();	
      		//var motivoCanc = $( "#idMotivoDiCancellazione").text();	     			
      		$('#riepilogoDatiCanc').show('fade', 100);
      		$( ".show_selected" ).text(defaultOption);		
      		//$( ".modelloCance" ).text(modelloCanc);
      		//$( ".motivoCance" ).text(motivoCanc);		 
      		$('.CodiceInserito').text(codicePrelievo);    		 
      		 /*MOSTRIAMO LA MASCHERA PER L'INSERIMENTO DELLE NOTE DI CANCELLAZIONE*/
      		 /* blocco inutile (???)
      		 var inputCodPrelievo = document.getElementById("idCodPrelievoCancellazione");
      		 if (inputCodPrelievo != null) {
      			 inputCodPrelievo.value=document.forms[0].codPrel.value;
      		 }
      		 */
      		 document.forms[0].tipo.value="D";
      		 NascondiListaRichieste(1,'idMascheraCancellazione');      		 
      		 /*apriFinestraModale("idMascheraCancellazione");*/
	     }
	     else if (act == 'annullamento')
	     {
	        var codicePrelievo = document.forms[0].codPrel.value;
	        var defaultOption = $( "#idSelectUfficioAnnullamento option:selected" ).text();
	        $('#riepilogoDatiAnn').show('fade', 100);
	        $( ".show_selected" ).text(defaultOption);
	        $('.CodiceInserito').text(codicePrelievo);
	        document.forms[0].tipo.value="J";
	        NascondiListaRichieste(1,'idMascheraAnnullamento');
	     }
       }
   } else {
	   	    document.forms[0].action="/";
	   	    //FRA codPrel NON ESISTE!!!!
		    //document.forms[0].codPrel.value="";
	   	    NascondiListaRichieste(2);
		    document.forms[0].submit();
          }   
}

/* OF trim dei valori */
function pulisci(valore) {
valore.trim();	
return valore;
}


function preEliminaRichiestaDeco(ops) 
{	
	if (idRichSel != null && idRichSel != "")	
	{	
		if (ops == 1)
		{
		//$('#Menu').hide();
		$('#ricerca').hide();
		$('#confermaEliminazioneDeco').show();
		$('#numero').text(idRichSel);
		}
		else if (ops == 2){
			//$('#Menu').show();
			$('#ricerca').show();
			$('#confermaEliminazioneDeco').hide();
			$('#numero').text(idRichSel);
		}	
	}
	else {
		errorBar(valorizzaErrore('26'), delay);
	}

};


function eliminaClick()
{ 
	if(idRichSel != null && idRichSel != "")
	{
		document.forms[0].action="/?elimina=1&rich="+idRichSel+"&codPrelEl="+"&daRich="+"&aRich="+"&daData="+"&aData=";
        document.forms[0].submit();
	}
	else
	{
	    document.forms[0].codPrelEl.focus();
	}
}

function selRich(idx,codiceRichiesta)
{
	idxSel = idx;
	ULTIMA_RICHIESTA_SELEZIONATA = codiceRichiesta;
	idRichSel = document.getElementById("id_" + idx ).value;
	idxStatoCard = document.getElementById("id_statoCard_" + idx ).value;
	idxStatoPrec = document.getElementById("id_statoPrec_" + idx ).value;
	idxTipoRich = document.getElementById("id_tipoRich_" + idx ).value;
	var pulsanteElimina = document.getElementById("b2");
	if (pulsanteElimina != null) {
		if (idxTipoRich == "C") {
			if (idxStatoCard != 2 && idxStatoCard != 3 && idxStatoPrec != 2 && idxStatoPrec != 3) {
				/*DISABILITIAMO IL PULSANTE*/
				pulsanteElimina.disabled = true;
			} else {
				/*ABILITIAMO IL PULSANTE*/
				pulsanteElimina.disabled = false;
			}
		} else {
			if (idxStatoCard != 2 && idxStatoCard != 3) {
				/*DISABILITIAMO IL PULSANTE*/
				pulsanteElimina.disabled = true;
			} else {
				/*ABILITIAMO IL PULSANTE*/
				pulsanteElimina.disabled = false;
			}		
		}		
	}
}

function confermaInvioUfficio() {	
	var tagSelect = document.getElementById("idSelectUfficioConsultazione");
	//alert (tagSelect.value);
	if ((tagSelect.value == null) || (tagSelect.value == ""))
	{
		errorBar(valorizzaErrore('28'), delay);
		document.forms[0].idSelectUfficioConsultazione.focus();
		return false;
	}
	else if (tagSelect.value != null) {

		var childElem;
		for (var i=0; (i<tagSelect.options.length && ufficioSelected==null); i++) {
			childElem = tagSelect.options[i];
			if (childElem.selected) {
				ufficioSelected = childElem.value;
			}
		}
		/*QUI ABBIAMO L'UFFICIO SELEZIONATO*/

		checkExistRichDuplicati();

	}
}

function seiSicuroCanc(flag){
	
	var ufficioCanc = $( "#idSelectUfficioCancellazione option:selected" ).text();
	modelloCanc = $( "#idModelloMotivoCancellazione option:selected" ).text();

	//var motivoCanc = $( "#idMotivoDiCancellazione").text();
	motivoCanc = document.getElementById("idMotivoDiCancellazione").value;
	
	//alert (ufficioCanc + modelloCanc);
	
	if ( (ufficioCanc == "") && (modelloCanc == "") )
	{
	errorBar(valorizzaErrore('31'), delay);
	document.forms[0].idSelectUfficioCancellazione.focus();
	return false;
	}		
	if ((ufficioCanc == ""))
	{
	errorBar(valorizzaErrore('29'), delay);
	document.forms[0].idSelectUfficioCancellazione.focus();
	return false;
	}		
	if ((modelloCanc == ""))
	{
	errorBar(valorizzaErrore('30'), delay);
	document.forms[0].idModelloMotivoCancellazione.focus();
	return false;
	}		
	if (flag == "si")
	{	
	
		$('#riepilogoDatiCanc2').show('fade', 100);
		$( ".modelloCance" ).text(modelloCanc);
		$( ".motivoCance" ).text(motivoCanc);		
		$('#scatolaCancellazione').hide('fade', 500);	
		$('#mostrameloCanc').hide('fade', 500);
		$('#confermaCancellazione').show('fade', 500);	
	return false;
	}
	else if (flag == "no")
		{
		//clearRiepilogo();
		//ghostRiepilogo();
		$('#riepilogoDatiCanc2').hide('fade', 500);
		$('#riepilogoDatiCanc').show('fade', 500);
		$('#scatolaCancellazione').show('fade', 500);	
		$('#mostrameloCanc').show('fade', 500);
		$('#confermaCancellazione').hide('fade', 500);		
		return false;
		}
}

function confermaCancellazione(r) {
	var textArea = document.getElementById("idMotivoDiCancellazione");
	var valore = textArea.value;
	if (valore.length == 0) {
		alert("Specificare il motivo della cancellazione");
		textArea.focus();
		return false;
	}
	seiSicuroCanc("si");
	var r = true;	
	if (r==true) {
		 var tagSelect = document.getElementById("idSelectUfficioCancellazione");
		 if (tagSelect != null) {
			var childElem;
			for (var i=0; (i<tagSelect.options.length && ufficioSelected==null); i++) {
				childElem = tagSelect.options[i];
				if (childElem.selected) {
					ufficioSelected = childElem.value;
				}
			}
			
			/*QUI ABBIAMO L'UFFICIO SELEZIONATO*/
			document.forms[0].ufficioLavorazione.value = ufficioSelected;
	     	document.forms[0].noteCancellazione.value=valore;

			/*PATCH problema ID_MOTIVO_CANCELLAZIONE è undefined*/
			 if(ID_MOTIVO_CANCELLAZIONE===undefined) {
				 ID_MOTIVO_CANCELLAZIONE = document.getElementById("idModelloMotivoCancellazione").value;
			 }

			document.forms[0].id_motivo_cancellazione.value=ID_MOTIVO_CANCELLAZIONE;
	    	document.forms[0].submit();
			document.forms[0].codPrel.value="";
			document.forms[0].ufficioLavorazione.value="";
	     	document.forms[0].noteCancellazione.value="";
	     	document.forms[0].id_motivo_cancellazione.value="";
	     	//ID_MOTIVO_CANCELLAZIONE="";
		 }
	 }
	 else {
 	   return;
	}
}

function seiSicuroAnn(flag){

    var ufficioAnn = $( "#idSelectUfficioAnnullamento option:selected" ).text();
    modelloAnn = $( "#idModelloMotivoAnnullamento option:selected" ).text();

    motivoAnn = document.getElementById("idMotivoDiAnnullamento").value;

    if ( (ufficioAnn == "") && (modelloAnn == "") )
    {
    	errorBar(valorizzaErrore('38'), delay);
    	document.forms[0].idSelectUfficioAnnullamento.focus();
    	return false;
    }
    if ((ufficioAnn == ""))
    {
    	errorBar(valorizzaErrore('36'), delay);
    	document.forms[0].idSelectUfficioAnnullamento.focus();
    	return false;
    }
    if ((modelloAnn == ""))
    {
    	errorBar(valorizzaErrore('37'), delay);
    	document.forms[0].idSelectUfficioAnnullamento.focus();
    	return false;
    }

	if (flag == "si")
	{

		$('#riepilogoDatiAnn2').show('fade', 100);
		$( ".motivoAnn" ).text(motivoAnn);
		$('#scatolaAnnullamento').hide('fade', 500);
		$('#mostrameloAnn').hide('fade', 500);
		$('#confermaAnnullamento').show('fade', 500);
	return false;
	}
	else if (flag == "no")
	{
		//clearRiepilogo();
		//ghostRiepilogo();
		$('#riepilogoDatiAnn2').hide('fade', 500);
		$('#riepilogoDatiAnn').show('fade', 500);
		$('#scatolaAnnullamento').show('fade', 500);
		$('#mostrameloAnn').show('fade', 500);
		$('#confermaAnnullamento').hide('fade', 500);
		return false;
	}
}

function confermaAnnullamento(r) {
	var textArea = document.getElementById("idMotivoDiAnnullamento");
	var valore = textArea.value;
	if (valore.length == 0) {
		alert("Specificare il motivo dell'annullamento");
		textArea.focus();
		return false;
	}
	seiSicuroAnn("si");
	var r = true;
	if (r==true) {
		 var tagSelect = document.getElementById("idSelectUfficioAnnullamento");
		 if (tagSelect != null) {
			var childElem;
			for (var i=0; (i<tagSelect.options.length && ufficioSelected==null); i++) {
				childElem = tagSelect.options[i];
				if (childElem.selected) {
					ufficioSelected = childElem.value;
				}
			}

			/*QUI ABBIAMO L'UFFICIO SELEZIONATO*/
			document.forms[0].ufficioLavorazione.value = ufficioSelected;
	     	document.forms[0].noteAnnullamento.value=valore;

			 if(ID_MOTIVO_ANNULLAMENTO===undefined) {
				 ID_MOTIVO_ANNULLAMENTO = document.getElementById("idModelloMotivoAnnullamento").value;
			 }

            document.forms[0].modelloMotivoAnnullamento.value=modelloAnn;
			document.forms[0].id_motivo_annullamento.value=ID_MOTIVO_ANNULLAMENTO;
	    	document.forms[0].submit();
			document.forms[0].codPrel.value="";
			document.forms[0].ufficioLavorazione.value="";
	     	document.forms[0].noteAnnullamento.value="";
	     	document.forms[0].id_motivo_annullamento.value="";
	     	document.forms[0].modelloMotivoAnnullamento.value="";
	     	//ID_MOTIVO_ANNULLAMENTO="";
		 }
	 }
	 else {
 	   return;
	}
}

function hndChar(campo)
{
  campi="&><"; 
  valore=campo.value; 
  for (i=0; i<valore.length; i++) 
  {        
    if (campi.indexOf(valore.charAt(i))!=-1) 
    { 
      alert("Non utilizzare i caratteri: & < >");
      campo.value=valore.substr(0,i); 
      if(valore.length>i)
      {
        campo.value=valore.substr(0,i)+valore.substr(i+1,valore.length);
      }
	  campo.focus();
      break; 
    } 
  } 
}

function checkExistRichDuplicati(){
    console.log("controllo duplicati");
    var codPrel = document.forms[0].codPrel.value;

    var tipoRich = document.forms[0].tipo.value;

    $.ajax({
                type: "GET",
                contentType: "application/json; charset=utf-8",
                data: {
                    "codPrel": codPrel,
                    "tipoRich": tipoRich,
                    "ufficio": idUfficio
                },
                dataType: "json",
                cache: false,
                timeout: 600000,
                url: "getRichiesteCodPrel",
                success: function(result) {
                    LoadControlloCodPrelDupl(result);
                }
            });

}

function LoadControlloCodPrelDupl(nrRich){
    console.log("n rich dupl trovate:", nrRich);
    if(nrRich!=null && parseInt(nrRich)>0){
    	apriFinestraModale("controlloCodPrelDupl");
    	console.log("Esistono duplicati");
    }else {
        checkExistRichGen();
    }

}

function checkExistRichGen(){
    console.log("Non esistono duplicati, controllo altre richieste.");
    var codPrel = document.forms[0].codPrel.value;

    var tipoRich = "-";

    $.ajax({
                type: "GET",
                contentType: "application/json; charset=utf-8",
                data: {
                    "codPrel": codPrel,
                    "tipoRich": tipoRich,
                    "ufficio": idUfficio
                },
                dataType: "json",
                cache: false,
                timeout: 600000,
                url: "getRichiesteCodPrel",
                success: function(result) {
                    LoadControlloCodPrelGen(result);
                }
            });

}

function LoadControlloCodPrelGen(nrRich){
   console.log("n rich gen trovate:", nrRich);
    if(nrRich!=null && parseInt(nrRich)>0){
    	apriFinestraModale("controlloCodPrelGen");
    	console.log("esistono altre richieste");
    }
    else{
        console.log("non esistono altre richieste, invio ");
        inviaRichiesta();
    }

}


function inviaRichiesta(){
    var tipo = document.forms[0].tipo.value;
    switch(tipo) {
        case 'R' :
            document.forms[0].ufficioLavorazione.value = ufficioSelected;
            document.forms[0].id_motivo_cancellazione.value="";
            document.forms[0].noteCancellazione.value="";
            document.forms[0].id_motivo_annullamento.value="";
            document.forms[0].noteAnnullamento.value="";
            document.forms[0].submit();
            document.forms[0].codPrel.value="";
            document.forms[0].ufficioLavorazione.value="";
            break;
        case 'D' :
            confermaCancellazione(1);
            break;
        case 'J' :
            confermaAnnullamento(1);
            break;
    }
}

/***********************************
 * Gestione pdf
 * 
 * 
 * 
 */

/* mostra il pdf oppure no */
function viewPDF(idR,statoCard,statoPrec,codPrel)
{ 
	//alert (idR + " " + codPrel);
	
	if(statoCard=="2")
	{
		var url = "/servlet/viewPDFCard?codRich="+idR+"&statoPrec="+statoPrec+"&codPrel="+codPrel+"&uid="+utente+"&statoCard="+statoCard;
		document.forms[0].action = url;
		document.forms[0].target = "_blank";
		document.forms[0].submit();
	}
	else
	{
 	   errorBar(valorizzaErrore('3'), delay);  						
	}
}


/**********************************************
/********************************************** catch errori
/*********************************************/
 // La funzione stampa eventuali messaggi di errore ricevuti dai BEANS
function stampaMessaggioServer(messaggio) {
    if (messaggio != null && messaggio != "") 
    {	     
    	$("#ErrorBar").show();
		$('#ErrorText').append(messaggio);  	
		$("#ErrorBar").delay(20000).fadeOut(500);				
    }
    /* PULIAMO IL CODICE PRELIEVO*/
   // document.forms[0].codPrel.value = "";
}
/******************************************
/****************************************** funzioni eastern egg */
/*****************************************/


function eliminaPrel()
{
	var dataDa="",dataA="";
	if(document.forms[0].aDataEl.value != "")
	{
		dataA=document.forms[0].aDataEl.value.substr(6,4)+document.forms[0].aDataEl.value.substr(3,2)+
    		document.forms[0].aDataEl.value.substr(0,2)+"235959";
	}
	if(document.forms[0].daDataEl.value != "")
	{
    	dataDa=document.forms[0].daDataEl.value.substr(6,4)+document.forms[0].daDataEl.value.substr(3,2)+
        	document.forms[0].daDataEl.value.substr(0,2)+"000000";
	}
	if(document.forms[0].aRichEl.value!="" && document.forms[0].daRichEl.value!="" && (parseInt(document.forms[0].daRichEl.value) > parseInt(document.forms[0].aRichEl.value)))
	{
		alert("Il campo Da richiesta non può essere superiore al campo A richiesta");			
		document.forms[0].daRichEl.focus();
		return false;
	}
	else if(dataDa != "" && dataA != "" && dataDa>dataA)
	{
		alert("La Data Da non può essere superiore alla Data A ");			
		document.forms[0].daDataEl.focus();
		return false;
	}
	else if(document.forms[0].codPrelEl.value == "" && document.forms[0].daDataEl.value == "" && document.forms[0].aDataEl.value == "" && document.forms[0].aRichEl.value == "" && document.forms[0].daRichEl.value == "")
	{
		alert("Indicare almeno un criterio per eliminare le richieste dalla lista");
		document.forms[0].codPrelEl.focus();
		return false;
	}
	else
	{
      var r=confirm("Confermi l'ELIMINAZIONE dalla lista ? \n"+
		 "  \n");
	      if (r==true)
      {
    	 document.forms[0].action="/?elimina=1&rich=&codPrelEl="+document.forms[0].codPrelEl.value.toUpperCase()+
    			 "&daRich="+document.forms[0].daRichEl.value+"&aRich="+document.forms[0].aRichEl.value+
    			 "&daData="+dataDa+"&aData="+dataA;
         document.forms[0].submit();
      }
	      else
	      {
	        return;
	      }
	      eliminaClose();
	}	
}


function setDescrizione(idSelect){
	var defaultOption = $( "#" + idSelect + " option:selected" ).text();
   	$( ".show_selected" ).text(defaultOption);		
}

function apriFinestraModale(idFinestraModale) {
	var finestra = document.getElementById(idFinestraModale);
	if (finestra != null) {
		finestra.style.display = "block";
		enableModalWindow();
	}
}