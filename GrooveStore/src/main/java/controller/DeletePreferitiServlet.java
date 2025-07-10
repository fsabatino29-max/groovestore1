package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.CardHome;
import model.bean.Selezionare2;
import model.bean.Utente;
import model.bean.Vinile;
import model.query.QueryDelete;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "DeletePreferitiServlet",value = "/delete-preferiti-servlet")
public class DeletePreferitiServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getParameter("path");
        String nomeVinile = req.getParameter("nomeVinile");

        //Istanzio la connessione e riprendo tutti gli utenti
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryDelete qd = new QueryDelete(conn);

        //Riprendo l'utente in sessione
        HttpSession session = req.getSession();
        Utente u = (Utente) session.getAttribute("utente");

        //Riprendere il vinile
        int idVinile = Integer.parseInt(req.getParameter("idVinile"));

        //selezioniamo l'id dell'utente
        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Selezionare2 s2 = qd.deleteSelezionare2(idUtente,idVinile);

        if(path.equals("index.jsp")){
            RequestDispatcher dispatcher = req.getRequestDispatcher("./");
            dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
        }else if(path.equals("null")){
            RequestDispatcher dispatcher = req.getRequestDispatcher("./vinile.jsp");
            dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
        }else if(path.equals("visualizzaVinile.jsp")){
            RequestDispatcher dispatcher = req.getRequestDispatcher("./"+path +"?nomeVinile"+nomeVinile);
            dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
        }
    }
}
