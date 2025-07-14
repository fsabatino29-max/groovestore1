package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Cd;
import model.bean.Produrre1;
import model.bean.Produrre2;
import model.bean.Vinile;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "InserimentoNuovoVinileServlet", value = "/inserimento-nuovo-vinile-servlet")
public class InserimentoNuovoVinileServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Riprendo i paramentri dalla form
        String nome = req.getParameter("nome");
        String genere = req.getParameter("genere");
        double prezzo = Double.parseDouble(req.getParameter("prezzo"));
        int quantita = Integer.parseInt(req.getParameter("quantita"));
        String img1 = req.getParameter("img1");
        int idArtista = Integer.parseInt(req.getParameter("artisti"));

        //istanza della connessione
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryInsert qi = new QueryInsert(conn);

        Vinile vin = new Vinile(genere,nome,prezzo,quantita,img1);

        ArrayList<Vinile> vins = new ArrayList<>();
        try {
            vins = qs.getAllVinile();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String address = "areaRiservataAdmin.jsp?view=InserimentoVinile";
        boolean flag = true;
        for(Vinile v : vins){
            if(v.getNome().equals(vin.getNome())){
                flag = false;
                req.setAttribute("message","Vinile gia presente nel database");
                req.setAttribute("type","fail");
                break;
            }
        }

        if(flag){
            qi.insertVinile(vin);

            int idVinile = 0;
            try {
                idVinile = qs.getAllVinile().getLast().getId();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            Produrre2 p2 = new Produrre2(idVinile,idArtista);
            qi.insertProdurre2(p2);
            req.setAttribute("message","Vinile aggiunto correttamente");
            req.setAttribute("type","success");
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher(address);
        dispatcher.forward(req,resp);
    }
}


