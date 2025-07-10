package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.Carrello;
import model.bean.Contenere2;
import model.bean.Contenere3;
import model.bean.Utente;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.query.QueryUpdate;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "AddAccessorioToCartServlet" , value="/add-accessorio-to-cart-servlet")
public class AddAccessorioToCartServlet extends HttpServlet {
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
            if(path.equals("accessorio.jsp")){
                RequestDispatcher dispatcher = req.getRequestDispatcher("login.jsp");
                dispatcher.forward(req,resp);
            }else {
                req.setAttribute("message", "Per aggiungere al carrello, effettua il login");
                req.setAttribute("type", "wrong");
                RequestDispatcher dispatcher = req.getRequestDispatcher(path);
                dispatcher.forward(req, resp);
            }
        }else {// Recupero quantità
            Integer idAccessorio = Integer.parseInt(req.getParameter("idAccessorio"));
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
            Contenere3 c3 = new Contenere3(idAccessorio,idUtente-1,idUtente,quantita);
            ArrayList<Contenere3> all = new ArrayList<>();

            try {
                all = qs.getAllContenere3();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            for (Contenere3 con3 : all) {
                if ((con3.getIdUtente() == c3.getIdUtente()) && (con3.getIdAccessorio() == c3.getIdAccessorio()) && (con3.getIdCarrello() == c3.getIdCarrello())) {
                    qu.updateContenere3(c3,(c3.getQtaAccessorio()));
                    flag = false;
                    break;
                }
            }

            if (flag) {
                qi.insertContenere3(c3);
            }

            RequestDispatcher dispatcher = req.getRequestDispatcher(req.getParameter("path"));
            dispatcher.forward(req, resp);
        }
    }
}


