/*engine.js FILE DI SCRIPTING PER LA GESTIONE DELLA PAGINAZIONE*/

var numPagina = 1;
var offset =0;
var richiestaIniziale;
var richiestaFinale;
var numRecord4Page;
var totaleRichieste;

function giraPagina(isAvanti){		
		
	numPagina += isAvanti
	
	document.getElementById("succ").disabled=true;
	document.getElementById("prec").disabled=true;
		
	offset= numRecord4Page*(numPagina-1);
	
	reloadNuovaListaRichieste();
	
	
}

function setPaginaUno(countTotaleRecord,record4page){ 
	document.getElementById("idCurrPage").innerHTML = numPagina;
	document.getElementById("prec").disabled = true;
	document.getElementById("richiestaIniziale").innerText = 1;
	totaleRichieste=countTotaleRecord;
	document.getElementById("idTotaleRecord").innerText = totaleRichieste;
	numRecord4Page = parseInt(record4page);
	
	if((numPagina*numRecord4Page) >= totaleRichieste){
		document.getElementById("succ").disabled = true;
	}else{
		document.getElementById("succ").disabled = false;
	}
	
}