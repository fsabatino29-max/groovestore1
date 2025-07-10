package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.*;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;

@WebServlet(name = "JSONServlet2Accessorio", value = "/json-servlet-2-accessorio")
public class JSONServlet2Accessorio extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        Connessione conn = new Connessione();
        Connection c = conn.connessione();
        QuerySelect qs = new QuerySelect(c);

        HttpSession session = req.getSession();
        Utente u = (Utente) session.getAttribute("utente");

        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String nome = req.getParameter("Nome");
        if (nome == null) nome = "";

        ArrayList<CardPreferitiAccessorio> acc = new ArrayList<>();
        ArrayList<CardPreferitiAccessorio> accFiltrati = new ArrayList<>();

        try {
            acc = qs.getCardPreferitiAccessorioByName(nome,idUtente);
            for(CardPreferitiAccessorio cpa : acc){
                if (cpa.getNome().toUpperCase(Locale.ROOT).contains(nome.toUpperCase(Locale.ROOT))) {
                    accFiltrati.add(cpa);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        ArrayList<Selezionare3> s3 = null;
        try {
            s3 = qs.getAllSelezionare3();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        for(CardPreferitiAccessorio cp : accFiltrati){
            //System.out.println(cp);
            for(Selezionare3 sel3 : s3){
                if((cp.getIdUtente() == sel3.getIdUtente()) && (cp.getIdAccessorio() == sel3.getIdAccessorio()) && sel3.isPreferito()){
                    cp.setPreferito(true);
                }
            }
        }

        resp.getWriter().append("[");
        for (int i = 0; i < accFiltrati.size(); i++) {
            resp.getWriter().append(accFiltrati.get(i).toJSON());
            if (i != accFiltrati.size() - 1) {
                resp.getWriter().append(",");
            }
        }
        resp.getWriter().append("]");

    }
}

