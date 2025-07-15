package model.query;

import model.bean.*;
import model.sql.InsertMYSQL;

import java.sql.Connection;

public class QueryInsert {
    private Connection conn;

    public QueryInsert(Connection conn) {
        this.conn = conn;
    }

    public void insertAccessorio(Accessorio a) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Accessorio(Nome, Prezzo, Quantita, Descrizione, Immagine1) VALUES " +
                "('" + a.getNome() + "', " + a.getPrezzo() + ", " + a.getQuantita() + ", '" + a.getDescrizione() + "', '" + a.getImmagine1() + "')";
        insert.insert(query);
    }

    public void insertArtisti(Artisti a) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Artisti(Nome_Artista, Nazionalita, Genere, Giorno_Nascita, Mese_Nascita, Anno_Nascita, Descrizione, img1, img2) VALUES " +
                "('" + a.getNome() + "', '" + a.getNazionalita() + "', '" + a.getGenere() + "', " +
                a.getGiorno_nascita() + ", " + a.getMese_nascita() + ", " + a.getAnno_nascita() + ", '" +
                a.getDescrizione() + "', '" + a.getImmagine1() + "', '" + a.getImmagine2() + "')";
        insert.insert(query);
    }

    public void insertCarrello(Carrello c) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Carrello(Id_Carrello,Id_Utente) VALUES (" +c.getIdCarrello() + "," + c.getIdUtente() + ")";
        System.out.println(query);
        insert.insert(query);
    }

    public void insertCd(Cd c) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Cd(Genere, Nome, Prezzo, Quantita, Immagine1, Immagine2) VALUES " +
                "('" + c.getGenere() + "', '" + c.getNome() + "', " + c.getPrezzo() + ", " +
                c.getQuantita() + ", '" + c.getImmagine1() + "', '" + c.getImmagine2() + "')";
        insert.insert(query);
    }

    public void insertContenere1(Contenere1 c1) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Contenere1(Id_Carrello, Id_Utente, Id_cd, Qta_cd) VALUES " +
                "(" + c1.getIdCarrello() + ", " + c1.getIdUtente() + ", " + c1.getIdCd() + ", " + c1.getQtaCd() + ")";
        insert.insert(query);
    }

    public void insertContenere2(Contenere2 c2) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Contenere2(Id_Carrello, Id_Utente, Id_Vinile, Qta_vinile) VALUES " +
                "(" + c2.getIdCarrello() + ", " + c2.getIdUtente() + ", " + c2.getIdVinile() + ", " + c2.getQtaVinile() + ")";
        insert.insert(query);
    }

    public void insertContenere3(Contenere3 c3) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Contenere3(Id_Carrello, Id_Utente, Id_Accessorio, Qta_accessorio) VALUES " +
                "(" + c3.getIdCarrello() + ", " + c3.getIdUtente() + ", " + c3.getIdAccessorio() + ", " + c3.getQtaAccessorio() + ")";
        insert.insert(query);
    }

    public void insertOrdini(Ordini o) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Ordini(Codice_Ordine, Id_Carrello, Id_Utente, Data_Ordine, Stato, Metodo_pagamento, Totale) VALUES " +
                "(" + o.getCodiceOrdine() + ", " + o.getIdCarrello() + ", " + o.getIdUtente() + ", '" +
                o.getDataOrdine() + "', '" + o.getStato() + "', '" + o.getMetodoPagamento() + "', " + o.getTotale() + ")";
        insert.insert(query);
    }

    public void insertSelezionare1(Selezionare1 s1) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Selezionare1(Id_Utente, Id_cd, Preferito) VALUES " +
                "(" + s1.getIdUtente() + ", " + s1.getIdCd() + ", " + (s1.isPreferito() ? 1 : 0) + ")";
        insert.insert(query);
    }

    public void insertSelezionare2(Selezionare2 s2) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Selezionare2(Id_Utente, Id_vinile, Preferito) VALUES " +
                "(" + s2.getIdUtente() + ", " + s2.getIdVinile() + ", " + (s2.isPreferito() ? 1 : 0) + ")";
        insert.insert(query);
    }

    public void insertSelezionare3(Selezionare3 s3) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Selezionare3(Id_Utente, Id_accessorio, Preferito) VALUES " +
                "(" + s3.getIdUtente() + ", " + s3.getIdAccessorio() + ", " + (s3.isPreferito() ? 1 : 0) + ")";
        insert.insert(query);
    }

    public void insertUtente(Utente u) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Utente(Nome, Cognome, Email, Pass, Data_Nascita, Telefono, Citta, Via, CAP, Provincia) VALUES " +
                "('" + u.getNome() + "', '" + u.getCognome() + "', '" + u.getEmail() + "', '" +
                u.getPass() + "', '" + u.getData_nascita() + "', '" + u.getTelefono() + "', '" +
                u.getCitta() + "', '" + u.getVia() + "', '" + u.getCap() + "', '" + u.getProvincia() + "')";
        insert.insert(query);
    }

    public void insertVinile(Vinile v) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO Vinile(Genere, Nome, Prezzo, Quantita, Immagine1) VALUES " +
                "('" + v.getGenere() + "', '" + v.getNome() + "', " + v.getPrezzo() + ", " +
                v.getQuantita() + ", '" + v.getImmagine1() + "')";
        insert.insert(query);
    }

    public void insertProdurre1(Produrre1 p1) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO produrre1(Id_cd, Id_Artista) VALUES " +
                "(" + p1.getIdCd() + ", " + p1.getIdArtista() + ")";
        insert.insert(query);
    }

    public void insertProdurre2(Produrre2 p2) {
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO produrre2(Id_vinile, Id_Artista) VALUES " +
                "(" + p2.getIdVinile() + ", " + p2.getIdArtista() + ")";
        insert.insert(query);
    }

    public void insertArchivio(CarrelloContenereProdotti ccp){
        InsertMYSQL insert = new InsertMYSQL(conn);
        String query = "INSERT INTO archivioordini (idArchivio, codiceOrdine, idCarrello, idUtente, idProdotto, tipo, nomeProdotto, qta, prezzoProdotto) VALUES " +
                "(" + ccp.getId() + ", " + ccp.getCodiceOrdine() + ", " + ccp.getIdCarrello() + ", " + ccp.getIdUtente() + ", " + ccp.getIdProdotto() + ", '" + ccp.getTipo() + "', '" + ccp.getNomeProdotto() + "', " + ccp.getQtaProdotto() + ", " + ccp.getPrezzoProdotto() + ")";
        insert.insert(query);
    }
}
