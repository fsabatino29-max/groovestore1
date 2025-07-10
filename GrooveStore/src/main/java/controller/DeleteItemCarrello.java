package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.Utente;
import model.query.QueryDelete;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "DeleteItemCarrello", value = "/delete-item-carrello")
public class DeleteItemCarrello extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connessione conn = new Connessione();
        Connection c = conn.connessione();
        QueryDelete qd = new QueryDelete(c);
        QuerySelect qs = new QuerySelect(c);

        HttpSession session = req.getSession();
        Utente u = (Utente) session.getAttribute("utente");

        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String idCd = req.getParameter("idCd");
        if(idCd != null){
            try {
                qd.deleteContenere1(idUtente, Integer.parseInt(idCd));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        String idVinile = req.getParameter("idVinile");
        if(idVinile != null) {
            try {
                qd.deleteContenere2(idUtente, Integer.parseInt(idVinile));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        String idAccessorio = req.getParameter("idAccessorio");
        if(idAccessorio != null){
            try {
                qd.deleteContenere3(idUtente,Integer.parseInt(idAccessorio));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher(req.getParameter("path"));
        dispatcher.forward(req, resp);

    }
}
