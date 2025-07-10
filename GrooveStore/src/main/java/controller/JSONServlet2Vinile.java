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

@WebServlet(name = "JSONServlet2Vinile", value = "/json-servlet-2-vinile")
public class JSONServlet2Vinile extends HttpServlet {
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

        ArrayList<CardPreferitiVinile> cdf = new ArrayList<>();
        ArrayList<CardPreferitiVinile> cdfFiltrati = new ArrayList<>();

        try {
            cdf = qs.getCardPreferitiVinileByName(nome,idUtente);
            for(CardPreferitiVinile cd : cdf){
                if (cd.getNomeVinile().toUpperCase(Locale.ROOT).contains(nome.toUpperCase(Locale.ROOT))) {
                    cdfFiltrati.add(cd);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        ArrayList<Selezionare2> s2 = null;
        try {
            s2 = qs.getAllSelezionare2();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        for(CardPreferitiVinile cp : cdfFiltrati){
            //System.out.println(cp);
            for(Selezionare2 sel2 : s2){
                if((cp.getIdUtente() == sel2.getIdUtente()) && (cp.getIdVinile() == sel2.getIdVinile()) && sel2.isPreferito()){
                    cp.setPreferito(true);
                }
            }
        }

        resp.getWriter().append("[");
        for (int i = 0; i < cdfFiltrati.size(); i++) {
            resp.getWriter().append(cdfFiltrati.get(i).toJSON());
            if (i != cdfFiltrati.size() - 1) {
                resp.getWriter().append(",");
            }
        }
        resp.getWriter().append("]");

    }
}
