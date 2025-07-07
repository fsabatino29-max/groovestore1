<%--
  Created by IntelliJ IDEA.
  User: Luis
  Date: 30/05/2025
  Time: 11:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>NavBar</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <link rel="stylesheet" href="./css/navbar.css">
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>
<nav>
    <div class="nav-container">
    <!-- Colonna a sinistra con logo -->
    <div class="logo">
        <a href="index.jsp">
            <img src="images/logo_GrooveStore.png" alt="Logo GrooveStore">
        </a>
    </div>

    <!-- Colonna centrale con menu centrale -->
    <div class="menu">
        <a href="artisti.jsp">Artisti</a>
        <a href="cd.jsp">CD</a>
        <a href="#">Vinili</a>
        <a href="#">Accessori</a>
    </div>

    <!-- Colonna a destra per profilo e carrello -->
        <div class="nav-right">
            <button type="button" class="btn3" onclick="openCart()">
                <i class="fas fa-shopping-cart"></i>
            </button>
            <%
                if(session.getAttribute("utente") != null){
                    %>
                    <a href="areaRiservataUtente.jsp"><i class="fas fa-user"></i></a>
            <%
                }else if(session.getAttribute("admin") != null){
            %>
                    <a href="areaRiservataAdmin.jsp"><i class="fas fa-user"></i></a>
            <%
                }else{
            %>
                <a href="login.jsp"><i class="fas fa-user"></i></a>
            <%
                }
            %>
        </div>
    </div>
</nav>

<!-- Overlay che oscura lo sfondo -->
<div id="cartOverlay" class="cart-overlay"></div>

<!-- Pannello laterale del carrello -->
<div id="cartSidebar" class="cart-sidebar">
    <div class="cart-header" style="color: black">
        <h3>Il tuo Carrello</h3>
        <button id="closeCart" class="close-btn">&times;</button>
    </div>
    <div class="cart-content">
        <p>Il tuo carrello è attualmente vuoto.</p>
    </div>
    <div class="tot" style="color: #000000"><%-- vedere js per l'impelentazione del div --%></div>
    <div class="checkout-container">
        <button class="checkout-btn">Checkout</button>
    </div>
</div>

<script>
    const closeCart = document.getElementById("closeCart");
    const cartSidebar = document.getElementById("cartSidebar");
    const cartOverlay = document.getElementById("cartOverlay");

    function openCart() {
        cartSidebar.classList.add("show");
        cartOverlay.classList.add("show");

        fetch('visualizza-carrello-servlet', {
            method: 'POST'
        })
            .then(response => response.json())
            .then(data => {
                const container = document.querySelector(".cart-content");
                container.innerHTML = ""; // pulisce il contenuto precedente

                if (data.length === 0) {
                    container.innerHTML = "<p>Il carrello è vuoto.</p>";
                    return;
                }

                let total = 0;
                let qtasel = 0;

                console.log(data);
                data.forEach(cd => {
                    total += parseFloat(cd.prezzo) * parseInt(cd.qtaCd);
                    qtasel += parseInt(cd.qtaCd);
                    console.log(total);
                    console.log(qtasel);

                    const item = document.createElement("div");
                    item.classList.add("cart-item");
                    const removeElement = ` <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 384 512"><!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.--><path d="M342.6 150.6c12.5-12.5 12.5-32.8 0-45.3s-32.8-12.5-45.3 0L192 210.7 86.6 105.4c-12.5-12.5-32.8-12.5-45.3 0s-12.5 32.8 0 45.3L146.7 256 41.4 361.4c-12.5 12.5-12.5 32.8 0 45.3s32.8 12.5 45.3 0L192 301.3 297.4 406.6c12.5 12.5 32.8 12.5 45.3 0s12.5-32.8 0-45.3L237.3 256 342.6 150.6z"/></svg>`

                    item.innerHTML = `
                    <div class="cart-item-custom">
                        <div class="cart-img">
                            <img src=" ` +cd.immagine1+`" alt="`+cd.nomeCd+`">
                        </div>
                        <div class="cart-details">
                            <h2>`+cd.nomeCd+`</h2>
                              <p class="artist">`+cd.nomeArtista+`</p>
                              <div class="quantity-selector">
                                   <span class="qty-value">`+"Quantita selezionata: " +cd.qtaCd+`</span>
                        </div>
                    </div>
                   <form action="delete-item-carrello" method="post">
                        <div class="cart-actions">
                          <input type="hidden" name="idCd" value="`+cd.idCd+`">
                          <button class="remove-item">`+removeElement+`</button>
                          <p class="price">`+"€"+cd.prezzo+`</p>
                        </div>
                    </form>
                  </div>`;
                                    container.appendChild(item);
                });
                const totalDiv = document.querySelector(".tot");
                totalDiv.classList.add("cart-total");
                totalDiv.innerHTML = `
                    <h2>`+ "Sommario" + `</h2>
                    <p>`+"Quantita selezionata :"+ qtasel +`</p>
                    <p>` + "Totale : €" + total.toFixed(2) +`</p>
                    `;a
                container.appendChild(totalDiv);

            })

                .catch(error => {
                console.error('Errore nel caricamento del carrello:', error);
            });
    }

    function closeCartSidebar() {
        cartSidebar.classList.remove("show");
        cartOverlay.classList.remove("show");
    }

    closeCart.addEventListener("click", function () {
        closeCartSidebar();
    });

    cartOverlay.addEventListener("click", function () {
        closeCartSidebar();
    });

</script>


<script>
    let lastScrollTop = 0;
    const navbar = document.querySelector("nav");

    window.addEventListener("scroll", function () {
        const currentScroll = window.pageYOffset || document.documentElement.scrollTop;

        if (currentScroll > lastScrollTop) {
            // Scroll verso il basso → nascondi navbar
            navbar.classList.add("hidden");
        } else {
            // Scroll verso l'alto → mostra navbar
            navbar.classList.remove("hidden");
        }

        lastScrollTop = currentScroll <= 0 ? 0 : currentScroll; // evita valori negativi
    });
</script>


</body>
</html>

