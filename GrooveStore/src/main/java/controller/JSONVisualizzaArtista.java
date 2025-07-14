package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Artisti;
import model.bean.CardCd;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;

@WebServlet(name = "JSONVisualizzaArtista", value = "/json-visualizza-artista")
public class JSONVisualizzaArtista extends HttpServlet {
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
        //System.out.println(nome);

        Artisti a = new Artisti();

        try {
            a = qs.getArtistiByName(nome);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(a == null){
            response.getWriter().write("[]");
        }else{
            response.getWriter().append("[");
            response.getWriter().append(a.toJSON());
            response.getWriter().append("]");
        }
    }
}

