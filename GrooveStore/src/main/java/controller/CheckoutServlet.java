package controller;

import com.mysql.cj.Session;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.*;
import model.query.QueryDelete;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.query.QueryUpdate;
import model.sql.Connessione;

import javax.print.attribute.standard.JobOriginatingUserName;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

@WebServlet(name = "CheckoutServlet", value = "/checkout-servlet")
public class CheckoutServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryInsert qi = new QueryInsert(conn);
        QueryUpdate qu = new QueryUpdate(conn);
        QueryDelete qd = new QueryDelete(conn);

        int size = Integer.parseInt(req.getParameter("size"));
        String[] tipoIds = req.getParameterValues("tipoId");
        String[] valueIds = req.getParameterValues("valoreId");
        String[] qtas = req.getParameterValues("quantita");
        String[] nomiProdottos = req.getParameterValues("nomiProdotto");
        String[] prezzos = req.getParameterValues("prezzo");
        double totale = Double.parseDouble(req.getParameter("totale"));

        HttpSession session = req.getSession();
        Utente u = (Utente) session.getAttribute("utente");
        int idUtente = 0;
        try {
            idUtente = qs.getIdUtenteSession(u).getId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        //CREAZIONE DELL'ORDINE E AGGIORNAMENTO DEI VALORI NEL DB
        String dataOggi = "";
        GregorianCalendar data = new GregorianCalendar();
        dataOggi =  data.get(GregorianCalendar.DAY_OF_MONTH)  + "/" + (data.get(GregorianCalendar.MONTH) + 1) + "/" + data.get(GregorianCalendar.YEAR);

        Ordini o = new Ordini(idUtente-1,idUtente,dataOggi,"Accettato","Carta di credito",totale);
        qi.insertOrdini(o);

        for (int i = 0; i < size; i++) {
            if (tipoIds[i].equals("idCd")) {
                Cd cd = new Cd();
                try {
                    cd = qs.getCdByNome(nomiProdottos[i]);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                qu.updateCdOrdine((cd.getQuantita() - Integer.parseInt(qtas[i])), Integer.parseInt(valueIds[i]));
            } else if (tipoIds[i].equals("idVinile")) {
                Vinile v = new Vinile();
                try {
                    v = qs.getVinileByName(nomiProdottos[i]);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                qu.updateVinileOridine((v.getQuantita() - Integer.parseInt(qtas[i])), Integer.parseInt(valueIds[i]));
            } else if (tipoIds[i].equals("idAccessorio")) {
                Accessorio acc = new Accessorio();
                try {
                    acc = qs.getAccessorioByName(nomiProdottos[i]);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                qu.updateAccessorioOrdine((acc.getQuantita() - Integer.parseInt(qtas[i])), Integer.parseInt(valueIds[i]));
            }
        }

        //TENERE TRACCIA DEGLI OGGETTI ACQUISTATI
        int idArchivioLast = 0;
        int idArchivio = 0;
        try {
            ArrayList<CarrelloContenereProdotti> ccps = qs.getAllArchivio();
            if(ccps.isEmpty()){
                idArchivioLast = 0;
            }else {
                idArchivioLast = qs.getAllArchivio().getLast().getId();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        if(idArchivioLast == 0){
             idArchivio = 1;
        }else{
            idArchivio = idArchivioLast + 1;
        }

        for (int i = 0; i < size; i++) {
            CarrelloContenereProdotti ccp = new CarrelloContenereProdotti();
            ccp.setId(idArchivio);

            int codiceOrdine = 0;
            try {
                codiceOrdine = qs.getAllOrdini().getLast().getCodiceOrdine();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            ccp.setCodiceOrdine(codiceOrdine);
            ccp.setIdCarrello(idUtente-1);
            ccp.setIdUtente(idUtente);
            ccp.setIdProdotto(Integer.parseInt(valueIds[i]));
            ccp.setTipo(tipoIds[i]);
            ccp.setNomeProdotto(nomiProdottos[i]);
            ccp.setQtaProdotto(Integer.parseInt(qtas[i]));
            ccp.setPrezzoProdotto(Double.parseDouble(prezzos[i]));

            qi.insertArchivio(ccp);
        }

        //SVUOTARE IL CARRELLO
        try {
            qd.deleteContenere1Carrello(idUtente);
            qd.deleteContenere2Carrello(idUtente);
            qd.deleteContenere3Carrello(idUtente);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("index.jsp");
        dispatcher.forward(req,resp);
    }
}
