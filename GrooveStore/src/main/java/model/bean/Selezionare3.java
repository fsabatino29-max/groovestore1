package model.bean;

import java.util.Objects;

public class Selezionare3 {
    private int idUtente;
    private int idAccessorio;
    private boolean preferito;

    public Selezionare3() {
    }

    public Selezionare3(int idUtente, int idAccessorio, boolean preferito) {
        this.idUtente = idUtente;
        this.idAccessorio = idAccessorio;
        this.preferito = preferito;
    }

    public int getIdUtente() {
        return idUtente;
    }

    public void setIdUtente(int idUtente) {
        this.idUtente = idUtente;
    }

    public int getIdAccessorio() {
        return idAccessorio;
    }

    public void setIdAccessorio(int idAccessorio) {
        this.idAccessorio = idAccessorio;
    }

    public boolean isPreferito() {
        return preferito;
    }

    public void setPreferito(boolean preferito) {
        this.preferito = preferito;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Selezionare3 that)) return false;
        return idUtente == that.idUtente && idAccessorio == that.idAccessorio && preferito == that.preferito;
    }

    @Override
    public String toString() {
        return "Selezionare3{" +
                "idUtente=" + idUtente +
                ", idAccessorio=" + idAccessorio +
                ", preferito=" + preferito +
                '}';
    }
}
