package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.query.QueryUpdate;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;

@WebServlet(name = "UpdateCd", value = "/update-cd")
public class UpdateCd extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QueryUpdate qu = new QueryUpdate(conn);

        String img1 = req.getParameter("img1");
        String img2 = req.getParameter("img2");
        String nome = req.getParameter("nome");
        String genere = req.getParameter("genere");
        double prezzo = Double.parseDouble(req.getParameter("prezzo"));
        int quantita = Integer.parseInt(req.getParameter("quantita"));
        int idCd = Integer.parseInt(req.getParameter("idCd"));

        qu.updateCd(img1,img2,nome,genere,prezzo,quantita,idCd);

        RequestDispatcher dispatcher = req.getRequestDispatcher(req.getParameter("path"));
        dispatcher.forward(req, resp);
    }
}
