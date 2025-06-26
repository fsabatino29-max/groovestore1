package model.bean;

import java.util.Objects;

public class Contenere3 {
    private int idAccessorio;
    private int idCarrello;
    private int idUtente;
    private int qtaAccessorio;

    public Contenere3() {
    }

    public Contenere3(int idAccessorio, int idCarrello, int idUtente, int qtaAccessorio) {
        this.idAccessorio = idAccessorio;
        this.idCarrello = idCarrello;
        this.idUtente = idUtente;
        this.qtaAccessorio = qtaAccessorio;
    }

    public int getIdAccessorio() {
        return idAccessorio;
    }

    public void setIdAccessorio(int idAccessorio) {
        this.idAccessorio = idAccessorio;
    }

    public int getIdCarrello() {
        return idCarrello;
    }

    public void setIdCarrello(int idCarrello) {
        this.idCarrello = idCarrello;
    }

    public int getIdUtente() {
        return idUtente;
    }

    public void setIdUtente(int idUtente) {
        this.idUtente = idUtente;
    }

    public int getQtaAccessorio() {
        return qtaAccessorio;
    }

    public void setQtaAccessorio(int qtaAccessorio) {
        this.qtaAccessorio = qtaAccessorio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contenere3 that = (Contenere3) o;
        return idAccessorio == that.idAccessorio && idCarrello == that.idCarrello && idUtente == that.idUtente && qtaAccessorio == that.qtaAccessorio;
    }

    @Override
    public String toString() {
        return "Contenere3{" +
                "idAccessorio=" + idAccessorio +
                ", idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                ", qtaAccessorio=" + qtaAccessorio +
                '}';
    }
}
