<%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 23/06/2025
  Time: 18:53
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Artista</title>
    <link rel="stylesheet" href="css/artist-card.css">
  </head>
  <body>
  <%@ page contentType="text/html;charset=UTF-8" language="java" %>
  <%@ page import="model.bean.Artisti" %>
  <%
    Artisti artista = (Artisti) request.getAttribute("artista");
  %>

  <div class="artist-card" data-name="<%= artista.getNome().toLowerCase() %>">
    <div class="tilt">
      <div class="img"><a href="visualizzaArtisti.jsp?id_artista=<%=artista.getId()%>">
        <img src="<%= artista.getImmagine1() %>" alt="artista"></a>
      </div>
    </div>
    <div class="info">
      <div class="cat">Genere: <%= artista.getGenere() %></div>
      <h2 class="title"><%= artista.getNome() %></h2>
    </div>
  </div>
  </body>
</html>
