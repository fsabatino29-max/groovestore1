package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Ordini;
import model.query.QueryUpdate;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;

@WebServlet(name = "UpdateOrdini",value = "/update-ordini")
public class UpdateOrdini extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QueryUpdate qu = new QueryUpdate(conn);

        int codiceOrdine = Integer.parseInt(req.getParameter("codiceOrdine"));
        int idUtente = Integer.parseInt(req.getParameter("idUtente"));
        int idCarrello = Integer.parseInt(req.getParameter("idCarrello"));
        String stato = req.getParameter("stato");
        String metodo = req.getParameter("metodo");
        String data = req.getParameter("data");
        double totale = Double.parseDouble(req.getParameter("totale"));

        qu.updateOrdini(codiceOrdine,stato);

        RequestDispatcher dispatcher = req.getRequestDispatcher("areaRiservataAdmin.jsp?view=ModificaOrdine");
        dispatcher.forward(req, resp);
    }
}

