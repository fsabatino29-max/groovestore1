package model.query;

import model.bean.*;
import model.sql.DeleteMYSQL;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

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

        String query = "DELETE FROM Artisti WHERE Id_Artista = " + id;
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

    public Contenere1 deleteContenere1(int idUtente, int idCd) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        ArrayList<Contenere1> c1s = qs.getAllContenere1();
        Contenere1 rc1 = new Contenere1();

        for(Contenere1 c1 : c1s){
            if((c1.getIdCd()== idCd) && (c1.getIdUtente() == idUtente)){
                rc1.setIdCarrello(c1.getIdCarrello());
                rc1.setIdUtente(c1.getIdUtente());
                rc1.setIdCd(c1.getIdCd());
                rc1.setQtaCd(c1.getQtaCd());
            }
        }

        String query = "DELETE FROM contenere1 WHERE Id_Utente=" + idUtente + " and Id_cd = " + idCd;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return rc1;
    }

    public Contenere1 deleteContenere1Carrello(int idUtente) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        ArrayList<Contenere1> c1s = qs.getAllContenere1();
        Contenere1 rc1 = new Contenere1();

        for(Contenere1 c1 : c1s){
            if((c1.getIdUtente() == idUtente)){
                rc1.setIdCarrello(c1.getIdCarrello());
                rc1.setIdUtente(c1.getIdUtente());
                rc1.setIdCd(c1.getIdCd());
                rc1.setQtaCd(c1.getQtaCd());
            }
        }

        String query = "DELETE FROM contenere1 WHERE Id_Utente=" + idUtente;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return rc1;
    }

    public Contenere2 deleteContenere2(int idUtente, int idVinile) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        ArrayList<Contenere2> c2s = qs.getAllContenere2();
        Contenere2 rc2 = new Contenere2();

        for(Contenere2 c2 : c2s){
            if((c2.getIdVinile()== idVinile) && (c2.getIdUtente() == idUtente)){
                rc2.setIdCarrello(c2.getIdCarrello());
                rc2.setIdUtente(c2.getIdUtente());
                rc2.setIdVinile(c2.getIdVinile());
                rc2.setQtaVinile(c2.getQtaVinile());
            }
        }

        String query = "DELETE FROM contenere2 WHERE Id_Utente=" + idUtente + " and Id_vinile = " + idVinile;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return rc2;
    }

    public Contenere2 deleteContenere2Carrello(int idUtente) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        ArrayList<Contenere2> c2s = qs.getAllContenere2();
        Contenere2 rc2 = new Contenere2();

        for(Contenere2 c2 : c2s){
            if((c2.getIdUtente() == idUtente)){
                rc2.setIdCarrello(c2.getIdCarrello());
                rc2.setIdUtente(c2.getIdUtente());
                rc2.setIdVinile(c2.getIdVinile());
                rc2.setQtaVinile(c2.getQtaVinile());
            }
        }

        String query = "DELETE FROM contenere2 WHERE Id_Utente=" + idUtente;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return rc2;
    }

    public Contenere3 deleteContenere3(int idUtente, int idAccessorio) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        ArrayList<Contenere3> c3s = qs.getAllContenere3();
        Contenere3 rc3 = new Contenere3();

        for(Contenere3 c3 : c3s){
            if((c3.getIdAccessorio()== idAccessorio) && (c3.getIdUtente() == idUtente)){
                rc3.setIdCarrello(c3.getIdCarrello());
                rc3.setIdUtente(c3.getIdUtente());
                rc3.setIdAccessorio(c3.getIdAccessorio());
                rc3.setQtaAccessorio(c3.getQtaAccessorio());
            }
        }

        String query = "DELETE FROM contenere3 WHERE Id_Utente=" + idUtente + " and Id_Accessorio=" + idAccessorio;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return rc3;
    }

    public Contenere3 deleteContenere3Carrello(int idUtente) throws SQLException {
        QuerySelect qs = new QuerySelect(conn);
        ArrayList<Contenere3> c3s = qs.getAllContenere3();
        Contenere3 rc3 = new Contenere3();

        for(Contenere3 c3 : c3s){
            if((c3.getIdUtente() == idUtente)){
                rc3.setIdCarrello(c3.getIdCarrello());
                rc3.setIdUtente(c3.getIdUtente());
                rc3.setIdAccessorio(c3.getIdAccessorio());
                rc3.setQtaAccessorio(c3.getQtaAccessorio());
            }
        }

        String query = "DELETE FROM contenere3 WHERE Id_Utente=" + idUtente;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return rc3;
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

    public Selezionare3 deleteSelezionare3(int idUtente, int idAccessorio){
        QuerySelect qs = new QuerySelect(conn);
        Selezionare3 s3 = new Selezionare3(idUtente, idAccessorio, true);

        String query = "DELETE FROM selezionare3 WHERE Id_Utente=" + idUtente + " and Id_accessorio = " + idAccessorio;
        DeleteMYSQL delete = new DeleteMYSQL(conn);
        delete.delete(query);

        return s3;
    }

}
