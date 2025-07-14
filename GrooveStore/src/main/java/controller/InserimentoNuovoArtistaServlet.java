package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Artisti;
import model.bean.Utente;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "InserimentoNuovoArtistaServlet", value = "/inserimento-nuovo-artista-servlet")
public class InserimentoNuovoArtistaServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Riprendo i paramentri dalla form
        String nome = req.getParameter("nome");
        String nazionalita = req.getParameter("nazionalita");
        String genere = req.getParameter("genere");
        int giorno = Integer.parseInt(req.getParameter("giorno"));
        int mese = Integer.parseInt(req.getParameter("mese"));
        int anno = Integer.parseInt(req.getParameter("anno"));
        String descrizione = req.getParameter("descrizione");
        String img1 = req.getParameter("img1");
        String img2 = req.getParameter("img2");

        //istanza della connessione
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryInsert qi = new QueryInsert(conn);

        Artisti a = new Artisti(nome,nazionalita,genere,giorno,mese,anno,descrizione,img1,img2);

        ArrayList<Artisti> artisti = new ArrayList<>();
        try {
            artisti = qs.getAllArtisti();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String address = "areaRiservataAdmin.jsp?view=InserimentoArtista";;
        boolean flag = true;
        for(Artisti art : artisti){
            if(art.getNome().equals(a.getNome())){
                flag = false;
                req.setAttribute("message","Artista gia presente nel database");
                req.setAttribute("type","fail");
                break;
            }
        }

        if(flag){
            qi.insertArtisti(a);
            req.setAttribute("message","Artista aggiunto correttamente");
            req.setAttribute("type","success");
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher(address);
        dispatcher.forward(req,resp);
    }
}
