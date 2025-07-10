package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Accessorio;
import model.bean.CardCd;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;

@WebServlet(name = "JSONServletAccessorio", value = "/json-servlet-accessorio")
public class JSONServletAccessorio extends HttpServlet {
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

        ArrayList<Accessorio> acc = new ArrayList<>();
        ArrayList<Accessorio> accfiltrati = new ArrayList<>();

        try {
            acc = qs.getAccessorioLikeName(nome);
            for (Accessorio a : acc) {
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
