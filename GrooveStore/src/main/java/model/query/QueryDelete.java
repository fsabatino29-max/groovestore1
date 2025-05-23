package model.query;

import model.bean.Utente;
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
        Utente u = qs.getUtenteByid(id);

        String query = "DELETE FROM Utente WHERE Id_Utente = " + id;
        DeleteMYSQL delete =new DeleteMYSQL(conn);
        delete.delete(query);

        return u;
    }
}
