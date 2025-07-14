 document.addEventListener("DOMContentLoaded", function () {
    // Quando l'utente cambia artista dalla select
    document.getElementById("artisti").addEventListener("change", function () {
        const nomeArtista = this.value;

        const xhttp = new XMLHttpRequest();
        xhttp.open("POST", "json-visualizza-artista", true);
        xhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
        xhttp.send("Nome=" + encodeURIComponent(nomeArtista));

        xhttp.onreadystatechange = function () {
            if (this.readyState === 4 && this.status === 200) {
                let result = JSON.parse(this.responseText);

                document.getElementById("idArtista").value = result[0].idArtista;
                document.getElementById("nome").value = result[0].nome;
                document.getElementById("nazionalita").value = result[0].nazionalita;
                document.getElementById("genere").value = result[0].genere;
                document.getElementById("giorno").value = result[0].giorno_nascita;
                document.getElementById("mese").value = result[0].mese_nascita;
                document.getElementById("anno").value = result[0].anno_nascita;
                document.getElementById("descrizione").value = result[0].descrizione;
                document.getElementById("img1").value = result[0].immagine1;
                document.getElementById("img2").value = result[0].immagine2;
            }
        }
    });
});
