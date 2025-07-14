package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Artisti;
import model.query.QueryUpdate;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;

@WebServlet(name = "UpdateArtista" , value = "/update-artista")
public class UpdateArtista extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QueryUpdate qu = new QueryUpdate(conn);

        int id = Integer.parseInt(req.getParameter("idArtista"));
        String nome = req.getParameter("nome");
        String nazionalita = req.getParameter("nazionalita");
        String genere = req.getParameter("genere");
        int giorno = Integer.parseInt(req.getParameter("giorno"));
        int mese = Integer.parseInt(req.getParameter("mese"));
        int anno = Integer.parseInt(req.getParameter("anno"));
        String descrizione = req.getParameter("descrizione");
        String img1 = req.getParameter("img1");
        String img2 = req.getParameter("img2");

        Artisti a = new Artisti(nome,nazionalita,genere,giorno,mese,anno,descrizione,img1,img2);
        qu.updateArtista(a,id);

        req.setAttribute("message","Artista modificato con successo");
        req.setAttribute("type","success");

        RequestDispatcher dispatcher = req.getRequestDispatcher("areaRiservataAdmin.jsp?view=ModificaArtista");
        dispatcher.forward(req, resp);
    }
}

