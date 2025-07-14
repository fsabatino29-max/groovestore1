package model.bean;

import java.util.Objects;

public class Produrre1 {
    private int idCd;
    private int idArtista;

    public Produrre1() {
    }

    public Produrre1(int idCd, int idArtista) {
        this.idCd = idCd;
        this.idArtista = idArtista;
    }

    public int getIdCd() {
        return idCd;
    }

    public void setIdCd(int idCd) {
        this.idCd = idCd;
    }

    public int getIdArtista() {
        return idArtista;
    }

    public void setIdArtista(int idArtista) {
        this.idArtista = idArtista;
    }

    @Override
    public boolean equals(Object o) {

        if (o == null || getClass() != o.getClass()) return false;
        Produrre1 produrre1 = (Produrre1) o;
        return idCd == produrre1.idCd && idArtista == produrre1.idArtista;
    }

    @Override
    public String toString() {
        return "Produrre1{" +
                "idCd=" + idCd +
                ", idArtista=" + idArtista +
                '}';
    }
}
