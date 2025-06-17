package model.bean;

import java.util.Objects;

public class CardHome {
    private String nomeArtista;
    private String nomeVinile;
    private String genereVinile;
    private double prezzo;
    private int quantita;
    private String immagine1;

    public CardHome() {
    }

    public CardHome(String nomeArtista, String nomeVinile, String genereVinile, double prezzo, int quantita, String immagine1) {
        this.nomeArtista = nomeArtista;
        this.nomeVinile = nomeVinile;
        this.genereVinile = genereVinile;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.immagine1 = immagine1;
    }

    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }

    public String getNomeVinile() {
        return nomeVinile;
    }

    public void setNomeVinile(String nomeVinile) {
        this.nomeVinile = nomeVinile;
    }

    public String getGenereVinile() {
        return genereVinile;
    }

    public void setGenereVinile(String genereVinile) {
        this.genereVinile = genereVinile;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public String getImmagine1() {
        return immagine1;
    }

    public void setImmagine1(String immagine1) {
        this.immagine1 = immagine1;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CardHome cardHome = (CardHome) o;
        return Double.compare(prezzo, cardHome.prezzo) == 0 && quantita == cardHome.quantita && Objects.equals(nomeArtista, cardHome.nomeArtista) && Objects.equals(nomeVinile, cardHome.nomeVinile) && Objects.equals(genereVinile, cardHome.genereVinile) && Objects.equals(immagine1, cardHome.immagine1);
    }

    @Override
    public String toString() {
        return "CardHome{" +
                "nomeArtista='" + nomeArtista + '\'' +
                ", nomeVinile='" + nomeVinile + '\'' +
                ", genereVinile='" + genereVinile + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", immagine1='" + immagine1 + '\'' +
                '}';
    }
}
