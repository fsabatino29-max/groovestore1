<%@ page import="model.sql.Connessione" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="model.query.QuerySelect" %>
<%@ page import="model.bean.Artisti" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.SQLException" %>
<%@ page import="model.bean.Vinile" %>
<%@ page import="model.bean.Cd" %>
<%@ include file="navbar.jsp" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Visualizza Artisti</title>
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="./css/visualizzaArtista.css">
</head>
<body>
<%
    Connessione c = new Connessione();
    Connection conn = c.connessione();
    QuerySelect qs = new QuerySelect(conn);

    ArrayList<Artisti> artisti = new ArrayList<>();
    try {
        artisti = qs.getAllArtisti();
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

    int idArtista = Integer.parseInt(request.getParameter("id_artista"));
    idArtista -= 1;
%>

<div class="container-artista">
    <div class="artista-info">
        <div class="column1">
            <img src="<%= artisti.get(idArtista).getImmagine1() %>" alt="<%= artisti.get(idArtista).getNome() %>">
        </div>
        <div class="column2">
            <h1><%= artisti.get(idArtista).getNome() %></h1>
            <img class="immagine-grande" src="<%= artisti.get(idArtista).getImmagine2() %>" alt="<%= artisti.get(idArtista).getNome() %> - seconda immagine">
            <p><%= artisti.get(idArtista).getDescrizione() %></p>
        </div>
    </div>

    <%
        ArrayList<Vinile> vinili = qs.getCardViniliByArtistaId(idArtista + 1);
        ArrayList<Cd> cds = qs.getCardCdByArtistaId(idArtista+1);
    %>

    <div class="vinili-section">
        <h2>Vinili di <%= artisti.get(idArtista).getNome() %></h2>
        <div class="vinili-grid">
            <% for (Vinile v : vinili) { %>
            <div class="vinile-card">
                <div class="img-container">
                    <img src="<%= v.getImmagine1() %>" alt="<%= v.getNome() %>">
                </div>
                <div class="card-body">
                    <h3><%= v.getNome() %></h3>
                    <p><%= v.getPrezzo() %>€</p>
                </div>
            </div>
            <% } %>
        </div>
    </div>


    <div class="cd-section">
        <h2>Cd di <%= artisti.get(idArtista).getNome() %></h2>
        <div class="cd-grid">
            <% for (Cd cd : cds) { %>
            <div class="cd-card">
                <div class="img-container">
                    <img src="<%= cd.getImmagine1() %>" alt="<%= cd.getNome() %>">
                </div>
                <div class="card-body">
                    <h3><%= cd.getNome() %></h3>
                    <p><%= cd.getPrezzo() %>€</p>
                </div>
            </div>
            <% } %>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
