<%@ page import="model.bean.Utente" %>
<%@ page import="model.sql.Connessione" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="model.query.QuerySelect" %>
<%@ page import="model.bean.Artisti" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.SQLException" %>
<%@ page import="model.bean.Ordini" %><%--
  Created by IntelliJ IDEA.
  User: casor
  Date: 16/06/2025
  Time: 17:44
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Area Riservata Admin</title>
    <link rel="stylesheet" href="./css/areaRiservataAdmin.css">
</head>
<body>
<%@ include file="navbar.jsp" %>
<%
    Utente admin = (Utente) session.getAttribute("admin");

    String view = request.getParameter("view");
    if(view == null) view = "InserimentoArtista";

    String msg   = (String) request.getAttribute("message");
    String type  = (String) request.getAttribute("type");  // "success" | "fail"

    Connessione c = new Connessione();
    Connection conn = c.connessione();
    QuerySelect qs = new QuerySelect(conn);

%>
<%
    if ("logout".equals(request.getParameter("action"))) {
        session.invalidate();
        response.sendRedirect("index.jsp"); // o "login.jsp"
        return;
    }
%>
<div class="container">
    <div class="row">
        <!-- Sidebar -->
        <div class="sidebar">
            <img class="user-img" src="images/logo_GrooveStore.png" alt="Logo">
            <h5>Admin</h5>
            <p></p>

            <div class="menu-vertical">
                <ul class="menu-list">
                    <li class="<% if ("InserimentoArtista".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataAdmin.jsp?view=InserimentoArtista">Inserimento nuovo Artista</a>
                    </li>
                    <li class="<% if ("ModificaArtista".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataAdmin.jsp?view=ModificaArtista">Modifica Artista</a>
                    </li>
                    <li class="<% if ("EliminaArtista".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataAdmin.jsp?view=EliminaArtista">Elimina Artista</a>
                    </li>
                    <li class="<% if ("InserimentoCd".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataAdmin.jsp?view=InserimentoCd">Inserimento nuovo Cd</a>
                    </li>
                    <li class="<% if ("InserimentoVinile".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataAdmin.jsp?view=InserimentoVinile">Inserimento nuovo Vinile</a>
                    </li>
                    <li class="<% if ("InserimentoAccessorio".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataAdmin.jsp?view=InserimentoAccessorio">Inserimento nuovo Accessorio</a>
                    </li>
                    <li class="<% if ("ModificaOrdine".equals(view)) { %>active<% } %>">
                        <a href="areaRiservataAdmin.jsp?view=ModificaOrdine">Modifica Ordine</a>
                    </li>
                    <li class="logout">
                        <a href="areaRiservataAdmin.jsp?action=logout">Logout</a>
                    </li>
                </ul>
            </div>
        </div>

        <div class="content">
            <div class="inner-content">
                <%if ("InserimentoArtista".equals(view)) { %>
                <h4>Inserisci nuovo Artista</h4>

                <% if (msg != null) {
                     String alertClass = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alertClass %>">
                    <%= msg %>
                </div>
                <% } %>

                    <form action="inserimento-nuovo-artista-servlet" method="post">
                        <div class="form-group">
                            <label>Nome</label>
                            <input type="text" name="nome" placeholder="Inserisci il nome dell'artista" required>
                        </div>

                        <div class="form-group">
                            <label>Nazionalità</label>
                            <input type="text" name="nazionalita" placeholder="Inserisci la nazionalita dell'artista" required>
                        </div>

                        <div class="form-group">
                            <label>Genere</label>
                            <input type="text" name="genere" placeholder="Inserisci il genere dell'artista" required>
                        </div>

                        <div class="form-row">
                            <div class="form-group">
                                <label>Giorno</label>
                                <input type="text" name="giorno" placeholder="Inserisci il giorno di nascita" required>
                            </div>

                            <div class="form-group">
                                <label>Mese</label>
                                <input type="text" name="mese" placeholder="Inserisci il mese di nascita" required>
                            </div>

                            <div class="form-group">
                                <label>Anno</label>
                                <input type="text" name="anno" placeholder="Inserisci l'anno di nascita" required>
                            </div>
                        </div>

                        <div class="form-group">
                            <label>Descrizione</label>
                            <input type="text" name="descrizione" placeholder="Inserisci la descrizione dell'artista" required>
                        </div>

                        <div class="form-group">
                            <label>Immagine Profilo</label>
                            <input type="text" name="img1" placeholder="Inserisci l'immagine di profilo dell'artista" required>
                        </div>

                        <div class="form-group">
                            <label>Immagine Copertina</label>
                            <input type="text" name="img2" placeholder="Inserisci l'immagine di copertina dell'artista" required>
                        </div>

                        <div class="form-actions">
                            <button type="submit" class="profile-button">Insersci Artista</button>
                        </div>
                    </form>
                <%
                    } else if(("ModificaArtista".equals(view))){

                %><h4>Modifica Artista</h4>

                <% if (msg != null) {
                    String alertClass = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alertClass %>">
                    <%= msg %>
                </div>
                <%
                    }
                %>
                <div class="form-group">
                <label>Seleziona l'artista</label>
                <select name="artisti" id="artisti">
                    <option value=""></option>
                <%
                    ArrayList<Artisti> artisti = new ArrayList<>();
                    try {
                        artisti = qs.getAllArtisti();
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }

                    for(int i = 0; i < artisti.size(); i++) {
                %>
                    <option value="<%=artisti.get(i).getNome()%>"><%=artisti.get(i).getNome()%></option>
                <%
                    }
                %>
                </select>
                </div>
                <form action="update-artista" method="post">
                    <input type="hidden" id="idArtista" name="idArtista">
                    <div class="form-group">
                        <label>Nome</label>
                        <input type="text" name="nome" id="nome" required>
                    </div>

                    <div class="form-group">
                        <label>Nazionalità</label>
                        <input type="text" name="nazionalita" id="nazionalita" required>
                    </div>

                    <div class="form-group">
                        <label>Genere</label>
                        <input type="text" name="genere" id="genere" required>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label>Giorno</label>
                            <input type="text" name="giorno" id="giorno" required>
                        </div>

                        <div class="form-group">
                            <label>Mese</label>
                            <input type="text" name="mese" id="mese" required>
                        </div>

                        <div class="form-group">
                            <label>Anno</label>
                            <input type="text" name="anno" id="anno" required>
                        </div>
                    </div>

                    <div class="form-group">
                        <label>Descrizione</label>
                        <input type="text" name="descrizione" id="descrizione" required>
                    </div>

                    <div class="form-group">
                        <label>Immagine Profilo</label>
                        <input type="text" name="img1" id="img1" required>
                    </div>

                    <div class="form-group">
                        <label>Immagine Copertina</label>
                        <input type="text" name="img2" id="img2" required>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="profile-button">Modifica Artista</button>
                    </div>
                </form>

                <%
                    } else if("EliminaArtista".equals(view)) {

                %><h4>Elimina Artista</h4>

                <% if (msg != null) {
                    String alertClass = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alertClass %>">
                    <%= msg %>
                </div>
                <%
                    }
                %>

                <form action="delete-artista" method="post">
                    <div class="form-group">
                <label>Seleziona l'artista</label>
                <select name="artisti" id="artisti">
                    <option value=""></option>
                    <%
                        ArrayList<Artisti> artisti = new ArrayList<>();
                        try {
                            artisti = qs.getAllArtisti();
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        }

                        for(int i = 0; i < artisti.size(); i++) {
                    %>
                    <option value="<%=artisti.get(i).getId()%>"><%=artisti.get(i).getNome()%></option>
                    <%
                        }
                    %>
                </select>
                    </div>
                    <div class="form-actions">
                        <button type="submit" class="profile-button">Elimina Artista</button>
                    </div>
                </form>
                <%
                    }else if("InserimentoCd".equals(view)){
                %><h4>Inserimento Cd</h4>

                <% if (msg != null) {
                    String alertClass = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alertClass %>">
                    <%= msg %>
                </div>
                <%
                    }
                %>
                <form action="inserimento-nuovo-cd-servlet" method="post">
                    <div class="form-group">
                        <label>Nome</label>
                        <input type="text" name="nome" placeholder="Inserisci il nome del cd" required>
                    </div>

                    <div class="form-group">
                        <label>Genere</label>
                        <input type="text" name="genere" placeholder="Inserisci il genere del cd" required>
                    </div>

                    <div class="form-group">
                        <label>Prezzo</label>
                        <input type="text" name="prezzo" placeholder="Inserisci il prezzo del cd" required>
                    </div>

                    <div class="form-group">
                        <label>Quantità</label>
                        <input type="text" name="quantita" placeholder="Inserisci la quantita del cd" required>
                    </div>

                    <div class="form-group">
                        <label>Immagine 1</label>
                        <input type="text" name="img1" placeholder="Inserisci l'immagine 1 del cd" required>
                    </div>

                    <div class="form-group">
                        <label>Immagine 2</label>
                        <input type="text" name="img2" placeholder="Inserisci l'immagine 2 del cd">
                    </div>
                <div class="form-group">
                <label>Seleziona l'artista che ha prodotto il cd</label>
                <select name="artisti" id="artisti" required>
                    <option value=""></option>
                        <%
                    ArrayList<Artisti> artisti = new ArrayList<>();
                    try {
                        artisti = qs.getAllArtisti();
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }

                    for(int i = 0; i < artisti.size(); i++) {
                %>
                    <option value="<%=artisti.get(i).getId()%>"><%=artisti.get(i).getNome()%></option>
                <%
                    }
                %>
                </select>
                </div>
                    <div class="form-actions">
                        <button type="submit" class="profile-button">Inserisci Cd</button>
                    </div>
                </form>
                <%
                    }else if("InserimentoVinile".equals(view)){
                %><h4>Inserimento Vinile</h4>

                <% if (msg != null) {
                    String alertClass = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alertClass %>">
                    <%= msg %>
                </div>
                <%
                    }
                %>
                <form action="inserimento-nuovo-vinile-servlet" method="post">
                    <div class="form-group">
                        <label>Nome</label>
                        <input type="text" name="nome" placeholder="Inserisci il nome del vinile" required>
                    </div>

                    <div class="form-group">
                        <label>Genere</label>
                        <input type="text" name="genere" placeholder="Inserisci il genere del vinile" required>
                    </div>

                    <div class="form-group">
                        <label>Prezzo</label>
                        <input type="text" name="prezzo" placeholder="Inserisci il prezzo del vinile" required>
                    </div>

                    <div class="form-group">
                        <label>Quantità</label>
                        <input type="text" name="quantita" placeholder="Inserisci la quantita del vinile" required>
                    </div>

                    <div class="form-group">
                        <label>Immagine</label>
                        <input type="text" name="img1" placeholder="Inserisci l'immagine del vinile" required>
                    </div>

                    <div class="form-group">
                        <label>Seleziona l'artista che ha prodotto il vinile</label>
                        <select name="artisti" id="artisti" required>
                            <option value=""></option>
                            <%
                                ArrayList<Artisti> artisti = new ArrayList<>();
                                try {
                                    artisti = qs.getAllArtisti();
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);
                                }

                                for(int i = 0; i < artisti.size(); i++) {
                            %>
                            <option value="<%=artisti.get(i).getId()%>"><%=artisti.get(i).getNome()%></option>
                            <%
                                }
                            %>
                        </select>
                    </div>
                    <div class="form-actions">
                        <button type="submit" class="profile-button">Inserisci Vinile</button>
                    </div>
                </form>
                <%
                    }else if("InserimentoAccessorio".equals(view)){
                %><h4>Inserimento Accessorio</h4>

                <% if (msg != null) {
                    String alertClass = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alertClass %>">
                    <%= msg %>
                </div>
                <%
                    }
                %>
                <form action="inserimento-nuovo-accessorio-servlet" method="post">
                    <div class="form-group">
                        <label>Nome</label>
                        <input type="text" name="nome" placeholder="Inserisci il nome dell'accessorio" required>
                    </div>

                    <div class="form-group">
                        <label>Prezzo</label>
                        <input type="text" name="prezzo" placeholder="Inserisci il prezzo dell'accessorio" required>
                    </div>

                    <div class="form-group">
                        <label>Quantità</label>
                        <input type="text" name="quantita" placeholder="Inserisci la quantita dell'accessorio" required>
                    </div>

                    <div class="form-group">
                        <label>Descrizione</label>
                        <input type="text" name="descrizione" placeholder="Inserisci la descrizione dell'accessorio " required>
                    </div>
                    <div class="form-group">
                        <label>Immagine</label>
                        <input type="text" name="img1" placeholder="Inserisci l'immagine dell'accessorio" required>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="profile-button">Inserisci Accessorio</button>
                    </div>
                </form>
                <%
                    }else if("ModificaOrdine".equals(view)){
                %><h4>Modifica Ordine</h4>

                <% if (msg != null) {
                    String alertClass = "success".equals(type) ? "alert-success" : "alert-danger"; %>
                <div class="alert <%= alertClass %>">
                    <%= msg %>
                </div>
                <%
                    }
                %>
                <div class="form-group">
                    <label>Seleziona l'ordine</label>
                    <select name="ordini" id="ordini">
                        <option value=""></option>
                        <%
                            ArrayList<Ordini> ordinis = new ArrayList<>();
                            try {
                                ordinis = qs.getAllOrdini();
                            } catch (SQLException e) {
                                throw new RuntimeException(e);
                            }

                            for(int i = 0; i < ordinis.size(); i++) {
                        %>
                        <option value="<%=ordinis.get(i).getCodiceOrdine()%>"><%=ordinis.get(i).getCodiceOrdine()%></option>
                        <%
                            }
                        %>
                    </select>
                </div>
                <form action="update-ordini" method="post">
                    <input type="hidden" id="codiceOrdine" name="codiceOrdine">

                    <div class="form-row">

                        <div class="form-group">
                            <label>IdUtente</label>
                            <input type="text" name="idUtente" id="idUtente" readonly>
                        </div>

                        <div class="form-group">
                            <label>idCarrello</label>
                            <input type="text" name="idCarrello" id="idCarrello" readonly>
                        </div>

                    </div>

                    <div class="form-group">
                        <label>Stato</label>
                        <input type="text" name="stato" id="stato" required>
                    </div>

                    <div class="form-group">
                        <label>Metodo di pagamento</label>
                        <input type="text" name="metodo" id="metodo" readonly>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label>Data</label>
                            <input type="text" name="data" id="data" readonly>
                        </div>

                        <div class="form-group">
                            <label>Totale</label>
                            <input type="text" name="totale" id="totale" readonly>
                        </div>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="profile-button">Modifica Ordine</button>
                    </div>
                </form>

                <%
                    }
                %>
            </div>
        </div>
    </div>
</div>
<%@ include file="footer.jsp" %>
<script src="./js/admin/updateArtista.js"></script>
<script src="./js/admin/updateOrdine.js"></script>
</body>
</html>