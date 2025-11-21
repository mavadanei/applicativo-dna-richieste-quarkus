/**
 * Libreria di funzioni JQuery
 */

/* File di Helper */

/* backuppiamo la guida */

/* abbiamo anche un simpatico accordion */
/********************************
/* INIZIALIZZAZIONE COMPONENTI */
/********************************/
$(function() {
	$("#accordion").accordion({
		header: "h3",
		collapsible: true,
		heightStyle: "content",
		active: false
	});
});

/* tabs per gli helps inizializzazioni MANDATORIE */
$(function() {
	$("#tabs_decodifica").tabs({
		event: "click"
	});
	$("#tabs_decodifica").tabs({ active: 0 });
});

$(function() {
	$("#tabs_codifica").tabs({
		event: "click"
	});
	$("#tabs_codifica").tabs({ active: 0 });
});

$(function() {
	$("#tabs_modifica").tabs({
		event: "click"
	});
	$("#tabs_modifica").tabs({ active: 0 });
});

$(function() {
	$("#tabs_cancellazione").tabs({
		event: "click"
	});
	$("#tabs_cancellazione").tabs({ active: 0 });
});

$(function() {
	$("#tabs_proroga").tabs({
		event: "click"
	});
	$("#tabs_proroga").tabs({ active: 0 });
});

$(function() {
	$("[id^=tabs_generico_]").tabs({
		event: "click"
	});
	$("[id^=tabs_generico_]").tabs({ active: 0 });
});

//Stefano Paganini 27/08/2021 - INIZIO MODIFICA
$(function() {
	$("#tabs_ripetizione").tabs({
		event: "click"
	});
	$("#tabs_ripetizione").tabs({ active: 0 });
});
//Stefano Paganini 27/08/2021 - FINE MODIFICA

$(function() {
	$("#tabs_annullamento").tabs({
		event: "click"
	});
	$("#tabs_annullamento").tabs({ active: 0 });
});

/*
$(document).ready(function () {
	$("#guida").click(function () {
		$("#guida").fadeOut(function () {
			$("#guida").text(($("#guida").text() == 'NASCONDI GUIDA UTENTE') ? 'MOSTRA GUIDA UTENTE' : 'NASCONDI GUIDA UTENTE').fadeIn();
		})
	})
});
*/

/*$(function() {
	$(document).tooltip();
});*/

/* hmmmmmm */
function Refresh_Help() {

	$("#accordion").accordion("refresh");

	if ($('.cosaFare').is(':hidden')) {$('.cosaFare').show(); };

	if ($('.decodifica').is(':hidden')) {$('h3.decodifica').show('fade', 500); };

	if ($('#Decodifica').is(':hidden')) { $('#Decodifica').show('fade', 500); };

	if ($('.codifica').is(':hidden')) {$('h3.codifica').show('fade', 500); };

	if ($('#Codifica').is(':hidden')) {$('#Codifica').show('fade', 500); };

	if ($('.modifica').is(':hidden')) { $('h3.modifica').show('fade', 500); };

	if ($('#Modifica').is(':hidden')) { $('#Modifica').show('fade', 500); };

	if ($('.cancellazione').is(':hidden')) { $('h3.cancellazione').show('fade', 500); };

	if ($('#Cancellazione').is(':hidden')) { $('#Cancellazione').show('fade', 500); };

	if ($('.proroga').is(':hidden')) { $('h3.proroga').show('fade', 500); };

	if ($('#Proroga').is(':hidden')) { $('#Proroga').show('fade', 500); };

	// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
	if ($('.ripetizione').is(':hidden')) { $('h3.ripetizione').show('fade', 500); };

	if ($('#Ripetizione').is(':hidden')) { $('#Ripetizione').show('fade', 500); };
	// Stefano Paganini 27/08/2021 - FINE MODIFICA

	if ($('.annullamento').is(':hidden')) { $('h3.annullamento').show('fade', 500); };

    if ($('#Annullamento').is(':hidden')) { $('#Annullamento').show('fade', 500); };

	$("#accordion").accordion("refresh");

}

/* guide che guidano */
$(document).ready(function() {
	$("#guida").click(function() {
		/*if ( $('#HelpContent').is(':hidden') && $('#Menu').is(':visible') )*/
		if ($('#HelpContent').is(':hidden')) {
			$('#Menu').hide('fade', 200),
				//$('#HelpContent').show('fade', 1000);
				$('#HelpContent').slideDown("slow");
		}
		else if ($('#HelpContent').is(':visible'))
		/*else if ( $('#HelpContent').is(':visible') && $('#Menu').is(':hidden') ) */ {
			$('#Menu').show('fade', 200),
				//$('#HelpContent').hide('fade', 1000);
				$('#HelpContent').slideUp("slow");
			//,alert("Help visible")
		}
	});
}); /* end */

