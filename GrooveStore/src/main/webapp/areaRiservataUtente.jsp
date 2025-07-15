<%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 16/06/2025
  Time: 17:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.query.QuerySelect" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="model.sql.Connessione" %>
<%@ page import="model.bean.*" %>

<%
    Utente utente = (Utente) session.getAttribute("utente");

    String view = request.getParameter("view");
    if(view == null) view = "dati";

    String msg   = (String) request.getAttribute("message");
    String type  = (String) request.getAttribute("type");

    Connessione c = new Connessione();
    Connection conn = c.connessione();
    QuerySelect qs = new QuerySelect(conn);

    ArrayList<Ordini> ordini = qs.getOrdiniByUtente(utente.getId());
%>
<%
    if ("logout".equals(request.getParameter("action"))) {
        session.invalidate();
        response.sendRedirect("index.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Area Riservata</title>
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="css/areaRiservataUtente.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="container">
    <div class="row">
        <!-- Sidebar -->
        <div class="sidebar">
            <img class="user-img" src="images/logo_GrooveStore.png" alt="Logo">
            <h5><%= utente.getNome() %> <%= utente.getCognome() %></h5>
            <p class="email"><%= utente.getEmail() %></p>

            <div class="menu-vertical">
                <ul class="menu-list">
                    <li class="<% if ("dati".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataUtente.jsp?view=dati">Dati Personali</a>
                    </li>
                    <li class="<% if ("ordini".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataUtente.jsp?view=ordini">Ordini Effettuati</a>
                    </li>
                    <li class="logout">
                        <a href="areaRiservataUtente.jsp?action=logout">Logout</a>
                    </li>
                </ul>
            </div>
        </div>

        <!-- Contenuto centrale -->
        <div class="content">
            <div class="inner-content">
                <% if ("ordini".equals(view)) { %>
                <h4>I tuoi ordini</h4>
                <% if (ordini != null && !ordini.isEmpty()) {
                    int numeroOrdine = 0;
                    for (Ordini ordine : ordini) {
                        numeroOrdine++;
                %>
                <div class="card">
                    <p><strong>Ordine #<%= numeroOrdine %></strong></p>
                    <p>Data: <%= ordine.getDataOrdine() %></p>
                    <p>Totale: €<%= ordine.getTotale() %></p>
                    <hr>
                    <%
                        ArrayList<CarrelloContenereProdotti> ccp = qs.getAllArchivio();

                        for (int i = 0; i < ccp.size(); i++) {
                            if(ccp.get(i).getIdUtente() == utente.getId() && ccp.get(i).getCodiceOrdine() == ordine.getCodiceOrdine()){
                                if(ccp.get(i).getTipo().equals("idCd")){
                                    Cd cd = qs.getCdById(ccp.get(i).getIdProdotto());
                    %>
                    <div class="carrello-box">
                        <img src="<%=cd.getImmagine1()%>" alt="immagine" class="carrello-img" />
                    <div class="carrello-info">
                        <strong><%=ccp.get(i).getNomeProdotto()%></strong><br>
                        <small>Quantità: <%=ccp.get(i).getQtaProdotto()%> </small><br>
                        <small>€<%=ccp.get(i).getPrezzoProdotto()%></small>
                    </div>
                </div>
                    <%
                                }else if(ccp.get(i).getTipo().equals("idVinile")){
                                    Vinile vin = qs.getVinileById(ccp.get(i).getIdProdotto());
                    %>
                    <div class="carrello-box">
                        <img src="<%=vin.getImmagine1()%>" alt="immagine" class="carrello-img" />
                        <div class="carrello-info">
                            <strong><%=ccp.get(i).getNomeProdotto()%></strong><br>
                            <small>Quantità: <%=ccp.get(i).getQtaProdotto()%> </small><br>
                            <small>€<%=ccp.get(i).getPrezzoProdotto()%></small>
                        </div>
                    </div>
                    <%
                                }else if(ccp.get(i).getTipo().equals("idAccessorio")){
                                    Accessorio acc = qs.getAccessorioById(ccp.get(i).getIdProdotto());
                    %>
                    <div class="carrello-box">
                        <img src="<%=acc.getImmagine1()%>" alt="immagine" class="carrello-img" />
                        <div class="carrello-info">
                            <strong><%=ccp.get(i).getNomeProdotto()%></strong><br>
                            <small>Quantità: <%=ccp.get(i).getQtaProdotto()%> </small><br>
                            <small>€<%=ccp.get(i).getPrezzoProdotto()%></small>
                        </div>
                    </div>
                    <%
                                }
                            }
                        }
                    %>
                </div>
                <% } } else { %>
                <p class="text-muted">Nessun ordine trovato.</p>
                <% } %>

                <% } else { %>
                <h4>Dati Personali</h4>
                <% if (msg != null) {
                    String alertClass = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alertClass %>">
                    <%= msg %>
                </div>
                <% } %>

                <form action="areaRiservata-modifica-servlet" method="post">
                    <div class="form-row">
                        <div class="form-group">
                            <label>Nome</label>
                            <input type="text" name="nome" value="<%= utente.getNome() %>">
                        </div>
                        <div class="form-group">
                            <label>Cognome</label>
                            <input type="text" name="cognome" value="<%= utente.getCognome() %>">
                        </div>
                    </div>

                    <div class="form-group">
                        <label>Data di nascita</label>
                        <input type="date" name="data_nascita" value="<%= utente.getData_nascita() %>">
                    </div>

                    <div class="form-group">
                        <label>Cellulare</label>
                        <input type="text" name="telefono" value="<%= utente.getTelefono() %>">
                    </div>

                    <div class="form-group">
                        <label>Indirizzo</label>
                        <input type="text" name="via" value="<%= utente.getVia() %>">
                    </div>

                    <div class="form-group">
                        <label>CAP</label>
                        <input type="text" name="cap" value="<%= utente.getCap() %>">
                    </div>

                    <div class="form-group">
                        <label>Provincia</label>
                        <input type="text" name="provincia" value="<%= utente.getProvincia() %>">
                    </div>

                    <div class="form-group">
                        <label>Città</label>
                        <input type="text" name="citta" value="<%= utente.getCitta() %>">
                    </div>

                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email" value="<%= utente.getEmail() %>" readonly>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="profile-button">Salva Dati</button>
                    </div>
                </form>
                <% } %>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>