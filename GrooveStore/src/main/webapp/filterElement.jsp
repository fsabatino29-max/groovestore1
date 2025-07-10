<%@ page import="model.sql.Connessione" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="model.query.QuerySelect" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.SQLException" %><%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 18/06/2025
  Time: 15:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Filter</title>
    <link rel="stylesheet" href="./css/filterElement.css">
</head>
<body>
<%
    Connessione c2 = new Connessione();
    Connection conn2 = c2.connessione();
    QuerySelect qs2 = new QuerySelect(conn2);

    ArrayList<String> generi = qs2.getDistinctAllGenere();
%>
<div class="conteiner">
    <label for="searchInput" class="label-search">Cerca</label>
    <div class="search-box">
    <%-- <form onsubmit="ricerca(searchInput.value); return false;" style="display: contents"> --%>
            <input type="text" id="searchInput" name="searchInput" placeholder="Cerca un cd...">
            <button type="submit">
                <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
                    <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
                    <path d="M416 208c0 45.9-14.9 88.3-40 122.7L502.6 457.4c12.5 12.5 12.5 32.8 0 45.3s-32.8 12.5-45.3 0L330.7 376c-34.4 25.2-76.8 40-122.7 40C93.1 416 0 322.9 0 208S93.1 0 208 0S416 93.1 416 208zM208 352a144 144 0 1 0 0-288 144 144 0 1 0 0 288z"/>
                </svg>
            </button>
        <%--</form> --%>
    </div>
    <hr class="solid">
    <label for="gender" class="label-gender">Genere</label>
    <div class="gender">
        <% for(String s : generi){

        %>
        <input type="checkbox" class="checkgender" name="genere" id="<%=s%>" value="<%=s%>" onchange="onlyOne(this)">
        <label for="<%=s%>" style="color: #4C2C1E; font-size: 18px; vertical-align: text-bottom"><%=s%></label>
        <br>
        <%
            }
        %>
        <%
            int maxPrice = 0;
            try {
                maxPrice = qs2.getMaxPrice();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }%>
        </div>
        <hr class="solid">
        <label for="price" class="label-price">Prezzo: <span id="priceValue"><%=(maxPrice/2)+1%></span>€</label>
        <div class="price">
            <input type="range" id="price" name="price" class="range-price" min="0" max="<%=maxPrice+1%>" oninput="updatePrice(this.value)">
            <br>
        </div>
    </div>
<script>
    function updatePrice(value) {
        document.getElementById('priceValue').textContent = value;
    }
</script>

<script>
    function onlyOne(checkbox) {
        const checkboxes = document.getElementsByName('genere');
        checkboxes.forEach(cb => {
            if (cb !== checkbox) cb.checked = false;
        });
    }
</script>
</body>
</html>