/*
$("#guida").click(function(){
	$(this).text(function(i, v){
	   return v === 'NASCONDI GUIDA UTENTE' ? 'MOSTRA GUIDA UTENTE' : 'NASCONDI GUIDA UTENTE'
	});
});
*/





/* guide che guidano generiche */
$(document).ready(function() {
	$("#guidaGenerica").click(function() {
		$("#accordion").accordion("refresh");
		//$('#HelpGenerico').toggle('fade', 600);
		$('#HelpGenerico_A').toggle('fade', 600);
	});
}); /* end */

function resetIndiciTabs() {
	$("[id^=tabs_generico]").tabs({ active: 0 });
	$("#tabs_cancellazione").tabs({ active: 0 });
	$("#tabs_codifica").tabs({ active: 0 });
	$("#tabs_decodifica").tabs({ active: 0 });
	$("#tabs_modifica").tabs({ active: 0 });
	$("#tabs_cancellazioneproroga").tabs({ active: 0 });
	// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
	$("#tabs_ripetizione").tabs({ active: 0 });
	// Stefano Paganini 27/08/2021 - FINE MODIFICA
}

/* perchè a noi piacciono i panorami a tutto schermo */
function landscape() {
	$('header').toggle(850);
}

/* download della guida utente */
function downloadDNA() {
	$('a#someID').attr({
		target: '_blank',
		href: '<%=PathContest%>/img/Manuale_Utente_DNA_WEB_REV_1.0.docx'
	});
}


/* barre come se piovesse (di errore) */
function errorBar(errore, delay) {
	$('#ErrorText').empty(errore);
	$("#ErrorBar").show();
	$('#ErrorText').append(errore);
	/*$('#ErrorText').append(delay); */
 	$('html, body').animate({scrollTop: '0px'}, 300);
	$("#ErrorBar").delay(delay).fadeOut(500);
}

/* OF help for decodifica 1 */


function clearForms() {
	$(':input').not(':button, :submit, :reset, :hidden, :checkbox, :radio').val('');
	$(':checkbox, :radio').prop('checked', false);
}


/* onready for anagrafica and clearing fields */
$(document).ready(function() {
	$("#ricAna").click(function() {
		$('#dnaForm').trigger("reset");
		clearForms();
		svuotacampiAna();

		$("#ricAna").hide();
		$("#ricAFIS").show();
		$("#ricCUI").show();

		$("#RAna").show();
		$("#RAfis").hide();
		$("#RCui").hide();

		$("#RicCodAFIS").hide();
		$("#RicCodCUI").hide();
		$("#ricercaAna").show('fade', 1000);
	});
	$("#ricAFIS").click(function() {
		$("#dnaForm").trigger("reset");
		clearForms();
		svuotacampiAna();

		$("#ricAna").show();
		$("#ricAFIS").hide();
		$("#ricCUI").show();

		$("#RAna").hide();
		$("#RAfis").show();
		$("#RCui").hide();

		$("#ricercaAna").hide();
		$("#RicCodCUI").hide();
		$("#RicCodAFIS").show('fade', 500);
	});
	$("#ricCUI").click(function() {
		$("#dnaForm").trigger("reset");
		clearForms();
		svuotacampiAna();

		$("#ricAna").show();
		$("#ricAFIS").show();
		$("#ricCUI").hide();

		$("#RAna").hide();
		$("#RAfis").hide();
		$("#RCui").show();

		$("#ricercaAna").hide();
		$("#RicCodAFIS").hide();
		$("#RicCodCUI").show('fade', 500);
	});

});

