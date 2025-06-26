package model.bean;

import java.util.Objects;

public class Contenere2 {
    private int idVinile;
    private int idCarrello;
    private int idUtente;
    private int qtaVinile;

    public Contenere2() {
    }

    public Contenere2(int idVinile, int idCarrello, int idUtente, int qtaVinile) {
        this.idVinile = idVinile;
        this.idCarrello = idCarrello;
        this.idUtente = idUtente;
        this.qtaVinile = qtaVinile;
    }

    public int getIdVinile() {
        return idVinile;
    }

    public void setIdVinile(int idVinile) {
        this.idVinile = idVinile;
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

    public int getQtaVinile() {
        return qtaVinile;
    }

    public void setQtaVinile(int qtaVinile) {
        this.qtaVinile = qtaVinile;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contenere2 that = (Contenere2) o;
        return idVinile == that.idVinile && idCarrello == that.idCarrello && idUtente == that.idUtente && qtaVinile == that.qtaVinile;
    }

    @Override
    public String toString() {
        return "Contenere2{" +
                "idVinile=" + idVinile +
                ", idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                ", qtaVinile=" + qtaVinile +
                '}';
    }
}
