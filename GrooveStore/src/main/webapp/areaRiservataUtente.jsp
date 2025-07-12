<%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 16/06/2025
  Time: 17:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.bean.Utente" %>
<%@ page import="model.bean.Ordini" %>
<%@ page import="java.util.List" %>
<%@ page import="model.query.QuerySelect" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="model.sql.Connessione" %>


<%
    Utente utente = (Utente) session.getAttribute("utente");

    String view = request.getParameter("view");
    if(view == null) view = "dati";

    String msg   = (String) request.getAttribute("message");
    String type  = (String) request.getAttribute("type");  // "success" | "fail"

    Connessione c = new Connessione();
    Connection conn = c.connessione();
    QuerySelect qs = new QuerySelect(conn);

    ArrayList<Ordini> ordini = qs.getOrdiniByUtente(utente.getId());

%>
<%
    if ("logout".equals(request.getParameter("action"))) {
        session.invalidate();
        response.sendRedirect("index.jsp"); // o "login.jsp"
        return;
    }
%>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Area Riservata</title>
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/areaRiservataUtente.css">
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="container rounded bg-white mt-5 mb-5">
    <div class="row">
        <!-- Sidebar sinistra -->
        <div class="col-md-3 border-end text-center p-4">
            <img class="rounded-circle mb-3" width="80" src="images/logo_GrooveStore.png" alt="Logo">
            <h5 class="fw-bold"><%= utente.getNome() %> <%= utente.getCognome() %></h5>
            <p class="text-muted"><%= utente.getEmail() %></p>

            <div class="menu-vertical mt-4">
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


        <!-- Colonna centrale -->
        <div class="col-md-5 border-end">
            <div class="p-4">
                <% if ("ordini".equals(view)) { %>
                <h4 class="mb-4">I tuoi ordini</h4>
                <% if (ordini != null && !ordini.isEmpty()) {
                    int numeroOrdine = 0;
                    for (Ordini ordine : ordini) {
                        numeroOrdine++;%>
                <div class="card mb-2">
                    <div class="card-body p-2">
                        <p class="mb-1"><strong>Ordine #<%= numeroOrdine %></strong></p>
                        <p class="mb-1 small">Data: <%= ordine.getDataOrdine() %></p>
                        <p class="mb-1 small">Totale: €<%= ordine.getTotale() %></p>
                    </div>
                </div>
                <% }
                } else { %>
                <p class="text-muted">Nessun ordine trovato.</p>
                <% } %>

                <% } else { %>
                <h4 class="mb-4">Dati Personali</h4>

                <% if (msg != null) {
                    String alert = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alert %> alert-dismissible fade show" role="alert">
                    <%= msg %>
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
                <% } %>

                <form action="areaRiservata-modifica-servlet" method="post">
                    <div class="row mb-3">
                        <div class="col-md-6">
                            <label class="form-label small">Nome</label>
                            <input type="text" class="form-control" name="nome" value="<%= utente.getNome() %>">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label small">Cognome</label>
                            <input type="text" class="form-control" name="cognome" value="<%= utente.getCognome() %>">
                        </div>
                    </div>

                    <div class="mb-3">
                        <label class="form-label small">Data di nascita</label>
                        <input type="date" class="form-control" name="data_nascita" value="<%= utente.getData_nascita() %>">
                    </div>

                    <div class="mb-3">
                        <label class="form-label small">Cellulare</label>
                        <input type="text" class="form-control" name="telefono" value="<%= utente.getTelefono() %>">
                    </div>

                    <div class="mb-3">
                        <label class="form-label small">Indirizzo</label>
                        <input type="text" class="form-control" name="via" value="<%= utente.getVia() %>">
                    </div>

                    <div class="mb-3">
                        <label class="form-label small">CAP</label>
                        <input type="text" class="form-control" name="cap" value="<%= utente.getCap() %>">
                    </div>

                    <div class="mb-3">
                        <label class="form-label small">Provincia</label>
                        <input type="text" class="form-control" name="provincia" value="<%= utente.getProvincia() %>">
                    </div>

                    <div class="mb-3">
                        <label class="form-label small">Città</label>
                        <input type="text" class="form-control" name="citta" value="<%= utente.getCitta() %>">
                    </div>

                    <div class="mb-3">
                        <label class="form-label small">Email</label>
                        <input type="email" class="form-control" name="email" value="<%= utente.getEmail() %>" readonly>
                    </div>

                    <div class="text-center mt-4">
                        <button type="submit" class="btn profile-button">Salva Dati</button>
                    </div>
                </form>
                <% } %>
            </div>
        </div>

        <div class="col-md-4">
            <div class="p-4 d-flex flex-column justify-content-between h-100">

            </div>
        </div>

    </div>
</div>
<%@ include file="footer.jsp" %>

</body>
</html>




