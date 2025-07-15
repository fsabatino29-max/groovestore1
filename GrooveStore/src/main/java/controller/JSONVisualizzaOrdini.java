package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Ordini;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "JSONVisualizzaOrdini", value = "/json-visualizza-ordine")
public class JSONVisualizzaOrdini extends HttpServlet {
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

        Ordini o = new Ordini();

        try {
            o = qs.getOrdiniById(Integer.parseInt(nome));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(o == null){
            response.getWriter().write("[]");
        }else{
            response.getWriter().append("[");
            response.getWriter().append(o.toJSON());
            response.getWriter().append("]");
        }
    }
}
