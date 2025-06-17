<%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 28/05/2025
  Time: 11:37
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Registrer</title>
    <link rel="stylesheet" href="./css/registrer.css">
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>
<div class="form">
    <form action="register-servlet" method="post">
        <div class="logo">
            <a href="index.jsp">
                <img src="images/logo_GrooveStore.png" width="200" height="115">
            </a>
        </div>

        <div class="row">
            <div class="column">
                <label for="nome">Nome</label>
                <input type="text" placeholder="Inserire il nome" id="nome" name="nome" required>
                <br>
                <label for="compleanno">Data di nascuta</label>
                <input type="date" id="compleanno" name="compleanno" required>
                <br>
                <label for="citta">Città</label>
                <input type="text" placeholder="Inserire città di residenza" id="citta" name="citta" required>
                <br>
                <label for="cap">CAP</label>
                <input type="text" placeholder="Inserire il CAP" id="cap" name="cap" required>
                <br>
                <label for="email">E-Mail</label>
                <input type="email" placeholder="Inserisci l'email" id="email" name="email" required>
            </div>
            <div class="divider"></div>
            <div class="column">
                <label for="cognome">Cognome</label>
                <input type="text" placeholder="Inserire il cognome" id="cognome" name="cognome" required>
                <br>
                <label for="telefono">Telefono</label>
                <input type="text" placeholder="Inserire il numero di telefono" id="telefono" name="telefono" required>
                <br>
                <label for="via">Via</label>
                <input type="text" placeholder="Inserire la via" id="via" name="via" required>
                <br>
                <label for="provincia">Provincia</label>
                <input type="text" placeholder="Inserire la provincia" id="provincia" name="provincia" required>
                <br>
                <label for="password">Password</label>
                <input type="password" placeholder="Inserire la password" id="password" name="password"
                       pattern="^(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&\-_])[A-Za-z\d@$!%*?&\-_]{8,}$"
                       title="La password deve essere di almeno 8 caratteri e deve contenere almeno un carattere maiuscolo, un numero e un carattere speciale"
                       required>
            </div>
        </div>

        <button type="submit">Registrati</button>
    </form>
</div>

</body>
</html>
