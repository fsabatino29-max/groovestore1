package model.bean;

import java.util.Objects;

public class Contenere1 {
    private int idCd;
    private int idCarrello;
    private int idUtente;
    private int qtaCd;

    public Contenere1() {
    }

    public Contenere1(int idCd, int idCarrello, int idUtente, int qtaCd) {
        this.idCd = idCd;
        this.idCarrello = idCarrello;
        this.idUtente = idUtente;
        this.qtaCd = qtaCd;
    }

    public int getIdCd() {
        return idCd;
    }

    public void setIdCd(int idCd) {
        this.idCd = idCd;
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

    public int getQtaCd() {
        return qtaCd;
    }

    public void setQtaCd(int qtaCd) {
        this.qtaCd = qtaCd;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contenere1 that = (Contenere1) o;
        return idCd == that.idCd && idCarrello == that.idCarrello && idUtente == that.idUtente && qtaCd == that.qtaCd;
    }

    @Override
    public String toString() {
        return "Contenere1{" +
                "idCd=" + idCd +
                ", idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                ", qtaCd=" + qtaCd +
                '}';
    }
}
