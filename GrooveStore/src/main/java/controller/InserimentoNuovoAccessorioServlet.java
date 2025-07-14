package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Accessorio;
import model.bean.Produrre2;
import model.bean.Vinile;
import model.query.QueryInsert;
import model.query.QuerySelect;
import model.sql.Connessione;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "InserimentoNuovoAccessorioServlet",value = "/inserimento-nuovo-accessorio-servlet")
public class InserimentoNuovoAccessorioServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Riprendo i paramentri dalla form
        String nome = req.getParameter("nome");
        double prezzo = Double.parseDouble(req.getParameter("prezzo"));
        int quantita = Integer.parseInt(req.getParameter("quantita"));
        String descrizione = req.getParameter("descrizione");
        String img1 = req.getParameter("img1");

        //istanza della connessione
        Connessione c = new Connessione();
        Connection conn = c.connessione();
        QuerySelect qs = new QuerySelect(conn);
        QueryInsert qi = new QueryInsert(conn);

        Accessorio acc = new Accessorio(nome,prezzo,quantita,descrizione,img1);

        ArrayList<Accessorio> accs = new ArrayList<>();
        try {
            accs = qs.getAllAccessorio();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String address = "areaRiservataAdmin.jsp?view=InserimentoAccessorio";
        boolean flag = true;
        for(Accessorio a : accs){
            if(a.getNome().equals(acc.getNome())){
                flag = false;
                req.setAttribute("message","Accessorio gia presente nel database");
                req.setAttribute("type","fail");
                break;
            }
        }

        if(flag){
            qi.insertAccessorio(acc);
            req.setAttribute("message","Accessorio aggiunto correttamente");
            req.setAttribute("type","success");
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher(address);
        dispatcher.forward(req,resp);
    }
}



