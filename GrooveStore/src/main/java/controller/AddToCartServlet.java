package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.*;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.query.QueryUpdate;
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
        HttpSession session = req.getSession();
        Utente u = (Utente) session.getAttribute("utente");

        if(u == null){
            String path = req.getParameter("path");
            if(path.equals("cd.jsp")){
                RequestDispatcher dispatcher = req.getRequestDispatcher("login.jsp");
                dispatcher.forward(req,resp);
            }else {
                req.setAttribute("message", "Per aggiungere al carrello, effettua il login");
                req.setAttribute("type", "wrong");
                RequestDispatcher dispatcher = req.getRequestDispatcher(path);
                dispatcher.forward(req, resp);
            }
        }else {// Recupero quantità
            Integer cardCd = Integer.parseInt(req.getParameter("idCd"));
            //System.out.println("Card: " + cardCd);

            int quantita = 1; // default
            String quantitaStr = req.getParameter("quantita-input");
            //System.out.println("qta: " + quantitaStr);
            if (quantitaStr != null && !quantitaStr.isEmpty()) {
                try {
                    quantita = Integer.parseInt(quantitaStr);
                } catch (NumberFormatException e) {
                    quantita = 1; // fallback
                }
            }

            //System.out.println(quantita);

            Connessione conn = new Connessione();
            Connection c = conn.connessione();
            QueryInsert qi = new QueryInsert(c);
            QuerySelect qs = new QuerySelect(c);
            QueryUpdate qu = new QueryUpdate(c);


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
            ArrayList<Contenere1> all = new ArrayList<>();

            try {
                all = qs.getAllContenere1();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            for (Contenere1 con1 : all) {
                if ((con1.getIdUtente() == c1.getIdUtente()) && (con1.getIdCd() == c1.getIdCd()) && (con1.getIdCarrello() == c1.getIdCarrello())) {
                    qu.updateContenere1(c1,(con1.getQtaCd()+c1.getQtaCd()));
                    flag = false;
                    break;
                }
            }

            System.out.println(flag);

            if (flag) {
                qi.insertContenere1(c1);
            }

            RequestDispatcher dispatcher = req.getRequestDispatcher(req.getParameter("path"));
            dispatcher.forward(req, resp);
        }
    }
}
