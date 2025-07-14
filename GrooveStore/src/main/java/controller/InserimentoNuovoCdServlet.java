package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Artisti;
import model.bean.Cd;
import model.bean.Produrre1;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "InserimentoNuovoCdServlet", value = "/inserimento-nuovo-cd-servlet")
public class InserimentoNuovoCdServlet extends HttpServlet {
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
        String img2 = req.getParameter("img2");
        int idArtista = Integer.parseInt(req.getParameter("artisti"));

        //istanza della connessione
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryInsert qi = new QueryInsert(conn);

        Cd cd = new Cd(genere, nome,prezzo,quantita,img1,img2);

        ArrayList<Cd> cds = new ArrayList<>();
        try {
            cds = qs.getAllCd();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String address = "areaRiservataAdmin.jsp?view=InserimentoCd";;
        boolean flag = true;
        for(Cd cc : cds){
            if(cc.getNome().equals(cd.getNome())){
                flag = false;
                req.setAttribute("message","Cd gia presente nel database");
                req.setAttribute("type","fail");
                break;
            }
        }

        if(flag){
            qi.insertCd(cd);

            int idCd = 0;
            try {
                idCd = qs.getAllCd().getLast().getId();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            Produrre1 p1 = new Produrre1(idCd,idArtista);
            qi.insertProdurre1(p1);
            req.setAttribute("message","Cd aggiunto correttamente");
            req.setAttribute("type","success");
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher(address);
        dispatcher.forward(req,resp);
    }
}