function HelpContestuale(what) {
	if (what == 1 || what == 3) {
		$("#InsCodPrel").addClass("CodPrelievoSelect");
	}





	/* pulsante cancellazione premuto */
	if (what == 2) {
		$("#tabs_cancellazione").tabs({ active: 1 });
		$("#Cancellazione").hide();
		$("#Help_Main_Decodifica").hide();
		$(".decodifica").hide();
	}


	/* onclick sul form */
	if (what == 3) {
		startHelp();
		ApriGuidaCorrente('DC', 1);
	}

	if (what == 4) {
		startHelp();
		ApriGuidaCorrente('D', 2);
	}

	/* ricerca anagrafica */
	if (what == 5) {
		//alert ("5");
		startHelp();
		$(".codifica").hide();
		$(".modifica").hide();
		$(".cancellazione").hide();
		$(".proroga").hide();
		$(".decodifica").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
		$(".cosaFare").hide();
		$("#tabs_ricercaAnagrafica").tabs({ active: 0 });
		$("#ricercaAnagrafica").hide();
		$(".ricercaAnagrafica").show();
	}

	/* ricerca anagrafica secondo step */
	if (what == 6) {
		//alert ("6");
		startHelp();
		$(".codifica").hide();
		$(".modifica").hide();
		$(".cancellazione").hide();
		$(".proroga").hide();
		$(".decodifica").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
		$(".cosaFare").hide();
		$("#tabs_ricercaAnagrafica").tabs({ active: 1 });
		$("#ricercaAnagrafica").hide();
		$(".ricercaAnagrafica").show();
		return;
	}

	/* codifica */
	if (what == 7) {
		//alert ("7");
		startHelp();
		$(".modifica").hide();
		$(".cancellazione").hide();
		$(".decodifica").hide();
		$(".proroga").hide();
		$(".cosaFare").hide();
		$("#tabs_ricercaAnagrafica").hide();

		/* pattern */
		$("#tabs_codifica").tabs({ active: 2 });
		$('#Codifica').hide();
		$(".codifica").show();
	}

	if (what == 8) /* modifica convalida */ {
		startHelp();
		$(".codifica").hide();
		$(".cancellazione").hide();
		$(".decodifica").hide();
		$(".cosaFare").hide();

		$("#tabs_ricercaAnagrafica").hide();

		/* pattern */
		$("#tabs_modifica").tabs({ active: 2 });
		$("#Modifica").hide();
		$(".modifica").show();
	}

	if (what == 9) /* cancellazione proroga */ {
		startHelp();
		$(".codifica").hide();
		$(".cancellazione").hide();
		$(".decodifica").hide();
		$(".cosaFare").hide();

		$("#tabs_ricercaAnagrafica").hide();

		/* pattern */
		$("#tabs_modifica").tabs({ active: 2 });
		$("#Modifica").hide();
		$(".modifica").show();
	}
	/* pulisce classe */
	if (what == 1) {
		$("#InsCodPrel").removeClass("CodPrelievoSelect");
	}

	return;
};

