package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.bean.Utente;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet(name = "ModificaAreaRiservataServlet",
        value = "/areaRiservata-modifica-servlet")
public class ModificaAreaRiservataServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        /* 1. Verifica sessione --------------------------- */
        HttpSession session = req.getSession(false);
        Utente logged = (session != null) ?
                (Utente) session.getAttribute("utente") : null;

        if (logged == null) {
            req.setAttribute("message", "Sessione scaduta, effettua nuovamente il login");
            req.setAttribute("type", "fail");
            req.getRequestDispatcher("./login.jsp").forward(req, resp);
            return;
        }

        /* 2. Leggi i parametri dal form ------------------- */
        String nome      = req.getParameter("nome");
        String cognome   = req.getParameter("cognome");
        String telefono  = req.getParameter("telefono");
        String via       = req.getParameter("via");
        String cap       = req.getParameter("cap");
        String provincia = req.getParameter("provincia");
        String citta     = req.getParameter("citta");
        String nascita   = req.getParameter("data_nascita");
        String email     = logged.getEmail();

        if (nascita == null || nascita.isBlank()) {
            nascita = logged.getData_nascita();   // evita NULL
        }

        /* 3. Aggiorna il DB ------------------------------ */
        Connessione c = new Connessione();
        String sql =
                "UPDATE utente SET nome=?, cognome=?, telefono=?, via=?, cap=?, " +
                        "provincia=?, citta=?, Data_Nascita=? WHERE email=?";

        try (Connection conn = c.connessione();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome);
            ps.setString(2, cognome);
            ps.setString(3, telefono);
            ps.setString(4, via);
            ps.setString(5, cap);
            ps.setString(6, provincia);
            ps.setString(7, citta);
            ps.setString(8, nascita);
            ps.setString(9, email);

            int row = ps.executeUpdate();
            if (row == 1) {
                /* 4. Aggiorna l’oggetto utente in sessione ---- */
                logged.setNome(nome);
                logged.setCognome(cognome);
                logged.setTelefono(telefono);
                logged.setVia(via);
                logged.setCap(cap);
                logged.setProvincia(provincia);
                logged.setCitta(citta);
                logged.setData_nascita(nascita);
                session.setAttribute("utente", logged);

                req.setAttribute("message", "Profilo aggiornato con successo!");
                req.setAttribute("type", "success");
            } else {
                req.setAttribute("message", "Errore: nessuna riga modificata");
                req.setAttribute("type", "fail");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("message", "Errore di database");
            req.setAttribute("type", "fail");
        }

        /* 5. Torna all’area riservata ------------------- */
        RequestDispatcher dispatcher = req.getRequestDispatcher("./areaRiservataUtente.jsp");
        dispatcher.forward(req, resp);
    }

    /* doGet: reindirizza a GET “normale” */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect("area-riservata-servlet");  // o pagina che mostra il profilo
    }
}

