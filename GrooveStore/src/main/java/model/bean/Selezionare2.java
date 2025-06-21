package model.bean;

import java.util.Objects;

public class Selezionare2 {
    private int idUtente;
    private int idVinile;
    private boolean preferito;

    public Selezionare2() {
        this.preferito = false;
    }

    public Selezionare2(int idUtente, int idVinile, boolean preferito) {
        this.idUtente = idUtente;
        this.idVinile = idVinile;
        this.preferito = preferito;
    }

    public int getIdUtente() {
        return idUtente;
    }

    public void setIdUtente(int idUtente) {
        this.idUtente = idUtente;
    }

    public int getIdVinile() {
        return idVinile;
    }

    public void setIdVinile(int idVinile) {
        this.idVinile = idVinile;
    }

    public boolean isPreferito() {
        return preferito;
    }

    public void setPreferito(boolean preferito) {
        this.preferito = preferito;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Selezionare2 that = (Selezionare2) o;
        return idUtente == that.idUtente && idVinile == that.idVinile && preferito == that.preferito;
    }

    @Override
    public String toString() {
        return "Selezionare2{" +
                "idUtente=" + idUtente +
                ", idVinile=" + idVinile +
                ", preferito=" + preferito +
                '}';
    }
}
