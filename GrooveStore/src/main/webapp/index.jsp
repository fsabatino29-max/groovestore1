<%@ page import="java.util.ArrayList" %>
<%@ page import="model.bean.CardHome" %>
<%@ page import="model.sql.Connessione" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="model.query.QuerySelect" %>
<%@ page import="java.sql.SQLException" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Groove Store</title>
    <link rel="navbar" href="./navbar.jsp">
    <link rel="card" href="card.jsp">
    <link rel="stylesheet" href="./css/index.css">
</head>

<body style="background-color: white">
<%@ include file="navbar.jsp" %>


<%
    String popupMessage = (String) request.getAttribute("message");
    if (popupMessage != null) {
        if(request.getAttribute("type").equals("success")){
%>
<div class="popup success" id="popup success">
    <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
        <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
        <path d="M256 512A256 256 0 1 0 256 0a256 256 0 1 0 0 512zM369 209L241 337c-9.4 9.4-24.6 9.4-33.9 0l-64-64c-9.4-9.4-9.4-24.6 0-33.9s24.6-9.4 33.9 0l47 47L335 175c9.4-9.4 24.6-9.4 33.9 0s9.4 24.6 0 33.9z"/>
    </svg>
    <%= popupMessage %>
</div>

<script>
    const popup = document.getElementById("popup success");
    setTimeout(() => {
        popup.style.opacity = '0';
        setTimeout(() => popup.remove(), 500); // Rimuove il popup dopo la dissolvenza
    }, 3000)    ;
</script>

<%
        }
    }
%>


<!-- Slideshow container -->
<div class="slideshow-container">

    <!-- Full-width images with number and caption text -->
    <div class="mySlides fade">
        <img src="./images/ShopHome.png" style="width:100%">
        <div class="text">Rivivi la magia del suono analogico: vinili e CD selezionati per veri appassionati.</div>
    </div>

    <div class="mySlides fade">
        <img src="./images/LucheHome.png" style="width:100%">
        <div class="text">Qualcosa di grande sta per arrivare... Riuscirai a indovinare chi?</div>
    </div>

    <div class="mySlides fade">
        <img src="./images/DrakeHome.png" style="width:100%">
        <div class="text"></div>
    </div>

    <!-- Next and previous buttons -->
    <a class="prev" onclick="prevSlide()">&#10094;</a>
    <a class="next" onclick="nextSlide()">&#10095;</a>
</div>
<br>
<br>

<div class="conteneir">
    <div class="trend">
        <h2>Di Tendenza</h2>
    </div>
    <div class="line">
        <hr class="a">
    </div>
    <div class="cards">
        <%
            Connessione c = new Connessione();
            Connection conn = c.connessione();
            QuerySelect qs = new QuerySelect(conn);

            //Riprendiamo i valori del database
            ArrayList<CardHome> cards = new ArrayList<>();
            try {
                cards = qs.getVinileArtistaIndex();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            //riordiniamo in maniera decresente
            cards.sort((v1, v2) -> Integer.compare(v2.getQuantita(), v1.getQuantita()));

            //Estraiamo i 3 valori massimi
            ArrayList<CardHome> massimeCards = new ArrayList<>(cards.subList(0, Math.min(3, cards.size())));

            for (CardHome cardHome : massimeCards) {
                request.setAttribute("card", cardHome);
        %>
                    <jsp:include page="card.jsp"/>
        <% } %>

    </div>
</div>
<%@ include file="footer.jsp" %>

<script>
    let slideIndex = 0;
    let slides = document.getElementsByClassName("mySlides");
    let slideInterval;

    function showSlides(index) {
        if (!slides.length) return;

        for (let i = 0; i < slides.length; i++) {
            slides[i].style.display = "none";
        }

        if (index >= slides.length) slideIndex = 0;
        else if (index < 0) slideIndex = slides.length - 1;
        else slideIndex = index;

        slides[slideIndex].style.display = "block";
    }

    function nextSlide() {
        showSlides(slideIndex + 1);
        resetInterval();
    }

    function prevSlide() {
        showSlides(slideIndex - 1);
        resetInterval();
    }

    function resetInterval() {
        clearInterval(slideInterval);
        slideInterval = setInterval(() => showSlides(slideIndex + 1), 5000);
    }

    window.onload = function () {
        showSlides(slideIndex);
        slideInterval = setInterval(() => showSlides(slideIndex + 1), 5000);
    }
</script>
</body>
</html>
