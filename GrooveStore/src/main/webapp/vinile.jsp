<%@ page import="model.bean.CardVinile" %><%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 08/07/2025
  Time: 05:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Vinile</title>
    <link rel="stylesheet" href="./css/cd.css">
    <link rel="stylesheet" href="./css/cardCd.css">
  </head>
  <body style="background-color: white">
  <%@include file="navbar.jsp" %>
  <div class="row">
    <div class="column1">
      <%@include file="filterElementVinile.jsp" %>
    </div>
    <div class="column2">
      <div style="margin-left: 20px">
        <h1>Scopri i Vinili</h1>
        <p>Esplora la nostra collezione dei migliori Vinili</p>
        <hr class="a">
        <div id="hidden"></div>
      </div>
      <div class="cards" id="cards" style="display: ruby">
        <%
          Connessione c = new Connessione();
          Connection conn = c.connessione();
          QuerySelect qs = new QuerySelect(conn);

          //Riprendiamo i valori del database
          ArrayList<CardVinile> cards = new ArrayList<>();
          try {
            cards = qs.getVinileArtista();
          } catch (SQLException e) {
            throw new RuntimeException(e);
          }

          for (CardVinile cardVinile : cards) {
            request.setAttribute("cardVinile", cardVinile);
        %>
        <jsp:include page="cardVinile.jsp"/>
        <% } %>
      </div>
    </div>
  </div>


  <%
    if (session.getAttribute("utente") == null && session.getAttribute("admin") == null) {
  %>
  <script src="js/ricerca1Vinile.js"></script>
  <script src="js/genderFilterVinile.js"></script>
  <script src="js/priceFilterVinile.js"></script>
  <%
  } else if(session.getAttribute("utente") != null && session.getAttribute("admin") == null){
  %>
  <script src="js/ricerca2Vinile.js"></script>
  <script src="js/genderFilterVinile2.js"></script>
  <script src="js/priceFilterVinile2.js"></script>
  <%
    } else if (session.getAttribute("utente") == null && session.getAttribute("admin") != null){
  %>
  <script src="js/admin/ricercaVinileAdmin.js"></script>
  <script src="js/admin/genderFilterVinileAdmin.js"></script>
  <script src="js/admin/priceFilterVinileAdmin.js"></script>
  <%
    }
  %>

<%@include file="footer.jsp"%>
</body>
</html>
