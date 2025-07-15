document.addEventListener("DOMContentLoaded", function () {
    // Quando l'utente cambia artista dalla select
    document.getElementById("ordini").addEventListener("change", function () {
        const ordine = this.value;

        const xhttp = new XMLHttpRequest();
        xhttp.open("POST", "json-visualizza-ordine", true);
        xhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
        xhttp.send("Nome=" + encodeURIComponent(ordine));

        xhttp.onreadystatechange = function () {
            if (this.readyState === 4 && this.status === 200) {
                let result = JSON.parse(this.responseText);

                document.getElementById("codiceOrdine").value = result[0].codiceOrdine;
                document.getElementById("idUtente").value = result[0].idUtente;
                document.getElementById("idCarrello").value = result[0].idCarrello;
                document.getElementById("stato").value = result[0].stato;
                document.getElementById("data").value = result[0].dataOrdine;
                document.getElementById("totale").value = result[0].totale;
                document.getElementById("metodo").value = result[0].metodoPagamento;
            }
        }
    });
});
