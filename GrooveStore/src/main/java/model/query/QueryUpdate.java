package model.query;

import model.bean.*;
import model.sql.UpdateMYSQL;

import java.sql.Connection;

public class QueryUpdate {
    private Connection conn;

    public QueryUpdate(Connection conn) {
        this.conn = conn;
    }

    public void updateAccessorio(String img1,String nome,String descrizione,double prezzo,int quantita,int idAccessorio) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Accessorio SET Nome = '" + nome +
                "', Prezzo = " + prezzo +
                ", Quantita = " + quantita +
                ", Descrizione = '" + descrizione +
                "', Immagine1 = '" + img1 +
                "' WHERE Id_accessorio = " + idAccessorio;
        update.update(query);
    }

    public void updateArtista(Artisti a, String descrizione) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Artisti SET Nome_Artista = '" + a.getNome() +
                "', Nazionalita = '" + a.getNazionalita() +
                "', Genere = '" + a.getGenere() +
                "', Giorno_Nascita = " + a.getGiorno_nascita() +
                ", Mese_Nascita = " + a.getMese_nascita() +
                ", Anno_Nascita = " + a.getAnno_nascita() +
                ", Descrizione = '" + descrizione +
                "', img1 = '" + a.getImmagine1() +
                "', img2 = '" + a.getImmagine2() +
                "' WHERE Id_Artista = " + a.getId();
        update.update(query);
    }

    public void updateCd(String img1, String img2 ,String nome, String genere, double prezzo, int qta, int idCd) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Cd SET Genere = '" + genere +
                "', Nome = '" + nome +
                "', Prezzo = " + prezzo +
                ", Quantita = " + qta +
                ", Immagine1 = '" + img1 +
                "', Immagine2 = '" + img2 +
                "' WHERE Id_cd = " + idCd;
        update.update(query);
    }

    public void updateContenere1(Contenere1 c1, int qta) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Contenere1 SET Qta_cd = " + qta +
                " WHERE Id_cd = " + c1.getIdCd() +
                " AND Id_Carrello = " + c1.getIdCarrello() +
                " AND Id_Utente = " + c1.getIdUtente();
        update.update(query);
    }

    public void updateContenere2(Contenere2 c2, int qta) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Contenere2 SET Qta_vinile = " + qta +
                " WHERE Id_Vinile = " + c2.getIdVinile() +
                " AND Id_Carrello = " + c2.getIdCarrello() +
                " AND Id_Utente = " + c2.getIdUtente();
        update.update(query);
    }

    public void updateContenere3(Contenere3 c3, int qta) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Contenere3 SET Qta_accessorio = " + qta +
                " WHERE Id_Accessorio = " + c3.getIdAccessorio() +
                " AND Id_Carrello = " + c3.getIdCarrello() +
                " AND Id_Utente = " + c3.getIdUtente();
        update.update(query);
    }

    public void updateOrdini(Ordini o, String stato) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Ordini SET Id_Carrello = " + o.getIdCarrello() +
                ", Id_Utente = " + o.getIdUtente() +
                ", Data_Ordine = '" + o.getDataOrdine() +
                "', Stato = '" + stato +
                "', Metodo_pagamento = '" + o.getMetodoPagamento() +
                "', Totale = " + o.getTotale() +
                " WHERE Codice_Ordine = " + o.getCodiceOrdine();
        update.update(query);
    }

    public void updateSelezionare1(Selezionare1 s1, boolean preferito) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Selezionare1 SET preferito = " + preferito +
                " WHERE Id_Utente = " + s1.getIdUtente() +
                " AND Id_cd = " + s1.getIdCd();
        update.update(query);
    }

    public void updateSelezionare2(Selezionare2 s2, boolean preferito) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Selezionare2 SET preferito = " + preferito +
                " WHERE Id_Utente = " + s2.getIdUtente() +
                " AND Id_vinile = " + s2.getIdVinile();
        update.update(query);
    }

    public void updateUtente(Utente u, String email, String password, String citta, String via, String cap, String provincia) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Utente SET Nome = '" + u.getNome() +
                "', Cognome = '" + u.getCognome() +
                "', Email = '" + email +
                "', Pass = '" + password +
                "', Data_Nascita = '" + u.getData_nascita() +
                "', Telefono = '" + u.getTelefono() +
                "', Citta = '" + citta +
                "', Via = '" + via +
                "', CAP = '" + cap +
                "', Provincia = '" + provincia +
                "' WHERE Id_Utente = " + u.getId();
        update.update(query);
    }

    public void updateVinile(String img1, String nome, String genere, double prezzo, int qta, int idVinile) {
        UpdateMYSQL update = new UpdateMYSQL(conn);
        String query = "UPDATE Vinile SET Genere = '" + genere +
                "', Nome = '" + nome +
                "', Prezzo = " + prezzo +
                ", Quantita = " + qta +
                ", Immagine1 = '" + img1 +
                "' WHERE Id_Vinile = " + idVinile;
        update.update(query);
    }

    public void updateUtenteProfilo(Utente u) {
        UpdateMYSQL update = new UpdateMYSQL(conn);

        String query = "UPDATE Utente SET " +
                "Nome      = '" + u.getNome()      + "', " +
                "Cognome   = '" + u.getCognome()   + "', " +
                "Telefono  = '" + u.getTelefono()  + "', " +
                "Citta     = '" + u.getCitta()     + "', " +
                "Via       = '" + u.getVia()       + "', " +
                "CAP       = '" + u.getCap()       + "', " +
                "Provincia = '" + u.getProvincia() + "', " +
                "Data_Nascita = '" + u.getData_nascita() + "'" +
                " WHERE Id_Utente = " + u.getId();

        update.update(query);
    }

}