/* main switcher */
function NascondiListaRichieste(doit, quale) {
	//alert('NascondiListaRichieste(' + doit + ', ' + quale + ')');
	// cancellazione / decodifica / annullamento ON
	if (doit == 1) {
		$('#ricerca').hide('fade', 600);
		$('#scrollBody').hide('fade', 500);
		$('#idTabellaIntestazione').hide('fade', 400);
		$('#tab').hide('fade', 300);
		$('#divFooter').hide('fade', 200);
		$('#Legenda').hide('fade', 100);
		$('#' + quale).show('fade', 1000);
		doit = 0;
		$('#paginator').hide('fade', 100);
	}
	// cancellazione / decodifica / annullamento OFF
	else if (doit == 2) {
		$('#ricerca').show('fade', 100);
		$('#scrollBody').show('fade', 200);
		$('#idTabellaIntestazione').show('fade', 300);
		$('#tab').show('fade', 400);
		$('#divFooter').show('fade', 500);
		$('#Legenda').show('fade', 600);
		clearForms();
		ghostRiepilogo();
		chiudiGuida();
		$('#' + quale).hide('fade', 1000);
		$('#paginator').show('fade', 200);
		document.forms[0].tipo.value = "";
	}

	// #OpenUserList ON
	else if (doit == 3) {
		$('#selezionaRicerca').hide('fade', 600);
		$('#scrollBodyAna').hide('fade', 500);
		$('#idTabellaIntestazioneAna').hide('fade', 400);
		$('#Menu').hide('fade', 300);
		$('#divFooterAna').hide('fade', 200);
		$('#Legenda').hide('fade', 100);
		$('#results').show('fade', 500);
		$('#' + quale).show('fade', 1000);
		$('#paginatorAna').hide('fade', 100);
	}

	else if (doit == 31) {
		$('#openUserList').hide('fade', 100);
		$('#results').show('fade', 500);
		$('#' + quale).show('fade', 1000);
	}
	// #OpenUserList OFF
	else if (doit == 4) {
		document.forms[1].action = pathContestApp + "/newRichAna?flagControlloCheckUser=1";
		$('#listaAnagrafica').trigger("reset");
		pulisciCampiFormAna();
		$('.ricercaAnagrafica').hide('fade', 600);
		$('.ricercaDecodifica').hide('fade', 600);
		$('#HelpContent').hide('fade', 500);
			//$('#Menu').show('fade', 500);
		$('#results').hide('fade', 600);
		$('#selezionaRicerca').show('fade', 600);
		$('#scrollBodyAna').show('fade', 500);
		$('#idTabellaIntestazioneAna').show('fade', 400);
		$('#Menu').show('fade', 300);
		$('#divFooterAna').show('fade', 200);
		$('#Legenda').show('fade', 100);
		$('#' + quale).hide('fade', 1000);
		$('#paginatorAna').show('fade', 400);
	}


	/* codifica ON */
	else if (doit == 5) {
		$('#openUserList').hide('fade', 100);
		$('#results').show('fade', 500);
		$('#' + quale).show('fade', 1000);
		/*HelpContestuale(7);*/
		ApriGuidaCorrente('CO', 2);
		document.forms[0].tipo.value = "A";
	}

	/*codifica off*/
	else if (doit == 6) {
		annullaUltimo();
		$('#openUserList').show('fade', 100);
		$('#' + quale).hide('fade', 1000);
		document.forms[0].tipo.value = "";

	}

	/* modifica ON */
	else if (doit == 7) {
		ApriGuidaCorrente('M', 2);
		/*HelpContestuale(8);*/
		$('#openUserList').hide('fade', 100);
		$('#results').show('fade', 500);
		$('#' + quale).show('fade', 1000);
		document.forms[0].tipo.value = "MP";
	}

	/* modifica off*/
	else if (doit == 8) {
		annullaUltimo();
		$('#openUserList').show('fade', 100);
		$('#' + quale).hide('fade', 1000);
		document.forms[0].tipo.value = "";
	}

	/* canc proroga on */
	else if (doit == 9) {
		ApriGuidaCorrente('P', 1);
		/*HelpContestuale(9);*/
		$('#openUserList').hide('fade', 100);
		$('#results').show('fade', 500);
		$('#' + quale).show('fade', 1000);
		document.forms[0].tipo.value = "E";
	}

	/* canc proroga off */
	else if (doit == 10) {
		annullaUltimo();
		$('#openUserList').show('fade', 100);
		$('#' + quale).hide('fade', 1000);
		document.forms[0].tipo.value = "";
	}

	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	/* ripetizione on*/
	else if (doit == 11) {
		$('#openUserList').hide('fade', 100);
		$('#results').show('fade', 500);
		$('#' + quale).show('fade', 1000);
		/*HelpContestuale(7);*/
		ApriGuidaCorrente('RI', 2);
		document.forms[0].tipo.value = "I";
	}

	/* ripetizione off*/
	else if (doit == 12) {
		annullaUltimo();
		$('#openUserList').show('fade', 100);
		$('#' + quale).hide('fade', 1000);
		document.forms[0].tipo.value = "";
	}
	// Stefano Paganini 27/07/2021 - FINE MODIFICA

	/* annullamento on*/
    	else if (doit == 13) {
    		$('#openUserList').hide('fade', 100);
    		$('#results').show('fade', 500);
    		$('#' + quale).show('fade', 1000);
    		/*HelpContestuale(7);*/
    		ApriGuidaCorrente('AN', 2);
    		document.forms[0].tipo.value = "J";
    	}

    	/* annullamento off*/
    	else if (doit == 14) {
    		annullaUltimo();
    		$('#openUserList').show('fade', 100);
    		$('#' + quale).hide('fade', 1000);
    		document.forms[0].tipo.value = "";
    	}

	doit = 0;
	return false;


}

function mostraDiv(idFinestraModale) {
	//alert('mostraDiv(' + idFinestraModale + ')');
	var finestra = document.getElementById(idFinestraModale);
	if (finestra != null) {
		$(finestra).toggle('fade', 1000);
		finestra.style.display = "block";
		/*enableModalWindow();*/
	}
}

function NascondiDiv(idFinestraModale) {
	//	alert('NascondiDiv(' + idFinestraModale + ')');
	var finestra = document.getElementById(idFinestraModale);
	if (finestra != null) {
		$(finestra).toggle('fade', 1000);
		finestra.style.display = "none";
		/*disableModalWindow();*/
	}
}

