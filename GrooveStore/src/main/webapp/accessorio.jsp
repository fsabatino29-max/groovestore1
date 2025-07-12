<%@ page import="java.util.ArrayList" %>
<%@ page import="model.bean.Accessorio" %><%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 10/07/2025
  Time: 10:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Accessorio</title>
    <link rel="stylesheet" href="./css/cd.css">
    <link rel="stylesheet" href="./css/cardAccessorio.css">
</head>
<body style="background-color: white">
<%@include file="navbar.jsp" %>
<div class="row">
    <div class="column1">
        <%@include file="filterElementAccessorio.jsp" %>
    </div>
    <div class="column2">
        <div style="margin-left: 20px">
            <h1>Scopri gli Accessori</h1>
            <p>Esplora la nostra collezione dei migliori Accessori</p>
            <hr class="a">
            <div id="hidden"></div>
        </div>
        <div class="cards" id="cards" style="display: ruby">
            <%
                Connessione c = new Connessione();
                Connection conn = c.connessione();
                QuerySelect qs = new QuerySelect(conn);

                //Riprendiamo i valori del database
                ArrayList<Accessorio> cards = new ArrayList<>();
                try {
                    cards = qs.getAllAccessorio();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                for (Accessorio accessorio : cards) {
                    request.setAttribute("accessorio", accessorio);
            %>
            <jsp:include page="cardAccessorio.jsp"/>
            <% } %>
        </div>
    </div>
</div>


<%
    if (session.getAttribute("utente") == null && session.getAttribute("admin") == null) {
%>
<script src="./js/ricerca1Accessorio.js"></script>
<script src="./js/priceFilterAccessorio.js"></script>
<%
} else if(session.getAttribute("utente") != null && session.getAttribute("admin") == null){
%>
<script src="./js/ricerca2Accessorio.js"></script>
<script src="./js/priceFilterAccessorio2.js"></script>
<%
    }else{
%>
<script src="js/admin/ricercaAccessorioAdmin.js"></script>
<script src="js/admin/priceFilterAccessorioAdmin.js"></script>
<%
    }
%>

<%@include file="footer.jsp"%>
</body>
</html>
