package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Vinile;
import model.query.QueryDelete;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "DeleteVinile", value = "/delete-vinile")
public class DeleteVinile extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryDelete qd = new QueryDelete(conn);


        int idVinile = Integer.parseInt(req.getParameter("idVinile"));
        Vinile v = new Vinile();
        try {
            v = qd.deleteVinile(idVinile);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(req.getParameter("path").equals("visualizzaArtisti.jsp")){
            int idArtista = Integer.parseInt(req.getParameter("idArtista")) + 1;
            RequestDispatcher dispatcher = req.getRequestDispatcher("./"+req.getParameter("path") +"?id_artista="+idArtista);
            dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
        }else if(req.getParameter("path").equals("visualizzaVinile.jsp")){
            RequestDispatcher dispatcher = req.getRequestDispatcher(req.getParameter("path-prev"));
            dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
        }else{
            RequestDispatcher dispatcher = req.getRequestDispatcher(req.getParameter("path"));
            dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
        }
    }
}