/* facciamo pulizia */
function clearRiepilogo() {
	$(".modelloCance").text('');
	$(".motivoCance").text('');
	$(".modelloAnn").text('');
    $(".motivoAnn").text('');
	$('.CodiceInserito').text('');
	$('.show_selected').text('');
}

/* via via */
function ghostRiepilogo() {
	$('#riepilogoDatiDecod').hide();
	$('#riepilogoDatiCanc').hide();
	$('#riepilogoDatiCanc2').hide();
	$('#riepilogoDatiAnn').hide();
    $('#riepilogoDatiAnn2').hide();
	return;
}

function chiudiGuida() {
	/* clean condizioni */
	if ($('#HelpContent').is(':visible') && $('#Menu').is(':hidden')) {
		Refresh_Help();
		resetIndiciTabs();
		$('#HelpContent').hide('fade', 500),
			$('#Menu').show('fade', 500)
		//,alert("Help visible")
	}

	if ($('.modifica').is(':visible')) { $('.modifica').hide(); };

	if ($('.codifica').is(':visible')) { $('.codifica').hide(); };

	if ($('.decodifica').is(':visible')) { $('.decodifica').hide(); };

	if ($('.cancellazione').is(':visible')) { $('.cancellazione').hide(); };

	if ($('.cosaFare').is(':visible')) { $('.cosaFare').hide(); };

}

/* HELPERS */



function ApriGuidaCorrente(gui, tab) {
	$(".cosaFare").hide();
	$(".ricercaAnagrafica").hide();
	$(".ricercaDecodifica").hide();
	$(".codifica").hide();
	$(".decodifica").hide();
	$(".cancellazione").hide();
	$(".modifica").hide();
	$(".proroga").hide();
	// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
	$(".ripetizione").hide();
	// Stefano Paganini 27/08/2021 - FINE MODIFICA
	$(".annullamento").hide();

	if (gui == 'D') {
		$("#tabs_decodifica").tabs({ active: tab });
		$("#Decodifica").hide();
		$("h3.decodifica").show();

		$(".codifica").hide();
		$(".cancellazione").hide();
		$(".modifica").hide();
		$(".proroga").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
	}

	else if (gui == 'CO') {
		$("#tabs_codifica").tabs({ active: tab });
		$("#Codifica").hide();
		$("h3.codifica").show();

		$(".decodifica").hide();
		$(".cancellazione").hide();
		$(".modifica").hide();
		$(".proroga").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
	}

	else if (gui == 'M') {
		$("#tabs_modifica").tabs({ active: tab });
		$("#Modifica").hide();
		$("h3.modifica").show();

		$(".decodifica").hide();
		$(".cancellazione").hide();
		$(".codifica").hide();
		$(".proroga").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
	}

	else if (gui == 'P') {
		$("#tabs_proroga").tabs({ active: tab });
		$("#Proroga").hide();
		$("h3.proroga").show();

		$(".decodifica").hide();
		$(".cancellazione").hide();
		$(".codifica").hide();
		$(".modifica").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
	}

	else if (gui == 'CA') {
		$("#tabs_cancellazione").tabs({ active: tab });
		$("#Cancellazione").hide();
		$("h3.cancellazione").show();

		$(".decodifica").hide();
		$(".proroga").hide();
		$(".codifica").hide();
		$(".modifica").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();

	}

	else if (gui == 'R1') {
		$("#tabs_ricercaAnagrafica").tabs({ active: tab });
		$("#ricercaAnagrafica").hide();
		$(".ricercaAnagrafica").show();

		$(".decodifica").hide();
		$(".proroga").hide();
		$(".codifica").hide();
		$(".modifica").hide();
		$(".cancellazione").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
	}

	else if (gui == 'DC') {
		$("#tabs_ricercaDecodifica").tabs({ active: tab });
		$("#ricercaDecodifica").hide();
		$(".ricercaDecodifica").show();

		$(".decodifica").hide();
		$(".proroga").hide();
		$(".codifica").hide();
		$(".modifica").hide();
		$(".cancellazione").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
	}

	else if (gui == 'DCoff') {
		$(".ricercaDecodifica").hide();
		$(".ricercaAnagrafica").hide();
		$(".decodifica").hide();
		$(".proroga").hide();
		$(".codifica").hide();
		$(".modifica").hide();
		$(".cancellazione").hide();
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		$(".ripetizione").hide();
		// Stefano Paganini 27/08/2021 - FINE MODIFICA
		$(".annullamento").hide();
	}
	
	// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
	else if (gui == 'RI') {
		$("#tabs_ripetizione").tabs({ active: tab });
		$("#Ripetizione").hide();
		$("h3.ripetizione").show();

		$(".codifica").hide();
		$(".decodifica").hide();
		$(".cancellazione").hide();
		$(".modifica").hide();
		$(".proroga").hide();
		$(".annullamento").hide();
	}
	else if (gui == 'AN') {
    	$("#tabs_annullamento").tabs({ active: tab });
    	$("#Annullamento").hide();
    	$("h3.annullamento").show();

    	$(".codifica").hide();
    	$(".decodifica").hide();
    	$(".cancellazione").hide();
    	$(".modifica").hide();
    	$(".proroga").hide();
    	$(".ripetizione").hide();
    	}

	// Stefano Paganini 27/08/2021 - FINE MODIFICA
	gui = "";
	tab = "";
	return;
};

