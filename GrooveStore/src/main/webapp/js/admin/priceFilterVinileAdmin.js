document.addEventListener("DOMContentLoaded", function () {
    const priceRange = document.getElementById("price");  // lo slider
    const priceValueSpan = document.getElementById("priceValue"); // per mostrare il valore selezionato

    priceRange.addEventListener("input", function () {
        const prezzoSelezionato = priceRange.value;
        priceValueSpan.textContent = prezzoSelezionato; // aggiorna il valore visualizzato

        const xhttp = new XMLHttpRequest();
        xhttp.open("POST", "json-servlet-price-vinile-admin", true); // servlet per filtro prezzo
        xhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded");

        // invia il prezzo massimo selezionato
        xhttp.send("maxPrice=" + encodeURIComponent(prezzoSelezionato));

        xhttp.onreadystatechange = function () {
            if (this.readyState === 4 && this.status === 200) {
                let result = JSON.parse(this.responseText);
                console.log(result);
                const hidden = document.getElementById("hidden");
                hidden.innerHTML = "";
                if(result.length == 0){
                    const cards = document.getElementById("cards");
                    cards.innerHTML = "";
                    const hidden = document.getElementById("hidden");
                    hidden.innerHTML += `<p>` + "Nessun Vinile trovato" + `</p>`;
                }else {
                    const hidden = document.getElementById("hidden");
                    hidden.innerHTML = "";
                    const cards = document.getElementById("cards");
                    cards.innerHTML = "";
                    for (let i = 0; i < result.length; i++) {
                        const vin = result[i];

                        const trash = `<svg class="trash" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512"><!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.--><path d="M135.2 17.7L128 32 32 32C14.3 32 0 46.3 0 64S14.3 96 32 96l384 0c17.7 0 32-14.3 32-32s-14.3-32-32-32l-96 0-7.2-14.3C307.4 6.8 296.3 0 284.2 0L163.8 0c-12.1 0-23.2 6.8-28.6 17.7zM416 128L32 128 53.2 467c1.6 25.3 22.6 45 47.9 45l245.8 0c25.3 0 46.3-19.7 47.9-45L416 128z"/></svg>`;

                        let stock = "";
                        if(vin.quantita != 0) {
                            stock =  `<div class="stock">` + "In Stock:" + vin.quantita + `</div>`;
                        }else{
                            stock = `<div class="stock2">` +"Non in stock" + `</div>`
                        }

                        cards.innerHTML += `
                    <div class="card">
                      <div class="badge">
                        <form action= "delete-vinile" method="post">
                          <input type="hidden" name="idVinile" value="`+vin.idVinile+`">
                          <input type="hidden" name="path" value="vinile.jsp">
                          <input type="hidden" name="nomeVinile" value="null">         
                          <input type="hidden" name="path-prev" value="vinile.jsp">           
                          <button class="btn1">
                            ` + trash + `
                          </button>
                        </form>
                      </div>
                      <div class="tilt">
                        <div class="img">
                         <a href="visualizzaVinile.jsp?nomeVinile=`+vin.nomeVinile+`&path-prev=vinile.jsp">
                          <img src=" ` + vin.immagine1 + `" alt="vinile">
                        </a>
                        </div>
                      </div>
                      <div class="info">
                        <div class="cat">` + "Genere:" + vin.genereVinile + `</div>
                        <h2 class="title">` + vin.nomeVinile + `</h2>                        <p class="desc">` + vin.nomeArtista + `</p>
                        <div class="bottom">
                          <div class="price">
                            <span class="new">` + "€" + vin.prezzo + `</span>
                            </div>
                        </div>
                        <div class="meta">
                           `+stock+`  
                        </div>
                      </div>
                    </div>`;
                    }
                }
            }
        };
    });
});
