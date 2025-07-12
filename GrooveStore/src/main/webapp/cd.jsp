<%@ page import="model.bean.CardHome" %>
<%@ page import="model.sql.Connessione" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="model.query.QuerySelect" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.SQLException" %>
<%@ page import="model.bean.CardCd" %>
<%@ page import="model.bean.Selezionare1" %>
<%@ page import="model.bean.Utente" %><%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 18/06/2025
  Time: 15:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Cd</title>
    <link rel="stylesheet" href="./css/cd.css">
    <link rel="stylesheet" href="./css/cardCd.css">
</head>
<body style="background-color: white">
<%@include file="navbar.jsp" %>
<div class="row">
    <div class="column1">
        <%@include file="filterElement.jsp" %>
    </div>
    <div class="column2">
        <div style="margin-left: 20px">
            <h1>Scopri i CD</h1>
            <p>Esplora la nostra collezione dei migliori CD</p>
            <hr class="a">
            <div id="hidden"></div>
        </div>
        <div class="cards" id="cards" style="display: ruby">
            <%
                Connessione c = new Connessione();
                Connection conn = c.connessione();
                QuerySelect qs = new QuerySelect(conn);

                //Riprendiamo i valori del database
                ArrayList<CardCd> cards = new ArrayList<>();
                try {
                    cards = qs.getCdArtista();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                for (CardCd cardCd : cards) {
                    request.setAttribute("card", cardCd);
            %>
            <jsp:include page="cardCd.jsp"/>
            <% } %>
        </div>
    </div>
</div>

<%
    if (session.getAttribute("utente") == null && session.getAttribute("admin") == null) {
%>
<script src="js/ricerca1.js"></script>
<script src="js/genderFilterCd.js"></script>
<script src="js/priceFilterCd.js"></script>
<%
} else if(session.getAttribute("utente") != null && session.getAttribute("admin") == null){
%>
<script src="js/ricerca2.js"></script>
<script src="js/genderFilterCd2.js"></script>
<script src="js/priceFilterCd2.js"></script>
<%
    }else if(session.getAttribute("utente") == null && session.getAttribute("admin") != null){

%>
<script src="js/admin/ricercaCdAdmin.js"></script>
<script src="js/admin/genderFilterCdAdmin.js"></script>
<script src="js/admin/priceFilterCdAdmin.js"></script>
<%
    }
%>
<%@include file="footer.jsp"%>
</body>
</html>
