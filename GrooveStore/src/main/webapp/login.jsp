<%@ page import="java.io.Console" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="./css/login.css">
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>

<%
    String popupMessage = (String) request.getAttribute("message");
    System.out.println(popupMessage);
    if (popupMessage != null) {
        if (request.getAttribute("type").equals("fail")) {
%>
<div class="popup fail" id="popup fail">
    <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
        <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
        <path d="M256 512A256 256 0 1 0 256 0a256 256 0 1 0 0 512zm0-384c13.3 0 24 10.7 24 24l0 112c0 13.3-10.7 24-24 24s-24-10.7-24-24l0-112c0-13.3 10.7-24 24-24zM224 352a32 32 0 1 1 64 0 32 32 0 1 1 -64 0z"/>
    </svg>
    <%= popupMessage %>
</div>

<script>
    const popup = document.getElementById("popup fail");
    setTimeout(() => {
        popup.style.opacity = '0';
        setTimeout(() => popup.remove(), 500); // Rimuove il popup dopo la dissolvenza
    }, 3000);
</script>

<%
} else if (request.getAttribute("type").equals("wrong")) {
%>
<div class="popup wrong" id="popup wrong">
    <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
        <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
        <path d="M256 512A256 256 0 1 0 256 0a256 256 0 1 0 0 512zM175 175c9.4-9.4 24.6-9.4 33.9 0l47 47 47-47c9.4-9.4 24.6-9.4 33.9 0s9.4 24.6 0 33.9l-47 47 47 47c9.4 9.4 9.4 24.6 0 33.9s-24.6 9.4-33.9 0l-47-47-47 47c-9.4 9.4-24.6 9.4-33.9 0s-9.4-24.6 0-33.9l47-47-47-47c-9.4-9.4-9.4-24.6 0-33.9z"/>
    </svg>
    <%= popupMessage %>
</div>

<script>
    const popup = document.getElementById("popup wrong");
    setTimeout(() => {
        popup.style.opacity = '0';
        setTimeout(() => popup.remove(), 500); // Rimuove il popup dopo la dissolvenza
    }, 3000);
</script>

<% }
}
%>



<form action="login-servlet" method="post">
    <div class="logo">
        <a href="index.jsp">
            <img src="images/logo_GrooveStore.png" width="200" height="115">
        </a>
    </div>

    <label for="username">Username</label>
    <input type="text" placeholder="Inserire l'email" id="username" name="username" required>

    <label for="password">Password</label>
    <input type="password" placeholder="Inserire la password" id="password" name="password" required>

    <button type="submit">Log In</button>

    <div class="divider">
        <hr class="solid">
    </div>

    <div class="register">
        <div class="column">
            <label>Non hai un account?</label>
        </div>
        <div class="column">
            <button type="button" class="register-btn" onclick="window.location.href='registrer.jsp'">Registrati
            </button>
        </div>
    </div>
</form>

</body>
</html>