function apriGuida() {
	/* clean condizioni */
	if ($('#HelpContent').is(':hidden') && $('#Menu').is(':visible')) {
		Refresh_Help();
		resetIndiciTabs();
		/*$('#HelpContent').hide('fade', 500),
		$('#Menu').show('fade', 500)*/
	}
}

/* se cambi idea deve sparire tutto e tornare come prima */
function annullaUltimo() {
	$('#HelpContent').show();
	$('#Menu').hide('fade', 900);
	$(".codifica").hide();
	$(".modifica").hide();
	$(".cancellazione").hide();
	$(".decodifica").hide();
	// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
	$(".ripetizione").hide();
	// Stefano Paganini 27/08/2021 - FINE MODIFICA
	$(".annullamento").hide();
	$(".cosaFare").hide();
	$("#tabs_ricercaAnagrafica").show();
	$("#tabs_ricercaAnagrafica").tabs({ active: 1 });
	$("#ricercaAnagrafica").hide();
	$(".ricercaAnagrafica").show();
	resetPulsanti();
	return;
}

/* valorizziamo i mistakes in maniera opportuna */
function valorizzaErrore(how) {
	switch (how) {

		case '1':
			errore = "il campo Codice Prelievo è obbligatorio";
			delay = 5000;
			break;

		case '2':
			errore = "Il campo Codice Prelievo deve essere di dodici caratteri";
			delay = 8000;
			break;

		case '3':
			errore = "La Consultazione dei dati cartellino di una Richiesta INOLTRATA e NON Evasa dall'applicazione MONITOR non è consentita";
			delay = 20000;
			break;

		/* errori anagrafica */
		case '4':
			errore = "Ricerca Anagrafica: Il Nome è un campo obbligatorio e non può contenere caratteri numerici o segni di punteggiatura";
			delay = 22000;
			break;

		case '5':
			errore = "Ricerca Anagrafica: Il Cognome è un campo obbligatorio e non può contenere caratteri numerici o segni di punteggiatura";
			delay = 12000;
			break;

		case '6':
			errore = "Ricerca Anagrafica: Inserire la data di nascita in formato gg/mm/aaaa";
			delay = 10000;
			break;

		case '7':
			errore = "Ricerca Anagrafica: Impossibile utilizzare un valore superiore a trentuno per i giorni";
			delay = 10000;
			break;

		case '8':
			errore = "Ricerca Anagrafica: Impossibile utilizzare un valore superiore a dodici per i mesi";
			delay = 10000;
			break;

		case '9':
			errore = "Ricerca Anagrafica: Inserire l'anno nella data di nascita";
			delay = 10000;
			break;

		case '10':
			errore = "Ricerca Anagrafica: Inserire la data prelievo in formato gg/mm/aaaa";
			delay = 10000;
			break;

		case '11':
			errore = "Ricerca Anagrafica: Inserire il giorno in un intervallo tra uno e trentuno";
			delay = 10000;
			break;

		case '12':
			errore = "Ricerca Anagrafica: Inserire il mese in un intervallo tra uno e dodici";
			delay = 10000;
			break;

		case '13':
			errore = "Ricerca Anagrafica: Inserire l'anno di ricerca per il prelievo";
			delay = 10000;
			break;

		case '14':
			errore = "Ricerca Anagrafica: Inserire il codice AFIS da cercare nella base dati";
			delay = 10000;
			break;

		case '15':
			errore = "Ricerca Anagrafica: La lunghezza del codice AFIS deve essere di sette caratteri";
			delay = 10000;
			break;

		case '16':
			errore = "Ricerca Anagrafica: Inserire il codice CUI da cercare nella base dati";
			delay = 10000;
			break;

		case '17':
			errore = "Ricerca Anagrafica: La lunghezza del codice CUI deve essere di sette caratteri";
			delay = 10000;
			break;

		case '18':
			errore = "Cancellazione del prelievo: se si nasconde la guida, è necessario ripetere l'operazione per attivarne nuovamente la funzionalità";
			delay = 15000;
			break;

		case '19': // codifica
			errore = "Codifica del codice Prelievo: il campo ufficio deve essere valorizzato per poter inviare la richiesta";
			delay = 10000;
			break;

		case '20': // modifica ufficio
			errore = "Modifica del motivo della convalida: il campo ufficio deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;

		case '21': // modifica motivo
			errore = "Modifica del motivo della convalida: il campo motivo deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;

		case '22': // modifica ufficio | ufficio motivo
			errore = "Modifica del motivo della convalida: il campo motivo e il campo ufficio devono essere valorizzati per poter inviare la richiesta";
			delay = 15000;
			break;

		case '23': // cancellazione proroga | ufficio
			errore = "Cancellazione della Proroga: il campo ufficio deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;

		case '24': // cancellazione proroga | motivo
			errore = "Cancellazione della Proroga: il campo motivo deve essere valorizzato per poter inviare la richiesta";
			delay = 10000;
			break;

		case '25': // cancellazione proroga | ufficio motivo
			errore = "Cancellazione della Proroga: il campo motivo e il campo ufficio devono essere valorizzati per poter inviare la richiesta";
			delay = 15000;
			break;

		case '26': // richiesta  non selezionata
			errore = "Per archiviare una richiesta è necessario selezionarne una in stato completato.";
			delay = 10000;
			break;

		case '27': // richiesta  non selezionata
			errore = "Selezionare un modello dalla lista";
			delay = 10000;
			break;

		case '28': // decodifica
			errore = "Decodifica del codice Prelievo: il campo ufficio deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;

		case '29': // cancellazione ufficio
			errore = "Cancellazione del codice Prelievo: il campo ufficio deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;

		case '30': // cancellazione ufficio
			errore = "Cancellazione del codice Prelievo: il campo motivo della cancellazione deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;

		case '31': // cancellazione ufficio
			errore = "Cancellazione del codice Prelievo: i campi ufficio e motivo della cancellazione devono essere valorizzati per poter inviare la richiesta";
			delay = 15000;
			break;

		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA
		case '32': // ripetizione prelievo
			errore = "Ripetizione del Prelievo: il campo ufficio dell'Autorità Garante deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;
			
		case '33': // ripetizione prelievo
			errore = "Ripetizione del Prelievo: il campo numero provvedimento deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;
			
		case '34': // ripetizione prelievo
			errore = "Ripetizione del Prelievo: il campo data provvedimento deve essere valorizzato per poter inviare la richiesta";
			delay = 15000;
			break;
		// Stefano Paganini 27/08/2021 - INIZIO MODIFICA

        case '35': // ripetizione
        	errore = "Ripetizione del codice Prelievo: il campo ufficio deve essere valorizzato per poter inviare la richiesta";
        	delay = 10000;
        	break;

        case '36': // annullamento ufficio
        	errore = "Annullamento del codice Prelievo: il campo ufficio deve essere valorizzato per poter inviare la richiesta";
        	delay = 15000;
        	break;

        case '37': // annullamento ufficio
        	errore = "Annullamento del codice Prelievo: il campo motivo dell'annullamento deve essere valorizzato per poter inviare la richiesta";
        	delay = 15000;
        	break;

        case '38': // annullamento ufficio
        	errore = "Annullamento del codice Prelievo: i campi ufficio e motivo dell'annullamento devono essere valorizzati per poter inviare la richiesta";
        	delay = 15000;
        	break;

		case '99':
			errore = "Ricerca: Nessun risultato trovato per i valori inseriti nella ricerca.";
			delay = 15000;
			break;

		default: "Errore generico";
	}
	return errore;
}


