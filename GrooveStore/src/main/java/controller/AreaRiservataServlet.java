package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.bean.Utente;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "AreaRiservataServlet", value = "/area-riservata-servlet")
public class AreaRiservataServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String address;

        // verifica sessione
        HttpSession session = req.getSession(false);
        Utente logged = null;

        if (session != null) {
            logged = (Utente) (session.getAttribute("utente") != null ?
                    session.getAttribute("utente") :
                    session.getAttribute("admin"));
        }

        if (logged == null) {
            address = "./login.jsp";
            req.setAttribute("message", "Devi effettuare il login per accedere all’area riservata");
            req.setAttribute("type", "fail");
        } else {

            // connessione e fetch utente dal DB
            Connessione c = new Connessione();
            try (Connection conn = c.connessione()) {

                QuerySelect qs = new QuerySelect(conn);
                Utente uDB = qs.getUtenteByEmail(logged.getEmail());

                if (uDB != null) {
                    // Metto in request gli attributi da usare nella JSP
                    req.setAttribute("Nome",        uDB.getNome());
                    req.setAttribute("Cognome",     uDB.getCognome());
                    req.setAttribute("Telefono",    uDB.getTelefono());
                    req.setAttribute("Via",         uDB.getVia());
                    req.setAttribute("Citta",       uDB.getCitta());
                    req.setAttribute("CAP",         uDB.getCap());
                    req.setAttribute("Provincia",   uDB.getProvincia());
                    req.setAttribute("Email",       uDB.getEmail());
                    req.setAttribute("Data di nascita", uDB.getData_nascita());

                    address = "./areaRiservataUtente.jsp";
                } else {
                    address = "./login.jsp";
                    req.setAttribute("message", "Impossibile recuperare i tuoi dati");
                    req.setAttribute("type", "fail");
                }

            } catch (SQLException e) {
                e.printStackTrace();
                address = "./error.jsp";
                req.setAttribute("message", "Errore di connessione al database");
                req.setAttribute("type", "fail");
            }
        }

        // Forward
        RequestDispatcher dispatcher = req.getRequestDispatcher(address);
        dispatcher.forward(req, resp);
    }
}

