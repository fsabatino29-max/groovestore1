package model.bean;

import java.util.Objects;

public class Selezionare1 {
    private int idUtente;
    private int idCd;
    private boolean preferito;

    public Selezionare1() {
        this.preferito = false;
    }

    public Selezionare1(int idUtente, int idCd, boolean preferito) {
        this.idUtente = idUtente;
        this.idCd = idCd;
        this.preferito = preferito;
    }

    public int getIdUtente() {
        return idUtente;
    }

    public void setIdUtente(int idUtente) {
        this.idUtente = idUtente;
    }

    public int getIdCd() {
        return idCd;
    }

    public void setIdCd(int idCd) {
        this.idCd = idCd;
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
        Selezionare1 that = (Selezionare1) o;
        return idUtente == that.idUtente && idCd == that.idCd && preferito == that.preferito;
    }

    @Override
    public String toString() {
        return "Selezionare1{" +
                "idUtente=" + idUtente +
                ", idCd=" + idCd +
                ", preferito=" + preferito +
                '}';
    }
}
