<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="./css/login.css">
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>

<form>
    <div class="logo">
        <a href="index.jsp">
            <img src="images/logo_GrooveStore.png" width="200" height="115">
        </a>
    </div>

    <label for="username">Username</label>
    <input type="text" placeholder="Inserire l'email" id="username" required>

    <label for="password">Password</label>
    <input type="password" placeholder="Inserire la password" id="password" required>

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
