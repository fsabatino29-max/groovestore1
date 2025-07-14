package model.bean;

import java.util.Objects;

public class Produrre2 {
    private int idVinile;
    private int idArtista;

    public Produrre2() {
    }

    public Produrre2(int idVinile, int idArtista) {
        this.idVinile = idVinile;
        this.idArtista = idArtista;
    }

    public int getIdVinile() {
        return idVinile;
    }

    public void setIdVinile(int idVinile) {
        this.idVinile = idVinile;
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
        Produrre2 produrre2 = (Produrre2) o;
        return idVinile == produrre2.idVinile && idArtista == produrre2.idArtista;
    }

    @Override
    public String toString() {
        return "Produrre2{" +
                "idVinile=" + idVinile +
                ", idArtista=" + idArtista +
                '}';
    }
}
