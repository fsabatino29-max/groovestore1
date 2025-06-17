package model.query;

import model.bean.*;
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

    public Utente getUtenteById(int id) throws SQLException {
        String query = "SELECT * FROM Utente WHERE Id_Utente = " + id;
        ResultSet rs = select.select(query);
        Utente u = new Utente();

        if (rs.next()) {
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
        ArrayList<Utente> utenti = new ArrayList<>();

        while (rs.next()) {
            Utente u = new Utente(rs.getString(2), rs.getString(3), rs.getString(4),
                    rs.getString(5), rs.getString(6), rs.getString(7),
                    rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11));
            u.setId(rs.getInt(1));
            utenti.add(u);
        }

        return utenti;
    }

    public Accessorio getAccessorioById(int id) throws SQLException {
        String query = "SELECT * FROM Accessorio WHERE Id_Accessorio = " + id;
        ResultSet rs = select.select(query);
        Accessorio a = new Accessorio();

        if (rs.next()) {
            a.setId(rs.getInt(1));
            a.setNome(rs.getString(2));
            a.setPrezzo(rs.getDouble(3));
            a.setQuantita(rs.getInt(4));
            a.setDescrizione(rs.getString(5));
            a.setImmagine1(rs.getString(6));
        }

        return a;
    }

    public ArrayList<Accessorio> getAllAccessorio() throws SQLException {
        String query = "SELECT * FROM Accessorio";
        ResultSet rs = select.select(query);
        ArrayList<Accessorio> accessori = new ArrayList<>();

        while (rs.next()) {
            Accessorio a = new Accessorio(rs.getString(2), rs.getDouble(3), rs.getInt(4),
                    rs.getString(5), rs.getString(6));
            a.setId(rs.getInt(1));
            accessori.add(a);
        }

        return accessori;
    }

    public Artisti getArtistiById(int id) throws SQLException {
        String query = "SELECT * FROM Artisti WHERE Id_Artista = " + id;
        ResultSet rs = select.select(query);
        Artisti a = new Artisti();

        if (rs.next()) {
            a.setId(rs.getInt(1));
            a.setNome(rs.getString(2));
            a.setNazionalita(rs.getString(3));
            a.setGenere(rs.getString(4));
            a.setGiorno_nascita(rs.getInt(5));
            a.setMese_nascita(rs.getInt(6));
            a.setAnno_nascita(rs.getInt(7));
            a.setDescrizione(rs.getString(8));
            a.setImmagine1(rs.getString(9));
            a.setImmagine2(rs.getString(10));
        }

        return a;
    }

    public ArrayList<Artisti> getAllArtisti() throws SQLException {
        String query = "SELECT * FROM Artisti";
        ResultSet rs = select.select(query);
        ArrayList<Artisti> artisti = new ArrayList<>();

        while (rs.next()) {
            Artisti a = new Artisti(rs.getString(2), rs.getString(3), rs.getString(4),
                    rs.getInt(5), rs.getInt(6), rs.getInt(7),
                    rs.getString(8), rs.getString(9), rs.getString(10));
            a.setId(rs.getInt(1));
            artisti.add(a);
        }

        return artisti;
    }

    public Cd getCdById(int id) throws SQLException {
        String query = "SELECT * FROM Cd WHERE Id_Cd = " + id;
        ResultSet rs = select.select(query);
        Cd c = new Cd();

        if (rs.next()) {
            c.setId(rs.getInt(1));
            c.setGenere(rs.getString(2));
            c.setNome(rs.getString(3));
            c.setPrezzo(rs.getDouble(4));
            c.setQuantita(rs.getInt(5));
            c.setImmagine1(rs.getString(6));
            c.setImmagine2(rs.getString(7));
        }

        return c;
    }

    public ArrayList<Cd> getAllCd() throws SQLException {
        String query = "SELECT * FROM Cd";
        ResultSet rs = select.select(query);
        ArrayList<Cd> cds = new ArrayList<>();

        while (rs.next()) {
            Cd c = new Cd(rs.getString(2), rs.getString(3), rs.getDouble(4),
                    rs.getInt(5), rs.getString(6), rs.getString(7));
            c.setId(rs.getInt(1));
            cds.add(c);
        }

        return cds;
    }

    public Ordini getOrdiniById(int id) throws SQLException {
        String query = "SELECT * FROM Ordini WHERE Codice_Ordine = " + id;
        ResultSet rs = select.select(query);
        Ordini o = new Ordini();

        if (rs.next()) {
            o.setCodiceOrdine(rs.getInt(1));
            o.setIdCarrello(rs.getInt(2));
            o.setIdUtente(rs.getInt(3));
            o.setDataOrdine(rs.getString(4));
            o.setStato(rs.getString(5));
            o.setMetodoPagamento(rs.getString(6));
            o.setTotale(rs.getDouble(7));
        }

        return o;
    }

    public ArrayList<Ordini> getAllOrdini() throws SQLException {
        String query = "SELECT * FROM Ordini";
        ResultSet rs = select.select(query);
        ArrayList<Ordini> ordini = new ArrayList<>();

        while (rs.next()) {
            Ordini o = new Ordini(rs.getInt(1), rs.getString(4),
                    rs.getString(5), rs.getString(6), rs.getDouble(7));
            o.setIdCarrello(rs.getInt(2));
            o.setIdUtente(rs.getInt(3));
            ordini.add(o);
        }

        return ordini;
    }

    public Vinile getVinileById(int id) throws SQLException {
        String query = "SELECT * FROM Vinile WHERE Id_Vinile = " + id;
        ResultSet rs = select.select(query);
        Vinile v = new Vinile();

        if (rs.next()) {
            v.setId(rs.getInt(1));
            v.setGenere(rs.getString(2));
            v.setNome(rs.getString(3));
            v.setPrezzo(rs.getDouble(4));
            v.setQuantita(rs.getInt(5));
            v.setImmagine1(rs.getString(6));
        }

        return v;
    }

    public ArrayList<Vinile> getAllVinile() throws SQLException {
        String query = "SELECT * FROM Vinile";
        ResultSet rs = select.select(query);
        ArrayList<Vinile> vinili = new ArrayList<>();

        while (rs.next()) {
            Vinile v = new Vinile(rs.getString(2), rs.getString(3), rs.getDouble(4),
                    rs.getInt(5), rs.getString(6));
            v.setId(rs.getInt(1));
            vinili.add(v);
        }

        return vinili;
    }

    public ArrayList<CardHome> getVinileArtista() throws SQLException {
        String query = "SELECT A.Nome_Artista,V.Nome,V.Genere,V.Prezzo,V.Quantita,V.Immagine1 " +
                "FROM artisti as A INNER JOIN produrre2 as p on A.Id_Artista = p.Id_Artista " +
                "INNER JOIN vinile as v on p.Id_vinile = v.Id_vinile";

        ResultSet rs = select.select(query);
        ArrayList<CardHome> cards = new ArrayList<>();

        while (rs.next()){
            CardHome ch = new CardHome();
            ch.setNomeArtista(rs.getString(1));
            ch.setNomeVinile(rs.getString(2));
            ch.setGenereVinile(rs.getString(3));
            ch.setPrezzo(rs.getDouble(4));
            ch.setQuantita(rs.getInt(5));
            ch.setImmagine1(rs.getString(6));

            cards.add(ch);
        }

        return cards;
    }

}
