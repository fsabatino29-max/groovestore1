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

@WebServlet(name = "JSONServletGenderVinile2", value = "/json-servlet-gender-vinile-2")
public class JSONServletGenderVinile2 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        Connessione conn = new Connessione();
        Connection c = conn.connessione();
        QuerySelect qs = new QuerySelect(c);

        HttpSession session = request.getSession();
        Utente u = (Utente) session.getAttribute("utente");

        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String genere = request.getParameter("genere");
        //System.out.println(genere);
        if(genere.equals("all")){
            ArrayList<CardPreferitiVinile> cds = new ArrayList<>();

            try {
                cds = qs.getCardPreferitiVinileAllGender(idUtente);
                for(Selezionare2 s2 : qs.getAllSelezionare2()){
                    for(CardPreferitiVinile cdp : cds){
                        if((s2.getIdUtente() == cdp.getIdUtente()) && (s2.getIdVinile() == cdp.getIdVinile()) && s2.isPreferito()){
                            cdp.setPreferito(true);
                        }
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                response.getWriter().write("[]");
                throw new RuntimeException(e);
            }

            response.getWriter().append("[");
            for (int i = 0; i < cds.size(); i++) {
                response.getWriter().append(cds.get(i).toJSON());
                if (i != cds.size() - 1) {
                    response.getWriter().append(",");
                }
            }
            response.getWriter().append("]");

        }else {
            ArrayList<CardPreferitiVinile> cds = new ArrayList<>();
            try {
                cds = qs.getCardPreferitiVinileByGender(idUtente,genere);
                for(Selezionare2 s2 : qs.getAllSelezionare2()){
                    for(CardPreferitiVinile cdp : cds){
                        if((s2.getIdUtente() == cdp.getIdUtente()) && (s2.getIdVinile() == cdp.getIdVinile()) && s2.isPreferito()){
                            cdp.setPreferito(true);
                        }
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                response.getWriter().write("[]");
                return;
            }

            // Costruzione della risposta JSON manualmente
            response.getWriter().append("[");
            for (int i = 0; i < cds.size(); i++) {
                response.getWriter().append(cds.get(i).toJSON());
                if (i != cds.size() - 1) {
                    response.getWriter().append(",");
                }
            }
            response.getWriter().append("]");
        }
    }
}

