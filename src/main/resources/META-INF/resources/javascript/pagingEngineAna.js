/*pagingEngineAna.js FILE DI SCRIPTING PER LA GESTIONE DELLA PAGINAZIONE parte anagrafica*/

var numPaginaAna = 1;
var offsetAna = 0;
var richiestaInizialeAna = 1;
var richiestaFinaleAna;
var totaleRichiesteAna;

function giraPaginaAna(isAvanti){

    numPaginaAna += isAvanti;

    document.getElementById("succAna").disabled = true;
    document.getElementById("precAna").disabled = true;

    offsetAna = numRecord4Page * (numPaginaAna - 1);
	
	reloadNuovaListaRichiesteAna();

}

function setPaginaUnoAna(countTotaleRecord, record4page){
    document.getElementById("idCurrPageAna").innerHTML = numPaginaAna;
    document.getElementById("precAna").disabled = true;
    document.getElementById("richiestaInizialeAna").innerText = richiestaInizialeAna;
    totaleRichiesteAna = countTotaleRecord;
    document.getElementById("idTotaleRecordAna").innerText = totaleRichiesteAna;
    numRecord4Page = parseInt(record4page);
    document.getElementById("succAna").disabled = ((numPaginaAna * numRecord4Page) >= totaleRichiesteAna);
	
}