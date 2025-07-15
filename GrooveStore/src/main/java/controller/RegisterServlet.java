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
import model.bean.MD5;
import model.bean.Utente;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import javax.management.Query;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "RegisterServlet", value = "/register-servlet")
public class RegisterServlet extends HttpServlet {

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req,resp);
    }

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Riprendo i paramentri dalla form
        String nome = req.getParameter("nome");
        String cognome = req.getParameter("cognome");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String compleanno = req.getParameter("compleanno");
        String telefono = req.getParameter("telefono");
        String citta = req.getParameter("citta");
        String via = req.getParameter("via");
        String cap = req.getParameter("cap");
        String provincia = req.getParameter("provincia");

        //stampa di controllo che i parametri venghino presi correttamente
       /*
        System.out.println("Nome : " + nome);
        System.out.println("Cognome : " + cognome);
        System.out.println("Email : " + email);
        System.out.println("Password : " + password);
        System.out.println("Compleanno : " + compleanno);
        System.out.println("Telefono : " + telefono);
        System.out.println("Citta : " + citta);
        System.out.println("Via : " + via);
        System.out.println("Cap : " + cap);
        System.out.println("Provincia : " + provincia);
        */

        //istanza della connessione
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryInsert qi = new QueryInsert(conn);

        //creiamo il nuovo utente da aggiungere e lo aggiungiamo nel caso in cui l'utente non si trovi già nella db
        Utente u = new Utente(nome,cognome,email,password,compleanno,telefono,citta,via,cap,provincia);
        ArrayList<Utente> utenti = new ArrayList<>();
        try {
            utenti = qs.getAllUtente();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String address = "";
        boolean flag = true;
        for(Utente utente: utenti){
            if((email.equals(utente.getEmail()))){
                address = "./login.jsp";
                req.setAttribute("message","Utente già registrato");
                req.setAttribute("type","wrong");
                flag = false;
                break;
            }else{
                address = "./index.jsp";
            }
        }

        if(flag) {
            qi.insertUtente(u);
            HttpSession session = req.getSession(true);
            session.setAttribute("utente", u);
            req.setAttribute("message","Utente creato con successo<br>" +
                    "Benvenuto " + u.getNome());
            req.setAttribute("type","success");
        }

        //Reinderizziamo in base al caso
        //System.out.println("Address : " + address);
        RequestDispatcher dispatcher = req.getRequestDispatcher(address);
        dispatcher.forward((ServletRequest) req, (ServletResponse) resp);
    }
}
