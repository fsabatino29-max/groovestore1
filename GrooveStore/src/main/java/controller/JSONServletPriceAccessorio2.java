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

@WebServlet(name = "JSONServletPriceAccessorio2",value = "/json-servlet-price-accessorio-2")
public class JSONServletPriceAccessorio2 extends HttpServlet {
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

        int price = Integer.parseInt(request.getParameter("maxPrice"));

        HttpSession session = request.getSession();
        Utente u = (Utente) session.getAttribute("utente");

        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        ArrayList<CardPreferitiAccessorio> cds = new ArrayList<>();

        try {
            cds = qs.getAccessorioByPricePreferiti(idUtente,price);
            for(Selezionare3 s3 : qs.getAllSelezionare3()){
                for(CardPreferitiAccessorio cpa : cds){
                    if((s3.getIdUtente() == cpa.getIdUtente()) && (s3.getIdAccessorio() == cpa.getIdAccessorio()) && s3.isPreferito()){
                        cpa.setPreferito(true);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().write("[]");
            return;
        }

        if (cds.isEmpty()){
            //System.out.println("Nessun CD trovato per il prezzo: " + price);
            response.getWriter().write("[]");
        } else {
            //System.out.println(cds.get(0).toString());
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

