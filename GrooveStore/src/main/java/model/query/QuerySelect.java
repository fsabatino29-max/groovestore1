package model.query;

import model.bean.*;
import model.sql.SelectMYSQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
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

    public Accessorio getAccessorioByName(String titolo) throws SQLException {
        String query = "SELECT * FROM Accessorio WHERE Nome = '" + titolo +"'";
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

    public Artisti getArtistiByName(String name) throws SQLException {
        String query = "SELECT * FROM Artisti WHERE Nome_Artista = '" + name + "'";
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

    public String getArtistiByCd(int idCd) throws SQLException {
        String query = "SELECT a.Nome_Artista FROM Cd as c " +
                "INNER JOIN Produrre1 as p1 on c.Id_cd = p1.Id_cd " +
                "INNER JOIN Artisti as a on p1.Id_Artista = a.Id_Artista " +
                "WHERE c.Id_cd = " + idCd;
        ResultSet rs = select.select(query);

        String nome = "";
        while (rs.next()){
            nome = rs.getString(1);
        }
        return nome;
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

    public Cd getCdByNome(String nome) throws SQLException {
        String query = "SELECT * FROM Cd WHERE Nome = '" + nome + "'";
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

    public Vinile getVinileByName(String titolo) throws SQLException {
        String query = "SELECT * FROM Vinile WHERE Nome = '" + titolo + "'";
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

    public ArrayList<Carrello> getAllCarrelli() throws SQLException {
        String query = "SELECT * FROM Carrello";
        ResultSet rs = select.select(query);
        ArrayList<Carrello> carrelli = new ArrayList<>();

        while (rs.next()) {
            Carrello v = new Carrello(rs.getInt(1), rs.getInt(2));
            carrelli.add(v);
        }

        return carrelli;
    }

    public ArrayList<Contenere1> getAllContenere1() throws SQLException {
        String query = "SELECT * FROM Contenere1";
        ResultSet rs = select.select(query);
        ArrayList<Contenere1> contenere1s = new ArrayList<>();

        while (rs.next()) {
            Contenere1 c1 = new Contenere1(rs.getInt(1),
                    rs.getInt(2),
                    rs.getInt(3),
                    rs.getInt(4));
            contenere1s.add(c1);
        }
        return contenere1s;
    }

    public ArrayList<Contenere2> getAllContenere2() throws SQLException {
        String query = "SELECT * FROM Contenere2";
        ResultSet rs = select.select(query);
        ArrayList<Contenere2> contenere2s = new ArrayList<>();

        while (rs.next()) {
            Contenere2 c1 = new Contenere2(rs.getInt(1),
                    rs.getInt(2),
                    rs.getInt(3),
                    rs.getInt(4));
            contenere2s.add(c1);
        }
        return contenere2s;
    }

    public ArrayList<Contenere3> getAllContenere3() throws SQLException {
        String query = "SELECT * FROM Contenere3";
        ResultSet rs = select.select(query);
        ArrayList<Contenere3> contenere3s = new ArrayList<>();

        while (rs.next()) {
            Contenere3 c1 = new Contenere3(rs.getInt(1),
                    rs.getInt(2),
                    rs.getInt(3),
                    rs.getInt(4));
            contenere3s.add(c1);
        }
        return contenere3s;
    }

    public ArrayList<Selezionare1> getAllSelezionare1() throws SQLException {
        String query = "SELECT * FROM selezionare1";
        ResultSet rs = select.select(query);
        ArrayList<Selezionare1> selezionare1s = new ArrayList<>();

        while (rs.next()) {
            Selezionare1 s1 = new Selezionare1(rs.getInt(1),
                    rs.getInt(2),
                    rs.getBoolean(3));
            selezionare1s.add(s1);
        }
        return selezionare1s;
    }

    public ArrayList<Selezionare2> getAllSelezionare2() throws SQLException {
        String query = "SELECT * FROM selezionare2";
        ResultSet rs = select.select(query);
        ArrayList<Selezionare2> selezionare2s = new ArrayList<>();

        while (rs.next()) {
            Selezionare2 s2 = new Selezionare2(rs.getInt(1),
                    rs.getInt(2),
                    rs.getBoolean(3));
            selezionare2s.add(s2);
        }
        return selezionare2s;
    }

    public ArrayList<Selezionare3> getAllSelezionare3() throws SQLException {
        String query = "SELECT * FROM selezionare3";
        ResultSet rs = select.select(query);
        ArrayList<Selezionare3> selezionare3s = new ArrayList<>();

        while (rs.next()) {
            Selezionare3 s3 = new Selezionare3(rs.getInt(1),
                    rs.getInt(2),
                    rs.getBoolean(3));
            selezionare3s.add(s3);
        }
        return selezionare3s;
    }

    public ArrayList<CardVinile> getVinileArtista() throws SQLException {
        String query = "SELECT A.Nome_Artista,V.Nome,V.Genere,V.Prezzo,V.Quantita,V.Immagine1 " +
                "FROM artisti as A INNER JOIN produrre2 as p on A.Id_Artista = p.Id_Artista " +
                "INNER JOIN vinile as v on p.Id_vinile = v.Id_vinile";

        ResultSet rs = select.select(query);
        ArrayList<CardVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardVinile cv = new CardVinile();
            cv.setNomeArtista(rs.getString(1));
            cv.setNomeVinile(rs.getString(2));
            cv.setGenereVinile(rs.getString(3));
            cv.setPrezzo(rs.getDouble(4));
            cv.setQuantita(rs.getInt(5));
            cv.setImmagine1(rs.getString(6));

            cards.add(cv);
        }

        return cards;
    }

    public ArrayList<CardHome> getVinileArtistaIndex() throws SQLException {
        String query = "SELECT A.Nome_Artista,V.Nome,V.Genere,V.Prezzo,V.Quantita,V.Immagine1 " +
                "FROM artisti as A INNER JOIN produrre2 as p on A.Id_Artista = p.Id_Artista " +
                "INNER JOIN vinile as v on p.Id_vinile = v.Id_vinile";

        ResultSet rs = select.select(query);
        ArrayList<CardHome> cards = new ArrayList<>();

        while (rs.next()) {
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

    public ArrayList<CardCd> getCdArtista() throws SQLException {
        String query = "SELECT a.Nome_Artista,c.Nome,c.Genere,c.Prezzo,c.Quantita,c.Immagine1,c.Immagine2 " +
                "FROM artisti as a INNER JOIN produrre1 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN cd as c on p.Id_cd = c.Id_cd";
        ResultSet rs = select.select(query);
        ArrayList<CardCd> cards = new ArrayList<>();

        while (rs.next()) {
            CardCd ch = new CardCd();
            ch.setNomeArtista(rs.getString(1));
            ch.setNomeCd(rs.getString(2));
            ch.setGenereCd(rs.getString(3));
            ch.setPrezzo(rs.getDouble(4));
            ch.setQuantita(rs.getInt(5));
            ch.setImmagine1(rs.getString(6));
            ch.setImmagine2(rs.getString(7));

            cards.add(ch);
        }

        return cards;
    }

    public Utente getIdUtenteSession(Utente u) throws SQLException {
        String query = "SELECT * FROM Utente WHERE Email= '" + u.getEmail() + "'";
        ResultSet rs = select.select(query);
        Utente u1 = new Utente();

        if (rs.next()) {
            u1.setId(rs.getInt(1));
            u1.setNome(rs.getString(2));
            u1.setCognome(rs.getString(3));
            u1.setEmail(rs.getString(4));
            u1.setPass(rs.getString(5));
            u1.setData_nascita(rs.getString(6));
            u1.setTelefono(rs.getString(7));
            u1.setCitta(rs.getString(8));
            u1.setVia(rs.getString(9));
            u1.setCap(rs.getString(10));
            u1.setProvincia(rs.getString(11));
        }

        return u1;
    }

    public int getIdVinileSession(Vinile v) throws SQLException {
        String query = "SELECT Id_Vinile FROM vinile WHERE Nome = '" + v.getNome() + "'";
        ResultSet rs = select.select(query);
        return rs.getInt(1);
    }

    public Vinile getVinileByCard(CardHome ch) throws SQLException {
        String query = "SELECT * FROM Vinile WHERE Nome = '" + ch.getNomeVinile() + "'";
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

    public Cd getCdByCard(CardCd ch) throws SQLException {
        String query = "SELECT * FROM cd WHERE Nome = '" + ch.getNomeCd() + "'";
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

    public Vinile getVinileByCard(CardVinile cv) throws SQLException {
        String query = "SELECT * FROM vinile WHERE Nome = '" + cv.getNomeVinile() + "'";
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

    public ArrayList<CardCd> getCardArtistaByName(String titolo) throws SQLException {
        String query = "SELECT a.Nome_Artista,c.Nome,c.Genere,c.Prezzo,c.Quantita,c.Immagine1,c.Immagine2 " +
                "FROM artisti as a INNER JOIN produrre1 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN cd as c on p.Id_cd = c.Id_cd " +
                "WHERE c.Nome LIKE '%" + titolo + "%'";
        ResultSet rs = select.select(query);
        ArrayList<CardCd> cards = new ArrayList<>();

        while (rs.next()) {
            CardCd ch = new CardCd();
            ch.setNomeArtista(rs.getString(1));
            ch.setNomeCd(rs.getString(2));
            ch.setGenereCd(rs.getString(3));
            ch.setPrezzo(rs.getDouble(4));
            ch.setQuantita(rs.getInt(5));
            ch.setImmagine1(rs.getString(6));
            ch.setImmagine2(rs.getString(7));

            cards.add(ch);
        }

        return cards;
    }

    public ArrayList<Accessorio> getAccessorioLikeName(String titolo) throws SQLException {
        String query = "SELECT * " +
                "FROM accessorio as a " +
                "WHERE a.Nome LIKE '%" + titolo + "%'";
        ResultSet rs = select.select(query);
        ArrayList<Accessorio> cards = new ArrayList<>();

        while (rs.next()) {
            Accessorio a = new Accessorio();
            a.setId(rs.getInt(1));
            a.setNome(rs.getString(2));
            a.setPrezzo(rs.getDouble(3));
            a.setQuantita(rs.getInt(4));
            a.setDescrizione(rs.getString(5));
            a.setImmagine1(rs.getString(6));

            cards.add(a);
        }

        return cards;
    }

    public ArrayList<CardVinile> getCardArtistaVinileLikeName(String titolo) throws SQLException {
        String query = "SELECT a.Nome_Artista,v.Nome,v.Genere,v.Prezzo,v.Quantita,v.Immagine1 " +
                "FROM artisti as a INNER JOIN produrre2 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN vinile as v on p.Id_vinile = v.Id_vinile " +
                "WHERE v.Nome LIKE '%" + titolo + "%'";
        ResultSet rs = select.select(query);
        ArrayList<CardVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardVinile cv = new CardVinile();
            cv.setNomeArtista(rs.getString(1));
            cv.setNomeVinile(rs.getString(2));
            cv.setGenereVinile(rs.getString(3));
            cv.setPrezzo(rs.getDouble(4));
            cv.setQuantita(rs.getInt(5));
            cv.setImmagine1(rs.getString(6));

            cards.add(cv);
        }

        return cards;
    }

    public ArrayList<CardVinile> getCardArtistaVinileByName(String titolo) throws SQLException {
        String query = "SELECT a.Nome_Artista,v.Nome,v.Genere,v.Prezzo,v.Quantita,v.Immagine1 " +
                "FROM artisti as a INNER JOIN produrre2 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN vinile as v on p.Id_vinile = v.Id_vinile " +
                "WHERE v.Nome = '" + titolo + "'";
        ResultSet rs = select.select(query);
        ArrayList<CardVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardVinile cv = new CardVinile();
            cv.setNomeArtista(rs.getString(1));
            cv.setNomeVinile(rs.getString(2));
            cv.setGenereVinile(rs.getString(3));
            cv.setPrezzo(rs.getDouble(4));
            cv.setQuantita(rs.getInt(5));
            cv.setImmagine1(rs.getString(6));

            cards.add(cv);
        }

        return cards;
    }

    public ArrayList<CardPreferiti> getCardPreferitiByName(String titolo,int idUtente) throws SQLException {
        String query = "SELECT a.Nome_Artista, cd.Nome, cd.Genere, cd.Prezzo, cd.Quantita,cd.Immagine1, cd.Immagine2, cd.Id_cd " +
                "FROM groovestore.cd AS cd " +
                "INNER JOIN groovestore.produrre1 AS p ON cd.Id_cd = p.Id_cd " +
                "INNER JOIN groovestore.artisti AS a ON p.Id_Artista = a.Id_Artista " +
                "WHERE cd.Nome LIKE '%"+titolo+"%'";

        ResultSet rs = select.select(query);
        ArrayList<CardPreferiti> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferiti cdf = new CardPreferiti();
            cdf.setNomeArtista(rs.getString(1));
            cdf.setNomeCd(rs.getString(2));
            cdf.setGenereCd(rs.getString(3));
            cdf.setPrezzo(rs.getDouble(4));
            cdf.setQuantita(rs.getInt(5));
            cdf.setImmagine1(rs.getString(6));
            cdf.setImmagine2(rs.getString(7));
            cdf.setIdUtente(idUtente);
            cdf.setIdCd(rs.getInt(8));
            cdf.setPreferito(false);

            cards.add(cdf);
        }

        return cards;
    }

    public ArrayList<CardPreferitiVinile> getCardPreferitiVinileByName(String titolo,int idUtente) throws SQLException {
        String query = "SELECT a.Nome_Artista, v.Nome, v.Genere, v.Prezzo, v.Quantita,v.Immagine1, v.Id_vinile " +
                "FROM vinile AS v " +
                "INNER JOIN produrre2 AS p ON v.Id_vinile = p.Id_vinile " +
                "INNER JOIN artisti AS a ON p.Id_Artista = a.Id_Artista " +
                "WHERE v.Nome LIKE '%"+titolo+"%'";

        ResultSet rs = select.select(query);
        ArrayList<CardPreferitiVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferitiVinile cdf = new CardPreferitiVinile();
            cdf.setNomeArtista(rs.getString(1));
            cdf.setNomeVinile(rs.getString(2));
            cdf.setGenereVinile(rs.getString(3));
            cdf.setPrezzo(rs.getDouble(4));
            cdf.setQuantita(rs.getInt(5));
            cdf.setImmagine1(rs.getString(6));
            cdf.setIdUtente(idUtente);
            cdf.setIdVinile(rs.getInt(7));
            cdf.setPreferito(false);

            cards.add(cdf);
        }

        return cards;
    }

    public ArrayList<CardPreferitiAccessorio> getCardPreferitiAccessorioByName(String titolo,int idUtente) throws SQLException {
        String query = "SELECT a.Nome, a.Prezzo, a.Quantita, a.Descrizione ,a.Immagine1, a.Id_accessorio " +
                "FROM accessorio AS a " +
                "WHERE a.Nome LIKE '%"+titolo+"%'";

        ResultSet rs = select.select(query);
        ArrayList<CardPreferitiAccessorio> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferitiAccessorio c = new CardPreferitiAccessorio();
            c.setNome(rs.getString(1));
            c.setPrezzo(rs.getDouble(2));
            c.setQuantita(rs.getInt(3));
            c.setDescrizione(rs.getString(4));
            c.setImmagine1(rs.getString(5));
            c.setIdUtente(idUtente);
            c.setIdAccessorio(rs.getInt(6));
            c.setPreferito(false);

            cards.add(c);
        }

        return cards;
    }

    public ArrayList<String> getDistinctAllGenere() throws SQLException {
        String query = "Select distinct Genere from cd";
        ResultSet rs = select.select(query);
        ArrayList<String> gen = new ArrayList<>();

        while (rs.next()){
            String s = rs.getString(1);
            gen.add(s);
        }
        return gen;
    }

    public ArrayList<String> getDistinctAllGenereVinile() throws SQLException {
        String query = "Select distinct Genere from Vinile";
        ResultSet rs = select.select(query);
        ArrayList<String> gen = new ArrayList<>();

        while (rs.next()){
            String s = rs.getString(1);
            gen.add(s);
        }
        return gen;
    }

    public ArrayList<CardCd> getCdByGenere(String genere) throws SQLException {
        String query = "SELECT a.Nome_Artista,c.Nome,c.Genere,c.Prezzo,c.Quantita,c.Immagine1,c.Immagine2 " +
                "FROM artisti as a INNER JOIN produrre1 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN cd as c on p.Id_cd = c.Id_cd " +
                "WHERE c.Genere = '" + genere + "'";
        ResultSet rs = select.select(query);
        ArrayList<CardCd> cards = new ArrayList<>();

        while (rs.next()) {
            CardCd ch = new CardCd();
            ch.setNomeArtista(rs.getString(1));
            ch.setNomeCd(rs.getString(2));
            ch.setGenereCd(rs.getString(3));
            ch.setPrezzo(rs.getDouble(4));
            ch.setQuantita(rs.getInt(5));
            ch.setImmagine1(rs.getString(6));
            ch.setImmagine2(rs.getString(7));

            cards.add(ch);
        }
        return cards;
    }

    public ArrayList<CardVinile> getVinileByGenere(String genere) throws SQLException {
        String query = "SELECT a.Nome_Artista,v.Nome,v.Genere,v.Prezzo,v.Quantita,v.Immagine1 " +
                "FROM artisti as a INNER JOIN produrre2 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN Vinile as v on p.Id_vinile = v.Id_Vinile " +
                "WHERE v.Genere = '" + genere + "'";
        ResultSet rs = select.select(query);
        ArrayList<CardVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardVinile cv = new CardVinile();
            cv.setNomeArtista(rs.getString(1));
            cv.setNomeVinile(rs.getString(2));
            cv.setGenereVinile(rs.getString(3));
            cv.setPrezzo(rs.getDouble(4));
            cv.setQuantita(rs.getInt(5));
            cv.setImmagine1(rs.getString(6));

            cards.add(cv);
        }
        return cards;
    }

    public ArrayList<CardCd> getCdByAllGenere() throws SQLException {
        String query = "SELECT a.Nome_Artista,c.Nome,c.Genere,c.Prezzo,c.Quantita,c.Immagine1,c.Immagine2 " +
                "FROM artisti as a INNER JOIN produrre1 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN cd as c on p.Id_cd = c.Id_cd ";
        ResultSet rs = select.select(query);
        ArrayList<CardCd> cards = new ArrayList<>();

        while (rs.next()) {
            CardCd ch = new CardCd();
            ch.setNomeArtista(rs.getString(1));
            ch.setNomeCd(rs.getString(2));
            ch.setGenereCd(rs.getString(3));
            ch.setPrezzo(rs.getDouble(4));
            ch.setQuantita(rs.getInt(5));
            ch.setImmagine1(rs.getString(6));
            ch.setImmagine2(rs.getString(7));

            cards.add(ch);
        }
        return cards;
    }


    public ArrayList<CardVinile> getVinileByAllGenere() throws SQLException {
        String query = "SELECT a.Nome_Artista,v.Nome,v.Genere,v.Prezzo,v.Quantita,v.Immagine1 " +
                "FROM artisti as a INNER JOIN produrre2 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN Vinile as v on p.Id_vinile = v.Id_Vinile ";
        ResultSet rs = select.select(query);
        ArrayList<CardVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardVinile cv = new CardVinile();
            cv.setNomeArtista(rs.getString(1));
            cv.setNomeVinile(rs.getString(2));
            cv.setGenereVinile(rs.getString(3));
            cv.setPrezzo(rs.getDouble(4));
            cv.setQuantita(rs.getInt(5));
            cv.setImmagine1(rs.getString(6));

            cards.add(cv);
        }
        return cards;
    }


    public ArrayList<CardPreferiti> getCardPreferitiAllGender(int idUtente) throws SQLException {
        String query = "SELECT a.Nome_Artista, cd.Nome, cd.Genere, cd.Prezzo, cd.Quantita,cd.Immagine1, cd.Immagine2, cd.Id_cd " +
                "FROM groovestore.cd AS cd " +
                "INNER JOIN groovestore.produrre1 AS p ON cd.Id_cd = p.Id_cd " +
                "INNER JOIN groovestore.artisti AS a ON p.Id_Artista = a.Id_Artista ";

        ResultSet rs = select.select(query);
        ArrayList<CardPreferiti> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferiti cdf = new CardPreferiti();
            cdf.setNomeArtista(rs.getString(1));
            cdf.setNomeCd(rs.getString(2));
            cdf.setGenereCd(rs.getString(3));
            cdf.setPrezzo(rs.getDouble(4));
            cdf.setQuantita(rs.getInt(5));
            cdf.setImmagine1(rs.getString(6));
            cdf.setImmagine2(rs.getString(7));
            cdf.setIdUtente(idUtente);
            cdf.setIdCd(rs.getInt(8));
            cdf.setPreferito(false);

            cards.add(cdf);
        }

        return cards;
    }

    public ArrayList<CardPreferitiVinile> getCardPreferitiVinileAllGender(int idUtente) throws SQLException {
        String query = "SELECT a.Nome_Artista, v.Nome, v.Genere, v.Prezzo, v.Quantita,v.Immagine1, v.Id_vinile " +
                "FROM vinile AS v " +
                "INNER JOIN produrre2 AS p ON v.Id_vinile = p.Id_vinile " +
                "INNER JOIN artisti AS a ON p.Id_Artista = a.Id_Artista ";

        ResultSet rs = select.select(query);
        ArrayList<CardPreferitiVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferitiVinile cdf = new CardPreferitiVinile();
            cdf.setNomeArtista(rs.getString(1));
            cdf.setNomeVinile(rs.getString(2));
            cdf.setGenereVinile(rs.getString(3));
            cdf.setPrezzo(rs.getDouble(4));
            cdf.setQuantita(rs.getInt(5));
            cdf.setImmagine1(rs.getString(6));
            cdf.setIdUtente(idUtente);
            cdf.setIdVinile(rs.getInt(7));
            cdf.setPreferito(false);

            cards.add(cdf);
        }

        return cards;
    }

    public ArrayList<Vinile> getCardViniliByArtistaId(int idArtista) throws SQLException {
        String sql = "SELECT v.Id_Vinile, v.Nome, v.Genere, v.Prezzo, v.Quantita,v.Immagine1 FROM vinile v JOIN produrre2 p ON v.Id_Vinile = p.Id_Vinile WHERE p.Id_Artista =" + idArtista;

        ResultSet rs = select.select(sql);
        ArrayList<Vinile> vinili = new ArrayList<>();

        while (rs.next()) {
            Vinile v = new Vinile();
            v.setId(rs.getInt("Id_Vinile"));
            v.setNome(rs.getString("Nome"));
            v.setGenere(rs.getString("Genere"));
            v.setPrezzo(rs.getDouble("Prezzo"));
            v.setQuantita(rs.getInt("Quantita"));
            v.setImmagine1(rs.getString("Immagine1"));
            vinili.add(v);
        }

        return vinili;
    }


    public ArrayList<CardPreferiti> getCardPreferitiByGender(int idUtente, String gender) throws SQLException {
        String query = "SELECT a.Nome_Artista, cd.Nome, cd.Genere, cd.Prezzo, cd.Quantita,cd.Immagine1, cd.Immagine2, cd.Id_cd " +
                "FROM groovestore.cd AS cd " +
                "INNER JOIN groovestore.produrre1 AS p ON cd.Id_cd = p.Id_cd " +
                "INNER JOIN groovestore.artisti AS a ON p.Id_Artista = a.Id_Artista " +
                "WHERE cd.Genere = '" +gender+ "'";

        ResultSet rs = select.select(query);
        ArrayList<CardPreferiti> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferiti cdf = new CardPreferiti();
            cdf.setNomeArtista(rs.getString(1));
            cdf.setNomeCd(rs.getString(2));
            cdf.setGenereCd(rs.getString(3));
            cdf.setPrezzo(rs.getDouble(4));
            cdf.setQuantita(rs.getInt(5));
            cdf.setImmagine1(rs.getString(6));
            cdf.setImmagine2(rs.getString(7));
            cdf.setIdUtente(idUtente);
            cdf.setIdCd(rs.getInt(8));
            cdf.setPreferito(false);

            cards.add(cdf);
        }

        return cards;
    }


    public ArrayList<CardPreferitiVinile> getCardPreferitiVinileByGender(int idUtente, String gender) throws SQLException {
        String query = "SELECT a.Nome_Artista, v.Nome, v.Genere, v.Prezzo, v.Quantita,v.Immagine1, v.Id_vinile " +
                "FROM vinile AS v " +
                "INNER JOIN produrre2 AS p ON v.Id_vinile = p.Id_vinile " +
                "INNER JOIN artisti AS a ON p.Id_Artista = a.Id_Artista " +
                "WHERE v.Genere = '" +gender+ "'";

        ResultSet rs = select.select(query);
        ArrayList<CardPreferitiVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferitiVinile cdf = new CardPreferitiVinile();
            cdf.setNomeArtista(rs.getString(1));
            cdf.setNomeVinile(rs.getString(2));
            cdf.setGenereVinile(rs.getString(3));
            cdf.setPrezzo(rs.getDouble(4));
            cdf.setQuantita(rs.getInt(5));
            cdf.setImmagine1(rs.getString(6));
            cdf.setIdUtente(idUtente);
            cdf.setIdVinile(rs.getInt(7));
            cdf.setPreferito(false);

            cards.add(cdf);
        }

        return cards;
    }

    public int getMaxPrice() throws SQLException {
        String query = "SELECT MAX(Prezzo) from cd";
        ResultSet rs = select.select(query);
        int maxPrice = 0;

        while (rs.next()){
            maxPrice = rs.getInt(1);
        }
        return maxPrice;
    }

    public int getMaxPriceVinile() throws SQLException {
        String query = "SELECT MAX(Prezzo) from vinile";
        ResultSet rs = select.select(query);
        int maxPrice = 0;

        while (rs.next()){
            maxPrice = rs.getInt(1);
        }
        return maxPrice;
    }

    public int getMaxPriceAccessorio() throws SQLException {
        String query = "SELECT MAX(Prezzo) from accessorio";
        ResultSet rs = select.select(query);
        int maxPrice = 0;

        while (rs.next()){
            maxPrice = rs.getInt(1);
        }
        return maxPrice;
    }

    public ArrayList<CardCd> getCdByPrice(int price) throws SQLException {
        String query = "SELECT a.Nome_Artista,c.Nome,c.Genere,c.Prezzo,c.Quantita,c.Immagine1,c.Immagine2 " +
                "FROM artisti as a INNER JOIN produrre1 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN cd as c on p.Id_cd = c.Id_cd " +
                "WHERE c.Prezzo <=" + price;
        ResultSet rs = select.select(query);
        ArrayList<CardCd> cards = new ArrayList<>();

        while (rs.next()) {
            CardCd ch = new CardCd();
            ch.setNomeArtista(rs.getString(1));
            ch.setNomeCd(rs.getString(2));
            ch.setGenereCd(rs.getString(3));
            ch.setPrezzo(rs.getDouble(4));
            ch.setQuantita(rs.getInt(5));
            ch.setImmagine1(rs.getString(6));
            ch.setImmagine2(rs.getString(7));

            cards.add(ch);
        }
        return cards;
    }


    public ArrayList<CardVinile> getVinileByPrice(int price) throws SQLException {
        String query = "SELECT a.Nome_Artista,v.Nome,v.Genere,v.Prezzo,v.Quantita,v.Immagine1 " +
                "FROM artisti as a INNER JOIN produrre2 as p on a.Id_Artista = p.Id_Artista " +
                "INNER JOIN vinile as v on p.Id_vinile = v.Id_vinile " +
                "WHERE v.Prezzo <=" + price;
        ResultSet rs = select.select(query);
        ArrayList<CardVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardVinile cv = new CardVinile();
            cv.setNomeArtista(rs.getString(1));
            cv.setNomeVinile(rs.getString(2));
            cv.setGenereVinile(rs.getString(3));
            cv.setPrezzo(rs.getDouble(4));
            cv.setQuantita(rs.getInt(5));
            cv.setImmagine1(rs.getString(6));

            cards.add(cv);
        }
        return cards;
    }

    public ArrayList<Accessorio> getAccessorioByPrice(int price) throws SQLException {
        String query = "SELECT * " +
                "FROM accessorio as a " +
                "WHERE a.Prezzo <=" + price;
        ResultSet rs = select.select(query);
        ArrayList<Accessorio> cards = new ArrayList<>();

        while (rs.next()) {
            Accessorio a = new Accessorio();
            a.setId(rs.getInt(1));
            a.setNome(rs.getString(2));
            a.setPrezzo(rs.getDouble(3));
            a.setQuantita(rs.getInt(4));
            a.setDescrizione(rs.getString(5));
            a.setImmagine1(rs.getString(6));

            cards.add(a);
        }
        return cards;
    }

    public ArrayList<CardPreferiti> getCdByPricePreferiti(int idUtente,int price) throws SQLException{
        String query = "SELECT a.Nome_Artista, cd.Nome, cd.Genere, cd.Prezzo, cd.Quantita,cd.Immagine1, cd.Immagine2, cd.Id_cd " +
                "FROM groovestore.cd AS cd " +
                "INNER JOIN groovestore.produrre1 AS p ON cd.Id_cd = p.Id_cd " +
                "INNER JOIN groovestore.artisti AS a ON p.Id_Artista = a.Id_Artista " +
                "WHERE cd.Prezzo <=" + price;
        ResultSet rs = select.select(query);
        ArrayList<CardPreferiti> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferiti cdf = new CardPreferiti();
            cdf.setNomeArtista(rs.getString(1));
            cdf.setNomeCd(rs.getString(2));
            cdf.setGenereCd(rs.getString(3));
            cdf.setPrezzo(rs.getDouble(4));
            cdf.setQuantita(rs.getInt(5));
            cdf.setImmagine1(rs.getString(6));
            cdf.setImmagine2(rs.getString(7));
            cdf.setIdUtente(idUtente);
            cdf.setIdCd(rs.getInt(8));
            cdf.setPreferito(false);

            cards.add(cdf);
        }

        return cards;
    }

    public ArrayList<CardPreferitiVinile> getVinileByPricePreferiti(int idUtente,int price) throws SQLException{
        String query = "SELECT a.Nome_Artista, v.Nome, v.Genere, v.Prezzo, v.Quantita,v.Immagine1, v.Id_vinile " +
                "FROM vinile AS v " +
                "INNER JOIN produrre2 AS p ON v.Id_vinile = p.Id_vinile " +
                "INNER JOIN artisti AS a ON p.Id_Artista = a.Id_Artista " +
                "WHERE v.Prezzo <=" + price;

        ResultSet rs = select.select(query);
        ArrayList<CardPreferitiVinile> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferitiVinile cdf = new CardPreferitiVinile();
            cdf.setNomeArtista(rs.getString(1));
            cdf.setNomeVinile(rs.getString(2));
            cdf.setGenereVinile(rs.getString(3));
            cdf.setPrezzo(rs.getDouble(4));
            cdf.setQuantita(rs.getInt(5));
            cdf.setImmagine1(rs.getString(6));
            cdf.setIdUtente(idUtente);
            cdf.setIdVinile(rs.getInt(7));
            cdf.setPreferito(false);

            cards.add(cdf);
        }

        return cards;
    }

    public ArrayList<CardPreferitiAccessorio> getAccessorioByPricePreferiti(int idUtente,int price) throws SQLException{
        String query = "SELECT a.Nome, a.Prezzo, a.Quantita, a.Descrizione, a.Immagine1, a.Id_accessorio " +
                "FROM accessorio AS a " +
                "WHERE a.Prezzo <=" + price;

        ResultSet rs = select.select(query);
        ArrayList<CardPreferitiAccessorio> cards = new ArrayList<>();

        while (rs.next()) {
            CardPreferitiAccessorio c = new CardPreferitiAccessorio();
            c.setNome(rs.getString(1));
            c.setPrezzo(rs.getDouble(2));
            c.setQuantita(rs.getInt(3));
            c.setDescrizione(rs.getString(4));
            c.setImmagine1(rs.getString(5));
            c.setIdUtente(idUtente);
            c.setIdAccessorio(rs.getInt(6));
            c.setPreferito(false);

            cards.add(c);
        }

        return cards;
    }

    public ArrayList<Cd> getCardCdByArtistaId(int idArtista) throws SQLException {
        String sql = "SELECT c.id_cd, c.Nome, c.Genere, c.Prezzo, c.Quantita, c.Immagine1, c.Immagine2 FROM cd c JOIN produrre1 p ON c.Id_Cd = p.Id_Cd WHERE p.Id_Artista =" + idArtista;
        ResultSet rs = select.select(sql);
        ArrayList<Cd> cds = new ArrayList<>();

        while (rs.next()) {
            Cd v = new Cd();
            v.setId(rs.getInt("Id_cd"));
            v.setNome(rs.getString("Nome"));
            v.setGenere(rs.getString("Genere"));
            v.setPrezzo(rs.getDouble("Prezzo"));
            v.setQuantita(rs.getInt("Quantita"));
            v.setImmagine1(rs.getString("Immagine1"));
            v.setImmagine2(rs.getString("Immagine2"));
            cds.add(v);
        }

        return cds;
    }

    public ArrayList<CarrelloContenere1Cd> visuallizzaContenutoCarrelloCd(int idUtente) throws SQLException {
        String query = "SELECT a.Nome_Artista, c.Nome, c.Genere, c.Prezzo, c.Immagine1, c.Immagine2, c2.Qta_cd, c2.Id_Carrello, c2.Id_cd, c2.Id_Utente " +
                "FROM carrello AS car " +
                "INNER JOIN groovestore.contenere1 AS c2 ON car.Id_Carrello = c2.Id_Carrello AND car.Id_Utente = c2.Id_Utente " +
                "INNER JOIN groovestore.cd AS c ON c2.Id_cd = c.Id_cd " +
                "INNER JOIN groovestore.produrre1 p on c.Id_cd = p.Id_cd " +
                "INNER JOIN groovestore.artisti a on p.Id_Artista = a.Id_Artista " +
                "WHERE car.Id_Utente= " + idUtente;
        ResultSet rs = select.select(query);
        ArrayList<CarrelloContenere1Cd> carCd = new ArrayList<>();

        while (rs.next()){
            CarrelloContenere1Cd c = new CarrelloContenere1Cd();
            c.setNomeArtista(rs.getString(1));
            c.setNomeCd(rs.getString(2));
            c.setGenereCd(rs.getString(3));
            c.setPrezzo(rs.getDouble(4));
            c.setImmagine1(rs.getString(5));
            c.setImmagine2(rs.getString(6));
            c.setQtaCd(rs.getInt(7));
            c.setIdCarrello(rs.getInt(8));
            c.setIdCd(rs.getInt(9));
            c.setIdUtente(rs.getInt(10));
            carCd.add(c);

        }
        return carCd;
    }

    public ArrayList<CarrelloContenere2Vinile> visuallizzaContenutoCarrelloVinile(int idUtente) throws SQLException {
        String query = "SELECT a.Nome_Artista, v.Nome, v.Genere, v.Prezzo, v.Immagine1, c2.Qta_vinile, c2.Id_Carrello, c2.Id_Vinile, c2.Id_Utente " +
                "FROM carrello AS car " +
                "INNER JOIN groovestore.contenere2 AS c2 ON car.Id_Carrello = c2.Id_Carrello AND car.Id_Utente = c2.Id_Utente " +
                "INNER JOIN groovestore.vinile AS v ON c2.Id_Vinile = v.Id_Vinile " +
                "INNER JOIN groovestore.produrre2 p on v.Id_Vinile = p.Id_Vinile " +
                "INNER JOIN groovestore.artisti a on p.Id_Artista = a.Id_Artista " +
                "WHERE car.Id_Utente= " + idUtente;
        ResultSet rs = select.select(query);
        ArrayList<CarrelloContenere2Vinile> carVinile = new ArrayList<>();

        while (rs.next()){
            CarrelloContenere2Vinile c = new CarrelloContenere2Vinile();
            c.setNomeArtista(rs.getString(1));
            c.setNomeVinile(rs.getString(2));
            c.setGenereVinile(rs.getString(3));
            c.setPrezzo(rs.getDouble(4));
            c.setImmagine1(rs.getString(5));
            c.setQtaCd(rs.getInt(6));
            c.setIdCarrello(rs.getInt(7));
            c.setIdVinile(rs.getInt(8));
            c.setIdUtente(rs.getInt(9));
            carVinile.add(c);

        }
        return carVinile;
    }

    public ArrayList<CarrelloContenere3Accessorio> visuallizzaContenutoCarrelloAccessorio(int idUtente) throws SQLException {
        String query = "SELECT acc.Nome, acc.Prezzo, acc.Immagine1, c3.Qta_accessorio, c3.Id_Carrello, c3.Id_Accessorio, c3.Id_Utente " +
                "FROM carrello AS car " +
                "INNER JOIN groovestore.contenere3 AS c3 ON car.Id_Carrello = c3.Id_Carrello AND car.Id_Utente = c3.Id_Utente " +
                "INNER JOIN groovestore.accessorio AS acc ON c3.Id_Accessorio = acc.Id_Accessorio " +
                "WHERE car.Id_Utente= " + idUtente;
        ResultSet rs = select.select(query);
        ArrayList<CarrelloContenere3Accessorio> carAcc = new ArrayList<>();

        while (rs.next()){
            CarrelloContenere3Accessorio c = new CarrelloContenere3Accessorio();
            c.setNomeAccessorio(rs.getString(1));
            c.setPrezzo(rs.getDouble(2));
            c.setImmagine1(rs.getString(3));
            c.setQtaCd(rs.getInt(4));
            c.setIdCarrello(rs.getInt(5));
            c.setIdAccessorio(rs.getInt(6));
            c.setIdUtente(rs.getInt(7));
            carAcc.add(c);

        }
        return carAcc;
    }

    public Utente getUtenteByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM utente WHERE email = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Utente utente = new Utente(
                            rs.getString("Nome"),
                            rs.getString("Cognome"),
                            rs.getString("Email"),
                            rs.getString("Pass"),
                            rs.getString("Data_Nascita"),
                            rs.getString("Telefono"),
                            rs.getString("Citta"),
                            rs.getString("Via"),
                            rs.getString("CAP"),
                            rs.getString("Provincia")
                    );
                    int idFromDb = rs.getInt("Id_Utente");
                    utente.setId(idFromDb);
                    return utente;
                }
            }
        }
        return null;
    }


    public ArrayList<Ordini> getOrdiniByUtente(int idUtente) throws SQLException {
        String query = "SELECT Codice_Ordine, Data_Ordine, totale " +
                "FROM ordini " +
                "WHERE Id_Utente = ? " +
                "ORDER BY Data_Ordine DESC";

        ArrayList<Ordini> ordini = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, idUtente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Ordini o = new Ordini();
                    o.setCodiceOrdine(rs.getInt("Codice_Ordine"));
                    o.setDataOrdine(rs.getString("Data_Ordine"));
                    o.setTotale(rs.getDouble("totale"));
                    ordini.add(o);
                }
            }
        }

        return ordini;
    }

    public ArrayList<CarrelloContenereProdotti> getAllArchivio() throws SQLException {
        String query = "SELECT * FROM archivioordini";
        ResultSet rs = select.select(query);
        ArrayList<CarrelloContenereProdotti> ccps = new ArrayList<>();

        while (rs.next()) {
            CarrelloContenereProdotti ccp = new CarrelloContenereProdotti();
            ccp.setId(rs.getInt(1));
            ccp.setCodiceOrdine(rs.getInt(2));
            ccp.setIdCarrello(rs.getInt(3));
            ccp.setIdUtente(rs.getInt(4));
            ccp.setIdProdotto(rs.getInt(5));
            ccp.setTipo(rs.getString(6));
            ccp.setNomeProdotto(rs.getString(7));
            ccp.setQtaProdotto(rs.getInt(8));
            ccp.setPrezzoProdotto(rs.getDouble(9));

            ccps.add(ccp);
        }

        return ccps;
    }

}