package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.CardCd;
import model.bean.Cd;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;

@WebServlet (name = "JSONServlet", value = "/json-servlet")
public class JSONServlet extends HttpServlet{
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

        ArrayList<CardCd> cds = new ArrayList<>();
        ArrayList<CardCd>cdsfiltrati = new ArrayList<>();

        try {
            cds = qs.getCardArtistaByName(nome);
            for (CardCd cd : cds) {
                if (cd.getNomeCd().toUpperCase(Locale.ROOT).contains(nome.toUpperCase(Locale.ROOT))) {
                    //System.out.println(cd);
                    cdsfiltrati.add(cd);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().write("[]");
            return;
        }

        if(cdsfiltrati.isEmpty()){
            response.getWriter().write("[]");
        }else{
            //System.out.println(cdsfiltrati.get(0).toString());
            // Costruzione della risposta JSON manualmente
            response.getWriter().append("[");
            for (int i = 0; i < cdsfiltrati.size(); i++) {
                response.getWriter().append(cdsfiltrati.get(i).toJSON());
                if (i != cdsfiltrati.size() - 1) {
                    response.getWriter().append(",");
                }
            }
            response.getWriter().append("]");
        }
    }
}
