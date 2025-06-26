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
import model.bean.*;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "AddToCartServlet" , value="/add-to-cart-servlet")
public class AddToCartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer cardCd = Integer.parseInt(req.getParameter("idCd"));
        System.out.println("Card: " + cardCd);

        // Recupero quantità
        int quantita = 1; // default
        String quantitaStr = req.getParameter("quantita");
        if (quantitaStr != null && !quantitaStr.isEmpty()) {
            try {
                quantita = Integer.parseInt(quantitaStr);
            } catch (NumberFormatException e) {
                quantita = 1; // fallback
            }
        }

        HttpSession session = req.getSession();

        Connessione conn = new Connessione();
        Connection c = conn.connessione();
        QueryInsert qi = new QueryInsert(c);
        QuerySelect qs = new QuerySelect(c);

        Utente u = (Utente) session.getAttribute("utente");

        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // CREA il carrello se non esiste
        boolean flag2 = true;
        Carrello cart = new Carrello(idUtente - 1, idUtente);
        try {
            for (Carrello carts : qs.getAllCarrelli()) {
                if (carts.equals(cart)) {
                    flag2 = false;
                    break;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if (flag2) {
            qi.insertCarrello(cart);
        }

        // AGGIUNGI prodotto al carrello se non già presente
        boolean flag = true;
        Contenere1 c1 = new Contenere1(cardCd, idUtente - 1, idUtente, quantita);
        try {
            for (Contenere1 con1 : qs.getAllContenere1()) {
                if (con1.equals(c1)) {
                    flag = false;
                    break;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if (flag) {
            qi.insertContenere1(c1);
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("./");
        dispatcher.forward(req, resp);
    }

}
