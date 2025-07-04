package model.bean;

import java.util.Objects;

public class CardVinile {
    private String nomeArtista;
    private String nomeVinile;
    private String genereVinile;
    private double prezzo;
    private int quantita;
    private String immagine1;

    public CardVinile() {
    }

    public CardVinile(String nomeArtista, String nomeVinile, String genereVinile, double prezzo, int quantita, String immagine1) {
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

    public String getNomeVinile() {
        return nomeVinile;
    }

    public String getGenereVinile() {
        return genereVinile;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public int getQuantita() {
        return quantita;
    }

    public String getImmagine1() {
        return immagine1;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CardVinile that)) return false;
        return Double.compare(prezzo, that.prezzo) == 0 && quantita == that.quantita && Objects.equals(nomeArtista, that.nomeArtista) && Objects.equals(nomeVinile, that.nomeVinile) && Objects.equals(genereVinile, that.genereVinile) && Objects.equals(immagine1, that.immagine1);
    }

    @Override
    public String toString() {
        return "CardVinile{" +
                "nomeArtista='" + nomeArtista + '\'' +
                ", nomeVinile='" + nomeVinile + '\'' +
                ", genereVinile='" + genereVinile + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", immagine1='" + immagine1 + '\'' +
                '}';
    }

    public String toJSON(){
        return "{\"nomeArtista\":\""+nomeArtista+"\",\"nomeVinile\":\""+nomeVinile+"\",\"genereVinile\":\""+genereVinile+"\",\"prezzo\":\""+prezzo+"\",\"quantita\":\""+quantita+"\",\"immagine1\":\""+immagine1+"\"}";
    }
}
