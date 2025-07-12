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

@WebServlet(name="JSONServletRicercaAccessorioAdmin", value="/json-servlet-ricerca-accessorio-admin")
public class JSONServletRicercaAccessorioAdmin extends HttpServlet {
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

        ArrayList<CardPreferitiAccessorio> acc = new ArrayList<>();
        ArrayList<CardPreferitiAccessorio> accfiltrati = new ArrayList<>();

        try {
            acc = qs.getCardPreferitiAccessorioByName(nome,1);
            for (CardPreferitiAccessorio a : acc) {
                if (a.getNome().toUpperCase(Locale.ROOT).contains(nome.toUpperCase(Locale.ROOT))) {
                    //System.out.println(cd);
                    accfiltrati.add(a);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().write("[]");
            return;
        }

        if(accfiltrati.isEmpty()){
            response.getWriter().write("[]");
        }else{
            //System.out.println(cdsfiltrati.get(0).toString());
            // Costruzione della risposta JSON manualmente
            response.getWriter().append("[");
            for (int i = 0; i < accfiltrati.size(); i++) {
                response.getWriter().append(accfiltrati.get(i).toJSON());
                if (i != accfiltrati.size() - 1) {
                    response.getWriter().append(",");
                }
            }
            response.getWriter().append("]");
        }
    }
}
