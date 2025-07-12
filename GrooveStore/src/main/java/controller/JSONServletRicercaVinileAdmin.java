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

@WebServlet(name = "JSONServletRicercaVinileAdmin", value = "/json-servlet-ricerca-vinile-admin")
public class JSONServletRicercaVinileAdmin extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        Connessione conn = new Connessione();
        Connection c = conn.connessione();
        QuerySelect qs = new QuerySelect(c);

        String nome = request.getParameter("Nome");
        if (nome == null) nome = "";

        ArrayList<CardPreferitiVinile> cvs = new ArrayList<>();
        ArrayList<CardPreferitiVinile>cvsfiltrati = new ArrayList<>();

        try {
            cvs = qs.getCardPreferitiVinileByName(nome,1);
            for (CardPreferitiVinile cd : cvs) {
                if (cd.getNomeVinile().toUpperCase(Locale.ROOT).contains(nome.toUpperCase(Locale.ROOT))) {
                    cvsfiltrati.add(cd);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().write("[]");
            return;
        }

        if(cvsfiltrati.isEmpty()){
            response.getWriter().write("[]");
        }else{
            //System.out.println(cvsfiltrati.get(0).toString());
            // Costruzione della risposta JSON manualmente
            response.getWriter().append("[");
            for (int i = 0; i < cvsfiltrati.size(); i++) {
                //System.out.println(cvsfiltrati.get(i).toJSON());
                response.getWriter().append(cvsfiltrati.get(i).toJSON());
                if (i != cvsfiltrati.size() - 1) {
                    response.getWriter().append(",");
                }
            }
            response.getWriter().append("]");
        }
    }
}

