package model.query;

import model.bean.Utente;
import model.sql.SelectMYSQL;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class QuerySelect {
    private Connection conn;
    private SelectMYSQL select;


    public QuerySelect(Connection conn) {
        this.conn = conn;
        this.select = new SelectMYSQL(conn);
    }

    public Utente getUtenteByid(int id) throws SQLException {
        String query = "SELECT * FROM Utente WHERE Id_Utente = " + id;
        ResultSet rs = select.select(query);
        Utente u = new Utente();

        while(rs.next()) {
            u.setId(rs.getInt(1));
            u.setNome(rs.getString(2));
            u.setCognome(rs.getString(3));
            u.setEmail(rs.getString(4));
            u.setPass(rs.getString(5));
            u.setData_nascita(rs.getString(6));
            u.setTelefono(rs.getString(7));
            u.setCitta(rs.getString(8));
            u.setVia(rs.getString(9));
            u.setCap(rs.getString(10));
            u.setProvincia(rs.getString(11));
        }

        return u;
    }

    public ArrayList<Utente> getAllUtente() throws SQLException {
        String query = "SELECT * FROM Utente";
        ResultSet rs = select.select(query);
        ArrayList<Utente> utenti= new ArrayList<Utente>();

        while (rs.next()){
            Utente u = new Utente(rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getString(6),
                    rs.getString(7),
                    rs.getString(8),
                    rs.getString(9),
                    rs.getString(10),
                    rs.getString(11));

            utenti.add(u);
        }

        return utenti;
    }



}
