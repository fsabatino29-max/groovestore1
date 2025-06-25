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
import model.bean.Selezionare1;
import model.bean.Selezionare2;
import model.bean.Utente;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "PreferitiServletCd", value ="/preferiti-servlet-cd")
public class PreferitiServletCd extends HttpServlet{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getParameter("path");
        String nomeCd = req.getParameter("nomeCd");

        //Istanzio la connessione e riprendo tutti gli utenti
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryInsert qi = new QueryInsert(conn);

        //Riprendo l'utente in sessione
        HttpSession session = req.getSession();
        Utente u = (Utente) session.getAttribute("utente");

        //Riprendere il cd
        int idCd = Integer.parseInt(req.getParameter("idCd"));


        //selezioniamo l'id dell'utente
        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Selezionare1 s1 = new Selezionare1(idUtente, idCd,true);
        qi.insertSelezionare1(s1);

        if(path.equals("visualizzaCd.jsp")){
            RequestDispatcher dispatcher = req.getRequestDispatcher("./"+path+"?nomeCd="+nomeCd);
            dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
        }else if(path.equals("null")){
            RequestDispatcher dispatcher = req.getRequestDispatcher("./cd.jsp");
            dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
        }
    }
}