function levalarumenta() {
	$(".blocco-tab").hide(); //nascondi tutti i contenuti delle tabs
	$("ul.tabs li").eq(1).addClass("active").show();
	$(".blocco-tab").eq(1).fadeIn(1000);
	//$(".contenitore_tabs").addClass("active").show();.fadeIn(1000);
	$(".contenitore_tabs").addClass("active").show();
	location.reload;
	//$("dnaForm").submit(function(e){
	//    e.preventDefault();
	// });

}

function SelezionaTabsDeco(doitt) {
	switch (doitt) {
		case 1:
			$('#tabs_decodifica-1').show();
			$('#tabs_decodifica-2').hide();
			$('#tabs_decodifica-3').hide();
			$('#tabs_decodifica-4').hide();
			$('#tabs_decodifica-5').hide();
			break;

		case 2:
			$('#tabs_decodifica-1').hide();
			$('#tabs_decodifica-2').show();
			$('#tabs_decodifica-3').hide();
			$('#tabs_decodifica-4').hide();
			$('#tabs_decodifica-5').hide();
			break;

		case 3:
			$('#tabs_decodifica-1').hide();
			$('#tabs_decodifica-2').hide();
			$('#tabs_decodifica-3').show();
			$('#tabs_decodifica-4').hide();
			$('#tabs_decodifica-5').hide();
			break;

		default:
			$('#tabs_decodifica-1').show();
			$('#tabs_decodifica-2').show();
			$('#tabs_decodifica-3').show();
			$('#tabs_decodifica-4').show();
			$('#tabs_decodifica-5').show();
	}
}

