<%@ page import="model.sql.Connessione" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="model.query.QuerySelect" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.SQLException" %>
<%@ page import="model.bean.*" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Visualizza Artisti</title>
    <link href="https://fonts.googleapis.com/css2?family=Righteous&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="./css/visualizzaArtista.css">
    <link rel="stylesheet" href="./css/cardVinile.css">
</head>
<body>
<%@ include file="navbar.jsp"%>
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

    Utente u = (Utente) session.getAttribute("utente");
    Utente a = (Utente) session.getAttribute("admin");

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
        ArrayList<Vinile> vinili = qs.getCardViniliByArtistaId(idArtista+1);
        ArrayList<Cd> cds = qs.getCardCdByArtistaId(idArtista+1);
    %>
    <h2 style="text-align: center">Vinili di <%= artisti.get(idArtista).getNome() %></h2>
    <div class="vinili-section">
        <div class="vinili-grid">
            <% for (Vinile v : vinili) { %>
            <div class="card">
                <div class="badge">
                    <%
                        if(a != null){
                            int idVinile = 0;

                            idVinile = v.getId();
                    %>
                    <form action="delete-vinile" method="post">
                        <input type="hidden" name="idVinile" value="<%= idVinile %>">
                        <input type="hidden" name="path" value="visualizzaArtisti.jsp">
                        <input type="hidden" name="path-prev" value="null">
                        <input type="hidden" name="idArtista" value="<%=idArtista%>">
                        <button class="btn1">
                            <svg class="trash" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512"><!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.--><path d="M135.2 17.7L128 32 32 32C14.3 32 0 46.3 0 64S14.3 96 32 96l384 0c17.7 0 32-14.3 32-32s-14.3-32-32-32l-96 0-7.2-14.3C307.4 6.8 296.3 0 284.2 0L163.8 0c-12.1 0-23.2 6.8-28.6 17.7zM416 128L32 128 53.2 467c1.6 25.3 22.6 45 47.9 45l245.8 0c25.3 0 46.3-19.7 47.9-45L416 128z"/></svg>
                        </button>
                    </form>
                    <%
                        }
                        if (u == null && a == null) {
                    %>

                    <button class="btn1">
                        <a href="login.jsp">
                            <svg class="heart" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
                                <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
                                <path d="M225.8 468.2l-2.5-2.3L48.1 303.2C17.4 274.7 0 234.7 0 192.8l0-3.3c0-70.4 50-130.8 119.2-144C158.6 37.9 198.9 47 231 69.6c9 6.4 17.4 13.8 25 22.3c4.2-4.8 8.7-9.2 13.5-13.3c3.7-3.2 7.5-6.2 11.5-9c0 0 0 0 0 0C313.1 47 353.4 37.9 392.8 45.4C462 58.6 512 119.1 512 189.5l0 3.3c0 41.9-17.4 81.9-48.1 110.4L288.7 465.9l-2.5 2.3c-8.2 7.6-19 11.9-30.2 11.9s-22-4.2-30.2-11.9zM239.1 145c-.4-.3-.7-.7-1-1.1l-17.8-20-.1-.1s0 0 0 0c-23.1-25.9-58-37.7-92-31.2C81.6 101.5 48 142.1 48 189.5l0 3.3c0 28.5 11.9 55.8 32.8 75.2L256 430.7 431.2 268c20.9-19.4 32.8-46.7 32.8-75.2l0-3.3c0-47.3-33.6-88-80.1-96.9c-34-6.5-69 5.4-92 31.2c0 0 0 0-.1 .1s0 0-.1 .1l-17.8 20c-.3 .4-.7 .7-1 1.1c-4.5 4.5-10.6 7-16.9 7s-12.4-2.5-16.9-7z"/>
                            </svg>
                        </a>
                    </button>
                    <%
                        }
                        if (u != null) {

                            int idUtente = 0;

                            try {
                                idUtente = qs.getIdUtenteSession(u).getId();
                            } catch (SQLException e) {
                                throw new RuntimeException(e);
                            }


                            boolean flag = false;
                            ArrayList<Selezionare2> selezionare2s = qs.getAllSelezionare2();
                            for (Selezionare2 s2 : selezionare2s) {
                                if ((s2.getIdUtente() == idUtente) && (s2.getIdVinile() == v.getId()) && (s2.isPreferito())) {
                                    flag = true;
                                    break;
                                }
                            }

                            if (flag) {
                    %>
                    <form action="delete-preferiti-servlet" method="post">
                        <input type="hidden" name="idVinile" value="<%= v.getId() %>">
                        <input type="hidden" name="path" value="null">
                        <input type="hidden" name="nomeVinile" value="null">
                        <button class="btn1">
                            <svg class="heart2" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
                                <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
                                <path d="M47.6 300.4L228.3 469.1c7.5 7 17.4 10.9 27.7 10.9s20.2-3.9 27.7-10.9L464.4 300.4c30.4-28.3 47.6-68 47.6-109.5v-5.8c0-69.9-50.5-129.5-119.4-141C347 36.5 300.6 51.4 268 84L256 96 244 84c-32.6-32.6-79-47.5-124.6-39.9C50.5 55.6 0 115.2 0 185.1v5.8c0 41.5 17.2 81.2 47.6 109.5z"/>
                            </svg>
                        </button>
                    </form>


                    <%
                    } else {
                    %>
                    <form action="preferiti-servlet" method="post">
                        <input type="hidden" name="idVinile" value="<%= v.getId() %>">
                        <input type="hidden" name="path" value="null">
                        <input type="hidden" name="nomeVinile" value="null">
                        <button class="btn1">
                            <svg class="heart" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
                                <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
                                <path d="M225.8 468.2l-2.5-2.3L48.1 303.2C17.4 274.7 0 234.7 0 192.8l0-3.3c0-70.4 50-130.8 119.2-144C158.6 37.9 198.9 47 231 69.6c9 6.4 17.4 13.8 25 22.3c4.2-4.8 8.7-9.2 13.5-13.3c3.7-3.2 7.5-6.2 11.5-9c0 0 0 0 0 0C313.1 47 353.4 37.9 392.8 45.4C462 58.6 512 119.1 512 189.5l0 3.3c0 41.9-17.4 81.9-48.1 110.4L288.7 465.9l-2.5 2.3c-8.2 7.6-19 11.9-30.2 11.9s-22-4.2-30.2-11.9zM239.1 145c-.4-.3-.7-.7-1-1.1l-17.8-20-.1-.1s0 0 0 0c-23.1-25.9-58-37.7-92-31.2C81.6 101.5 48 142.1 48 189.5l0 3.3c0 28.5 11.9 55.8 32.8 75.2L256 430.7 431.2 268c20.9-19.4 32.8-46.7 32.8-75.2l0-3.3c0-47.3-33.6-88-80.1-96.9c-34-6.5-69 5.4-92 31.2c0 0 0 0-.1 .1s0 0-.1 .1l-17.8 20c-.3 .4-.7 .7-1 1.1c-4.5 4.5-10.6 7-16.9 7s-12.4-2.5-16.9-7z"/>
                            </svg>
                        </button>
                    </form>
                    <%
                            }

                        }
                    %>
                </div>
                <div class="tilt">
                    <div class="img">
                        <a href="visualizzaVinile.jsp?nomeVinile=<%=v.getNome()%>&path-prev=visualizzaArtisti.jsp?id_artista=<%=artisti.get(idArtista).getId()%>">
                            <img src="<%=v.getImmagine1()%>" alt="Cd">
                        </a>
                    </div>
                </div>
                <div class="info">
                    <div class="cat">Genere: <%=v.getGenere() %>
                    </div>
                    <h2 class="title"><%=v.getNome() %>
                    </h2>
                    <p class="desc"><%=artisti.get(idArtista).getNome() %>
                    </p>
                    <div class="bottom">
                        <div class="price">
                            <span class="new">€<%=v.getPrezzo() %></span>
                        </div>
                        <%
                            if(a != null){
                        %>
                        <%
                            }
                            if(u == null && a == null){

                        %>
                        <form action="add-vinili-to-cart-servlet" method="post">
                            <input type="hidden" name="path" value="vinile.jsp">
                            <button class="btn">
                                <span>Add to Cart</span>
                                <svg class="icon" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                     stroke-width="2">
                                    <path d="M6 2L3 6v14a2 2 0 002 2h14a2 2 0 002-2V6l-3-4"/>
                                    <line x1="3" y1="6" x2="21" y2="6"/>
                                    <path d="M16 10a4 4 0 01-8 0"/>
                                </svg>
                            </button>
                        </form>

                        <%
                        }else if(u != null){
                        %>
                        <form action="add-vinili-to-cart-servlet" method="post">
                            <input type="hidden" name="idVinile" value="<%= v.getId() %>">
                            <button class="btn">
                                <span>Add to Cart</span>
                                <svg class="icon" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                     stroke-width="2">
                                    <path d="M6 2L3 6v14a2 2 0 002 2h14a2 2 0 002-2V6l-3-4"/>
                                    <line x1="3" y1="6" x2="21" y2="6"/>
                                    <path d="M16 10a4 4 0 01-8 0"/>
                                </svg>
                            </button>
                        </form>
                        <%
                            }
                        %>
                    </div>
                    <div class="meta">
                        <div class="stock">In Stock: <%=v.getQuantita() %>
                        </div>
                    </div>
                </div>
            </div>
            <% } %>
        </div>
    </div>


    <div class="cd-section">
        <h2 style="text-align: center; margin-bottom: 30px; margin-top: 30px">Cd di <%= artisti.get(idArtista).getNome() %></h2>
        <div class="cd-grid">
            <% for (Cd cd : cds) { %>
            <div class="card">
                <div class="badge">

                    <%
                        if(a != null){
                            int idCd = 0;
                            idCd = cd.getId();
                    %>
                    <form action="delete-cd" method="post">
                        <input type="hidden" name="idCd" value="<%= idCd %>">
                        <input type="hidden" name="path" value="visualizzaArtisti.jsp">
                        <input type="hidden" name="path-prev" value="null">
                        <input type="hidden" name="idArtista" value="<%=idArtista%>">
                        <button class="btn1">
                            <svg class="trash" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512"><!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.--><path d="M135.2 17.7L128 32 32 32C14.3 32 0 46.3 0 64S14.3 96 32 96l384 0c17.7 0 32-14.3 32-32s-14.3-32-32-32l-96 0-7.2-14.3C307.4 6.8 296.3 0 284.2 0L163.8 0c-12.1 0-23.2 6.8-28.6 17.7zM416 128L32 128 53.2 467c1.6 25.3 22.6 45 47.9 45l245.8 0c25.3 0 46.3-19.7 47.9-45L416 128z"/></svg>
                        </button>
                    </form>

                    <%
                        }
                        if (u == null && a == null) {

                    %>
                    <button class="btn1">
                        <a href="login.jsp">
                            <svg class="heart" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
                                <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
                                <path d="M225.8 468.2l-2.5-2.3L48.1 303.2C17.4 274.7 0 234.7 0 192.8l0-3.3c0-70.4 50-130.8 119.2-144C158.6 37.9 198.9 47 231 69.6c9 6.4 17.4 13.8 25 22.3c4.2-4.8 8.7-9.2 13.5-13.3c3.7-3.2 7.5-6.2 11.5-9c0 0 0 0 0 0C313.1 47 353.4 37.9 392.8 45.4C462 58.6 512 119.1 512 189.5l0 3.3c0 41.9-17.4 81.9-48.1 110.4L288.7 465.9l-2.5 2.3c-8.2 7.6-19 11.9-30.2 11.9s-22-4.2-30.2-11.9zM239.1 145c-.4-.3-.7-.7-1-1.1l-17.8-20-.1-.1s0 0 0 0c-23.1-25.9-58-37.7-92-31.2C81.6 101.5 48 142.1 48 189.5l0 3.3c0 28.5 11.9 55.8 32.8 75.2L256 430.7 431.2 268c20.9-19.4 32.8-46.7 32.8-75.2l0-3.3c0-47.3-33.6-88-80.1-96.9c-34-6.5-69 5.4-92 31.2c0 0 0 0-.1 .1s0 0-.1 .1l-17.8 20c-.3 .4-.7 .7-1 1.1c-4.5 4.5-10.6 7-16.9 7s-12.4-2.5-16.9-7z"/>
                            </svg>
                        </a>
                    </button>

                    <%
                        }
                        if (u != null) {

                            int idUtente = 0;

                            try {
                                idUtente = qs.getIdUtenteSession(u).getId();
                            } catch (SQLException e) {
                                throw new RuntimeException(e);
                            }



                            boolean flag = false;
                            ArrayList<Selezionare1> selezionare1s = qs.getAllSelezionare1();
                            for (Selezionare1 s1 : selezionare1s) {
                                if ((s1.getIdUtente() == idUtente) && (s1.getIdCd() == cd.getId()) && (s1.isPreferito())) {
                                    flag = true;
                                    break;
                                }
                            }

                            if (flag) {
                    %>

                    <form action="delete-preferiti-servlet-cd" method="post">
                        <input type="hidden" name="idCd" value="<%= cd.getId() %>">
                        <input type="hidden" name="path" value="null">
                        <input type="hidden" name="nomeCd" value="null">
                        <button class="btn1">
                            <svg class="heart2" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
                                <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
                                <path d="M47.6 300.4L228.3 469.1c7.5 7 17.4 10.9 27.7 10.9s20.2-3.9 27.7-10.9L464.4 300.4c30.4-28.3 47.6-68 47.6-109.5v-5.8c0-69.9-50.5-129.5-119.4-141C347 36.5 300.6 51.4 268 84L256 96 244 84c-32.6-32.6-79-47.5-124.6-39.9C50.5 55.6 0 115.2 0 185.1v5.8c0 41.5 17.2 81.2 47.6 109.5z"/>
                            </svg>
                        </button>
                    </form>


                    <%
                    } else {
                    %>
                    <form action="preferiti-servlet-cd" method="post">
                        <input type="hidden" name="idCd" value="<%= cd.getId() %>">
                        <input type="hidden" name="path" value="null">
                        <input type="hidden" name="nomeCd" value="null">
                        <button class="btn1">
                            <svg class="heart" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512">
                                <!--!Font Awesome Free 6.7.2 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license/free Copyright 2025 Fonticons, Inc.-->
                                <path d="M225.8 468.2l-2.5-2.3L48.1 303.2C17.4 274.7 0 234.7 0 192.8l0-3.3c0-70.4 50-130.8 119.2-144C158.6 37.9 198.9 47 231 69.6c9 6.4 17.4 13.8 25 22.3c4.2-4.8 8.7-9.2 13.5-13.3c3.7-3.2 7.5-6.2 11.5-9c0 0 0 0 0 0C313.1 47 353.4 37.9 392.8 45.4C462 58.6 512 119.1 512 189.5l0 3.3c0 41.9-17.4 81.9-48.1 110.4L288.7 465.9l-2.5 2.3c-8.2 7.6-19 11.9-30.2 11.9s-22-4.2-30.2-11.9zM239.1 145c-.4-.3-.7-.7-1-1.1l-17.8-20-.1-.1s0 0 0 0c-23.1-25.9-58-37.7-92-31.2C81.6 101.5 48 142.1 48 189.5l0 3.3c0 28.5 11.9 55.8 32.8 75.2L256 430.7 431.2 268c20.9-19.4 32.8-46.7 32.8-75.2l0-3.3c0-47.3-33.6-88-80.1-96.9c-34-6.5-69 5.4-92 31.2c0 0 0 0-.1 .1s0 0-.1 .1l-17.8 20c-.3 .4-.7 .7-1 1.1c-4.5 4.5-10.6 7-16.9 7s-12.4-2.5-16.9-7z"/>
                            </svg>
                        </button>
                    </form>
                    <%
                            }

                        }
                    %>

                </div>
                <div class="tilt">
                    <div class="img">
                        <a href="visualizzaCd.jsp?nomeCd=<%=cd.getNome()%>&path-prev=visualizzaArtisti.jsp?id_artista=<%=artisti.get(idArtista).getId()%>">
                            <img src="<%=cd.getImmagine1()%>" alt="Cd">
                        </a>
                    </div>
                </div>
                <div class="info">
                    <div class="cat">Genere: <%=cd.getGenere() %>
                    </div>
                    <h2 class="title"><%=cd.getNome() %>
                    </h2>
                    <p class="desc"><%=artisti.get(idArtista).getNome()%>
                    </p>
                    <div class="bottom">
                        <div class="price">
                            <!-- <span class="old">$2,499</span> -->
                            <span class="new">€<%=cd.getPrezzo() %></span>
                        </div>
                        <%
                            if(a != null){
                        %>

                        <%
                            }
                            if(u == null && a == null){

                        %>
                        <form action="add-to-cart-servlet" method="post">
                            <input type="hidden" name="path" value="cd.jsp">
                            <button class="btn">
                                <span>Add to Cart</span>
                                <svg class="icon" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                     stroke-width="2">
                                    <path d="M6 2L3 6v14a2 2 0 002 2h14a2 2 0 002-2V6l-3-4"/>
                                    <line x1="3" y1="6" x2="21" y2="6"/>
                                    <path d="M16 10a4 4 0 01-8 0"/>
                                </svg>
                            </button>
                        </form>
                        <%
                        }else if(u != null){
                        %>
                        <form action="add-to-cart-servlet" method="post">
                            <input type="hidden" name="idCd" value="<%= cd.getId() %>">
                            <input type="hidden" name="path" value="visualizzaArtisti.jsp?id_artista=<%=artisti.get(idArtista).getId()%>">
                            <button class="btn">
                                <span>Add to Cart</span>
                                <svg class="icon" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                     stroke-width="2">
                                    <path d="M6 2L3 6v14a2 2 0 002 2h14a2 2 0 002-2V6l-3-4"/>
                                    <line x1="3" y1="6" x2="21" y2="6"/>
                                    <path d="M16 10a4 4 0 01-8 0"/>
                                </svg>
                            </button>
                        </form>
                        <%
                            }
                        %>
                    </div>
                    <div class="meta">
                        <div class="stock">In Stock: <%=cd.getQuantita() %>
                        </div>
                    </div>
                </div>
            </div>
            <% } %>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
