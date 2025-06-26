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
            </form>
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
    <div class="cart-header">
        <h3>Il tuo Carrello</h3>
        <button id="closeCart" class="close-btn">&times;</button>
    </div>
    <div class="cart-content">
        <p>Il tuo carrello è attualmente vuoto.</p>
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
            .then(response => response.text())
            .then(data => {
                document.querySelector(".cart-content").innerHTML = data;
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

