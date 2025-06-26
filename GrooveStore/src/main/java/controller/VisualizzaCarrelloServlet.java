package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.CarrelloContenere1Cd;
import model.bean.Utente;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "VisualizzaCarrelloServlet", value = "/visualizza-carrello-servlet")
public class VisualizzaCarrelloServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("sono qui");
        HttpSession session = req.getSession();

        Connessione conn = new Connessione();
        Connection c = conn.connessione();
        QuerySelect qs = new QuerySelect(c);

        Utente u = (Utente) session.getAttribute("utente");

        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        ArrayList<CarrelloContenere1Cd> cc1cd = new ArrayList<>();
        try {
            cc1cd = qs.visuallizzaContenutoCarrelloCd(idUtente);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        for (CarrelloContenere1Cd item : cc1cd) {
            out.println("<p>" + item.getNomeCd()+ " - " + item.getQuantita() + "</p>");
        }
    }
}
