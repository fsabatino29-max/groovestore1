<%--
  Created by IntelliJ IDEA.
  User: Luis
  Date: 19/06/2025
  Time: 16:56
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.bean.Artisti" %>
<%
    Artisti artista = (Artisti) request.getAttribute("artista");
%>

<div class="artist-card" data-name="<%= artista.getNome().toLowerCase() %>">
    <div class="tilt">
        <div class="img"><a href="visualizzaArtisti.jsp?id_artista=<%=artista.getId()%>">
            <img src="<%= artista.getImmagine1() %>" alt="<%= artista.getNome() %>"></a>
        </div>
    </div>
    <div class="info">
        <div class="cat">Genere: <%= artista.getGenere() %></div>
        <h2 class="title"><%= artista.getNome() %></h2>
    </div>
</div>



