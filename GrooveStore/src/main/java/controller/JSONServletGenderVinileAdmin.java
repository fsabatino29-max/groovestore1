package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.CardPreferitiVinile;
import model.bean.CardVinile;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "JSONServletGenderVinileAdmin", value = "/json-servlet-gender-vinile-admin")
public class JSONServletGenderVinileAdmin  extends HttpServlet {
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

        String genere = request.getParameter("genere");

        if(genere.equals("all")){
            ArrayList<CardPreferitiVinile> cds = new ArrayList<>();

            try {
                cds = qs.getCardPreferitiVinileAllGender(1);
                //System.out.println(cds.toString());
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
                cds = qs.getCardPreferitiVinileByGender(1,genere);
                //System.out.println("filter:" + cds.toString());
            } catch (SQLException e) {
                e.printStackTrace();
                response.getWriter().write("[]");
                return;
            }

            // Costruzione della risposta JSON manualmente
            response.getWriter().append("[");
            for (int i = 0; i < cds.size(); i++) {
//                System.out.println(cds.toString());
                response.getWriter().append(cds.get(i).toJSON());
                if (i != cds.size() - 1) {
                    response.getWriter().append(",");
                }
            }
            response.getWriter().append("]");
        }
    }
}

