<%@ page import="model.bean.Utente" %><%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 14/07/2025
  Time: 21:51
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Checkout</title>
    <link rel="stylesheet" href="css/checkout.css">
</head>
<body>
<%@include file="navbar.jsp"%>
<div class="container">
    <div class="row">
        <!-- Sidebar -->
        <div class="sidebar">
            <img class="user-img" src="images/logo_GrooveStore.png" alt="Logo">
            <h4>Riepilogo Ordine</h4>
            <p class="email"></p>
            <form action="checkout-servlet" method="post">
            <div class="menu-vertical">
                <ul class="menu-list" id="carrelloList">
                    <!-- contenuto creato dinamicamente con js sotto-->
                </ul>
            </div>

            <div id="totaleCarrello" class="totale-carrello">
                <!-- Qui viene crato dinamicamnete il totale -->
            </div>
        </div>

        <!-- Contenuto centrale -->
        <div class="content">
            <div class="inner-content">
                <h3>Informazioni di spedizione</h3>
                <%
                    Utente u = (Utente) session.getAttribute("utente");
                %>
                <div class="form-row" style="margin-top: 20px">
                    <div class="form-group">
                        <label>Nome</label>
                        <input type="text" name="nome" value="<%= u.getNome() %>">
                    </div>
                    <div class="form-group">
                        <label>Cognome</label>
                        <input type="text" name="cognome" value="<%= u.getCognome() %>">
                    </div>
                </div>

                <div class="form-group">
                    <label>Indirizzo</label>
                    <input type="text" name="via" value="<%= u.getVia() %>">
                </div>

                <div class="form-row">
                    <div class="form-group">
                        <label>Città</label>
                        <input type="text" name="citta" value="<%= u.getCitta() %>">
                    </div>

                    <div class="form-group">
                        <label>CAP</label>
                        <input type="text" name="cap" value="<%= u.getCap() %>">
                    </div>

                    <div class="form-group">
                        <label>Provincia</label>
                        <input type="text" name="provincia" value="<%= u.getProvincia() %>">
                    </div>
                </div>

                <h3 style="margin-top: 20px">Informazioni di pagamento</h3>

                <div class="form-group" style="margin-top: 20px">
                    <label>Numero della carta</label>
                    <input type="text" name="numberCard" placeholder="0123-4567-8901-234"  pattern="\d{13,19}" required>
                </div>
                <div class="form-group">
                    <label>Intestatario della carta</label>
                    <input type="text" name="proprietario" placeholder="Intestatario della carta" pattern="[A-Za-zÀ-ÿ\s'-]{2,50}" required>
                </div>

                    <div class="form-row" style="margin-top: 20px">
                    <div class="form-group">
                        <label>Data di scadenza</label>
                        <div id="left">
                            <select name="month" id="month" onchange="" size="1" required>
                                <option value="00">MM</option>
                                <option value="01">01</option>
                                <option value="02">02</option>
                                <option value="03">03</option>
                                <option value="04">04</option>
                                <option value="05">05</option>
                                <option value="06">06</option>
                                <option value="07">07</option>
                                <option value="08">08</option>
                                <option value="09">09</option>
                                <option value="10">10</option>
                                <option value="11">11</option>
                                <option value="12">12</option>
                            </select>
                            <p>/</p>
                            <select name="year" id="year" onchange="" size="1" required>
                                <option value="00">YY</option>
                                <option value="01">25</option>
                                <option value="02">26</option>
                                <option value="03">27</option>
                                <option value="04">28</option>
                                <option value="05">29</option>
                                <option value="06">30</option>
                                <option value="07">31</option>
                                <option value="08">32</option>
                                <option value="09">33</option>
                                <option value="10">34</option>
                            </select>
                        </div>
                    </div>
                    <div class="form-group">
                        <label>CVV</label>
                        <input type="text" name="cvv" placeholder="Inserisci il cvv" pattern="\d{3}" required>
                    </div>
                </div>

                <div class="form-actions">
                    <button type="submit" class="profile-button">Acquista</button>
                </div>
            </form>
            </div>
        </div>



    </div>
</div>
<%@ include file="footer.jsp" %>

<script>
    document.addEventListener("DOMContentLoaded", function () {
        fetch('visualizza-carrello-servlet', {
            method: 'POST'
        })
            .then(response => response.json())
            .then(data => {
                const lista = document.getElementById("carrelloList");
                const tot = document.getElementById("totaleCarrello");
                lista.innerHTML = "";
                console.log(data);

                if (data.length === 0) {
                    const vuoto = document.createElement("li");
                    vuoto.textContent = "Il carrello è vuoto.";
                    lista.appendChild(vuoto);
                    return;
                }

                let totale = 0;

                data.forEach(item => {
                    let idItemValue, idItemName, nomeProdotto, nomeArtista, immagine, prezzo, qta;
                    let index = -1;

                    if (item.idCd) {
                        idItemValue = item.idCd;
                        idItemName = "idCd";
                        nomeProdotto = item.nomeCd;
                        nomeArtista = item.nomeArtista;
                        immagine = item.immagine1;
                        prezzo = item.prezzo;
                        qta = item.qtaCd;
                        index += 1;
                    } else if (item.idVinile) {
                        idItemValue = item.idVinile;
                        idItemName = "idVinile";
                        nomeProdotto = item.nomeVinile;
                        nomeArtista = item.nomeArtista;
                        immagine = item.immagine1;
                        prezzo = item.prezzo;
                        qta = item.qtaCd;
                        index += 1;
                    } else if (item.idAccessorio) {
                        idItemValue = item.idAccessorio;
                        idItemName = "idAccessorio";
                        nomeProdotto = item.nomeAccessorio;
                        nomeArtista = "Accessorio";
                        immagine = item.immagine1;
                        prezzo = item.prezzo;
                        qta = item.qtaCd;
                        index += 1;
                    }

                    totale += prezzo * qta;

                    const li = document.createElement("li");
                    li.classList.add("carrello-item");
                    li.innerHTML = `
                    <div class="carrello-box">
                    <input type="hidden" name="tipoId" value="`+idItemName+`">
                    <input type="hidden" name="valoreId" value="`+idItemValue+`">
                    <input type="hidden" name="size" value="`+data.length+`">
                    <input type="hidden" name="quantita" value="`+qta+`">
                    <input type="hidden" name="nomiProdotto" value="`+nomeProdotto+`">
                    <input type="hidden" name="prezzo" value="`+prezzo+`">
                        <img src="`+immagine+`" alt="`+nomeProdotto+`" class="carrello-img" />
                        <div class="carrello-info">
                            <strong>`+nomeProdotto+`</strong><br>
                            <span>`+nomeArtista+`</span><br>
                            <small>` +"Quantità: " + qta +`</small><br>
                            <small>`+"€" + prezzo +`</small>
                        </div>
                    </div>
                `;
                    lista.appendChild(li);
                });
                const totaleArrotondato = totale.toFixed(2);
                tot.innerHTML = `<strong>`+"Totale: €" + totaleArrotondato + `</strong>
                <input type="hidden" name="totale" value="`+totaleArrotondato+`">`;

            })
            .catch(error => {
                console.error("Errore nel caricamento del carrello:", error);
            });
    });
</script>
</body>
</html>
