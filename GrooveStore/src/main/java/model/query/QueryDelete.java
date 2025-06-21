package model.query;

import model.bean.*;
import model.sql.DeleteMYSQL;

import java.sql.Connection;
import java.sql.SQLException;

public class QueryDelete {
    private Connection conn;

    public QueryDelete(java.sql.Connection conn) {
        this.conn = conn;
    }

    public Utente deleteUtente(int id) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        Utente u = qs.getUtenteById(id);

        String query = "DELETE FROM Utente WHERE Id_Utente = " + id;
        DeleteMYSQL delete =new DeleteMYSQL(conn);
        delete.delete(query);

        return u;
    }

    public Accessorio deleteAccessorio(int id) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        Accessorio a = qs.getAccessorioById(id);

        String query = "DELETE FROM Accessorio WHERE Id_accessorio = " + id;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return a;
    }

    public Artisti deleteArtista(int id) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        Artisti a = qs.getArtistiById(id);

        String query = "DELETE FROM Artista WHERE Id_Artista = " + id;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return a;
    }

    public Cd deleteCd(int id) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        Cd c = qs.getCdById(id);

        String query = "DELETE FROM Cd WHERE Id_cd = " + id;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return c;
    }

    public Ordini deleteOrdine(int id) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        Ordini o = qs.getOrdiniById(id);

        String query = "DELETE FROM Ordini WHERE Codice_Ordine = " + id;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return o;
    }

    public Vinile deleteVinile(int id) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        Vinile v = qs.getVinileById(id);

        String query = "DELETE FROM Vinile WHERE Id_vinile = " + id;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return v;
    }

    public Selezionare1 deleteSelezionare1(int idUtente, int idCd){
        QuerySelect qs = new QuerySelect(conn);
        Selezionare1 s1 = new Selezionare1(idUtente, idCd, true);

        String query = "DELETE FROM selezionare1 WHERE Id_Utente=" + idUtente + " and Id_cd = " + idCd;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return s1;
    }

    public Selezionare2 deleteSelezionare2(int idUtente, int idVinile){
        QuerySelect qs = new QuerySelect(conn);
        Selezionare2 s2 = new Selezionare2(idUtente, idVinile, true);

        String query = "DELETE FROM selezionare2 WHERE Id_Utente=" + idUtente + " and Id_vinile = " + idVinile;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return s2;
    }

}
