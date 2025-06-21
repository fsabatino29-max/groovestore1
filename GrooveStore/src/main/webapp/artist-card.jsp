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
    <div class="badge">
        <button class="btn1">
            <svg class="heart" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
                <path d="M225.8 468.2l-2.5-2.3L48.1 303.2C17.4 274.7 0 234.7 0 192.8l0-3.3c0-70.4 50-130.8 119.2-144C158.6 37.9 198.9 47 231 69.6c9 6.4 17.4 13.8 25 22.3c4.2-4.8 8.7-9.2 13.5-13.3c3.7-3.2 7.5-6.2 11.5-9C313.1 47 353.4 37.9 392.8 45.4C462 58.6 512 119.1 512 189.5l0 3.3c0 41.9-17.4 81.9-48.1 110.4L288.7 465.9l-2.5 2.3c-8.2 7.6-19 11.9-30.2 11.9s-22-4.2-30.2-11.9z"/>
            </svg>
        </button>
    </div>
    <div class="tilt">
        <div class="img">
            <img src="<%= artista.getImmagine1() %>" alt="<%= artista.getNome() %>">
        </div>
    </div>
    <div class="info">
        <div class="cat">Genere: <%= artista.getGenere() %></div>
        <h2 class="title"><%= artista.getNome() %></h2>
<%--<p class="desc"><%= artista.getDescrizione() %></p>
    <div class="meta">
        <div class="stock">In attività</div>
    </div>--%>
    </div>
</div>