function svuotacampiAna() {
	$("#nomeAna").text('');
	$("#cognomeAna").text('');
	$("#datanascita").text('');
	$("#dataprelievo").text('');
	$("#AFISana").text('');
	$("#CUIana").text('');
	return;
}

function startHelp() {
	$('#Menu').hide('fade', 200),
		$('#HelpContent').slideDown("slow");
}

function eliminaReset() {
	document.forms[0].codPrelEl.value = "";
	document.forms[0].daRichEl.value = "";
	document.forms[0].aRichEl.value = "";
	document.forms[0].daDataEl.value = "";
	document.forms[0].aDataEl.value = "";
}

function resetPulsanti() {
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	var pulsanteRichiestaRipetizione = document.getElementById("richiestaRipetizione");
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	var pulsanteRichiestaAnnullamento = document.getElementById("richiestaAnnullamento");
	var pulsanteRichiestaCodifica = document.getElementById("richiestaCodifica");
	var pulsanteModificaMotivoPrelievo = document.getElementById("richiestaModificaPrelievo");
	var pulsanteCancellazioneProroga = document.getElementById("richiestaCancellazioneProroga");
	var titoloPulsanti = "Per abilitare la funzionalità selezionare prima un risultato dalla lista";
	// Stefano Paganini 27/07/2021 - INIZIO MODIFICA
	pulsanteRichiestaRipetizione.disabled = true;
	pulsanteRichiestaRipetizione.title = titoloPulsanti;
	// Stefano Paganini 27/07/2021 - FINE MODIFICA
	pulsanteRichiestaAnnullamento.disabled = true;
    pulsanteRichiestaAnnullamento.title = titoloPulsanti;
	pulsanteRichiestaCodifica.disabled = true;
	pulsanteRichiestaCodifica.title = titoloPulsanti;
	pulsanteModificaMotivoPrelievo.disabled = true;
	pulsanteModificaMotivoPrelievo.title = titoloPulsanti;
	pulsanteCancellazioneProroga.disabled = true;
	pulsanteCancellazioneProroga.title = titoloPulsanti;
}

// Stefano Paganini 05/08/2021 - INIZIO MODIFICA
$(function() {
	$("#dataProvvedimento").datepicker({
		changeMonth: true,
		changeYear: true,
		closeText: 'Chiudi',
		prevText: 'Prec',
		nextText: 'Succ',
		currentText: 'Oggi',
		monthNames: ['Gennaio', 'Febbraio', 'Marzo', 'Aprile', 'Maggio', 'Giugno', 'Luglio', 'Agosto', 'Settembre', 'Ottobre', 'Novembre', 'Dicembre'],
		monthNamesShort: ['Gen', 'Feb', 'Mar', 'Apr', 'Mag', 'Giu', 'Lug', 'Ago', 'Set', 'Ott', 'Nov', 'Dic'],
		dayNames: ['Domenica', 'Lunedì', 'Martedì', 'Mercoledì', 'Giovedì', 'Venerdì', 'Sabato'],
		dayNamesShort: ['Dom', 'Lun', 'Mar', 'Mer', 'Gio', 'Ven', 'Sab'],
		dayNamesMin: ['Do', 'Lu', 'Ma', 'Me', 'Gi', 'Ve', 'Sa'],
		dateFormat: 'dd/mm/yy',
		firstDay: 1,
		maxDate:0, //francesco molinaro 28/03/2022
		isRTL: false
	});
});
// Stefano Paganini 05/08/2021 - FINE MODIFICA

