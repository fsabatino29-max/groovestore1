package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.MD5;
import model.bean.Utente;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "LoginServlet", value = "/login-servlet")
public class LoginServlet extends HttpServlet {

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Riprendo i parametri dalla form
        String email = req.getParameter("username");
        String password = req.getParameter("password");
        //System.out.println("Email: " + email);
        //System.out.println("Pass: " + password);

        //Istanzio la connessione e riprendo tutti gli utenti
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);

        ArrayList<Utente> utenti = new ArrayList<>();

        try {
            utenti = qs.getAllUtente();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        //Setto l'utente in sessione e lo reindirizzo ad una pagina
        String address = "";
        for (Utente u : utenti) {
            //System.out.println(u.toString());
            //Se l'utente è l'admin allora setto la sessione dell'admin
            if ((email.equals("Admin")) && (password.equals("Admin1234"))) {
                address = "./index.jsp";
                HttpSession session = req.getSession(true);
                session.setAttribute("admin", new Utente(u.getNome(), u.getCognome(), u.getEmail(), MD5.crypt(u.getPass()), u.getData_nascita(), u.getTelefono(), u.getCitta(), u.getVia(), u.getCap(), u.getProvincia()));
                req.setAttribute("message","Login effettuato con successo");
                req.setAttribute("type","success");
                break;
            } else {
                //controlliamo se l'utente è un cliente
                if ((email.equals(u.getEmail())) && (password.equals(u.getPass()))) {
                    address = "./index.jsp";
                    HttpSession session = req.getSession(true);
                    Utente utenteSessione = new Utente(u.getNome(), u.getCognome(), u.getEmail(), MD5.crypt(u.getPass()), u.getData_nascita(), u.getTelefono(), u.getCitta(), u.getVia(), u.getCap(), u.getProvincia());
                    utenteSessione.setId(u.getId());
                    session.setAttribute("utente", utenteSessione);

                    req.setAttribute("message","Login effettuato con successo <br>" +
                            "Benvenuto " + u.getNome());
                    req.setAttribute("type","success");
                    break;
                } else {
                    //utente non presente non database
                    address = "./login.jsp";
                    req.setAttribute("message","Username o password errati");
                    req.setAttribute("type","fail");
                }
            }
        }

        //System.out.println("Address : " + address);

        RequestDispatcher dispatcher = req.getRequestDispatcher(address);
        dispatcher.forward((ServletRequest) req, (ServletResponse) resp);

    }
}
