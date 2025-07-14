package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Accessorio;
import model.bean.Artisti;
import model.query.QueryDelete;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "DeleteArtista", value = "/delete-artista")
public class DeleteArtista extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QueryDelete qd = new QueryDelete(conn);

        int idArtista = Integer.parseInt(req.getParameter("artisti"));
        Artisti a = new Artisti();
        try {
            a = qd.deleteArtista(idArtista);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        req.setAttribute("message","Artista eliminato con successo");
        req.setAttribute("type","success");


        RequestDispatcher dispatcher = req.getRequestDispatcher("areaRiservataAdmin.jsp?view=EliminaArtista");
        dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
    }
}

