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
import model.bean.CarrelloContenere2Vinile;
import model.bean.CarrelloContenere3Accessorio;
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
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        //System.out.println("sono qui");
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
        ArrayList<CarrelloContenere2Vinile> cc2vinile = new ArrayList<>();
        ArrayList<CarrelloContenere3Accessorio> cc3Accessorio = new ArrayList<>();
        try {
            cc1cd = qs.visuallizzaContenutoCarrelloCd(idUtente);
            cc2vinile = qs.visuallizzaContenutoCarrelloVinile(idUtente);
            cc3Accessorio = qs.visuallizzaContenutoCarrelloAccessorio(idUtente);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(cc1cd.isEmpty() && cc2vinile.isEmpty() && cc3Accessorio.isEmpty()){
            resp.getWriter().write("[]");
        }else if(cc2vinile.isEmpty() && cc3Accessorio.isEmpty()){
            resp.getWriter().append("[");
            for (int i = 0; i < cc1cd.size(); i++) {
                resp.getWriter().append(cc1cd.get(i).toJSON());
                //System.out.println(cc1cd.get(i).toString());
                if (i != cc1cd.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append("]");
        }else if(cc1cd.isEmpty() && cc3Accessorio.isEmpty()){
            resp.getWriter().append("[");
            for (int i = 0; i < cc2vinile.size(); i++) {
                resp.getWriter().append(cc2vinile.get(i).toJSON());
                if (i != cc2vinile.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append("]");
        } else if (cc1cd.isEmpty() && cc2vinile.isEmpty()){
            resp.getWriter().append("[");
            for (int i = 0; i < cc3Accessorio.size(); i++) {
                resp.getWriter().append(cc3Accessorio.get(i).toJSON());
                if (i != cc3Accessorio.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append("]");
        }else if (cc1cd.isEmpty()) {
            resp.getWriter().append("[");
            for (int i = 0; i < cc2vinile.size(); i++) {
                resp.getWriter().append(cc2vinile.get(i).toJSON());
                if (i != cc2vinile.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append(",");
            for (int i = 0; i < cc3Accessorio.size(); i++) {
                resp.getWriter().append(cc3Accessorio.get(i).toJSON());
                if (i != cc3Accessorio.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append("]");
        }else if(cc2vinile.isEmpty()) {
            resp.getWriter().append("[");
            for (int i = 0; i < cc1cd.size(); i++) {
                resp.getWriter().append(cc1cd.get(i).toJSON());
                if (i != cc1cd.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append(",");
            for (int i = 0; i < cc3Accessorio.size(); i++) {
                resp.getWriter().append(cc3Accessorio.get(i).toJSON());
                if (i != cc3Accessorio.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append("]");

        }else if (cc3Accessorio.isEmpty()) {
            resp.getWriter().append("[");
            for (int i = 0; i < cc1cd.size(); i++) {
                resp.getWriter().append(cc1cd.get(i).toJSON());
                if (i != cc1cd.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append(",");
            for (int i = 0; i < cc2vinile.size(); i++) {
                resp.getWriter().append(cc2vinile.get(i).toJSON());
                if (i != cc2vinile.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append("]");

        } else {
            resp.getWriter().append("[");
            for (int i = 0; i < cc1cd.size(); i++) {
                resp.getWriter().append(cc1cd.get(i).toJSON());
                if (i != cc1cd.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append(",");
            for (int i = 0; i < cc2vinile.size(); i++) {
                resp.getWriter().append(cc2vinile.get(i).toJSON());
                if (i != cc2vinile.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append(",");
            for (int i = 0; i < cc3Accessorio.size(); i++) {
                resp.getWriter().append(cc3Accessorio.get(i).toJSON());
                if (i != cc3Accessorio.size() - 1) {
                    resp.getWriter().append(",");
                }
            }
            resp.getWriter().append("]");
        }
    }
}
