package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.CardCd;
import model.bean.CardVinile;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;

@WebServlet(name = "JSONServletVinile", value = "/json-servlet-vinile")
public class JSONServletVinile extends HttpServlet{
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

        String nome = request.getParameter("Nome");
        if (nome == null) nome = "";

        ArrayList<CardVinile> cvs = new ArrayList<>();
        ArrayList<CardVinile>cvsfiltrati = new ArrayList<>();

        try {
        cvs = qs.getCardArtistaVinileLikeName(nome);
            for (CardVinile cd : cvs) {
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
