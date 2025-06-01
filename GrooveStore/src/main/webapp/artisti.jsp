<%--
  Created by IntelliJ IDEA.
  User: Luis
  Date: 01/06/2025
  Time: 13:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="navbar.jsp" %>
<html>
<head>
    <title>Artisti - GrooveStore</title>
    <link rel="stylesheet" href="./css/artisti.css">
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"> <!-- lente di ingrandimento -->
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>

<main class="content">
    <section class="hero">
        <h1>Scopri gli Artisti</h1>
        <p>Esplora la nostra collezione dei migliori artisti in primo piano</p>
        <div class="search-box">
            <input type="text" id="searchInput" placeholder="Cerca un artista...">
            <button type="submit">
                <i class="fas fa-search"></i>
            </button>
        </div>
    </section>

    <section class="artist-grid">
        <div class="artist-card" data-name="Kendrick Lamar">
            <img src="images/" alt="Artista 1">
            <h3>Kendrick Lamar</h3>
        </div>
        <div class="artist-card" data-name="Vasco Rossi">
            <img src="images/" alt="Artista 2">
            <h3>Vasco Rossi</h3>
        </div>
        <div class="artist-card" data-name="Geolier">
            <img src="images/" alt="Geolier">
            <h3>Geolier</h3>
        </div>
        <div class="artist-card" data-name="Luche">
            <img src="images/" alt="Artista 4">
            <h3>Luche</h3>
        </div>

    </section>
    <p id="noResults" class="no-results" style="display: none;">Nessun artista trovato.</p>
</main>

<script>
    const searchInput = document.getElementById("searchInput");
    const noResults = document.getElementById("noResults");

    searchInput.addEventListener("input", () => {
        const filter = searchInput.value.toLowerCase();
        const cards = document.querySelectorAll(".artist-card");
        let matchFound = false;

        cards.forEach(card => {
            const name = card.dataset.name.toLowerCase();
            if (name.includes(filter)) {
                card.style.display = "block";
                matchFound = true;
            } else {
                card.style.display = "none";
            }
        });

        // Mostra/nasconde il messaggio "nessun artista trovato"
        noResults.style.display = matchFound ? "none" : "block";
    });
</script>


</body>
</html>


