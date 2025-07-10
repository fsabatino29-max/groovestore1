package model.bean;

import java.util.Objects;

public class CardPreferitiVinile {
    private String nomeArtista;
    private String nomeVinile;
    private String genereVinile;
    private double prezzo;
    private int quantita;
    private String immagine1;
    private int idUtente;
    private int idVinile;
    private boolean preferito;

    public CardPreferitiVinile() {
    }

    public CardPreferitiVinile(String nomeArtista, String nomeVinile, String genereVinile, double prezzo, int quantita, String immagine1, int idUtente, int idVinile, boolean preferito) {
        this.nomeArtista = nomeArtista;
        this.nomeVinile = nomeVinile;
        this.genereVinile = genereVinile;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.immagine1 = immagine1;
        this.idUtente = idUtente;
        this.idVinile = idVinile;
        this.preferito = preferito;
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
        if (!(o instanceof CardPreferitiVinile that)) return false;
        return Double.compare(prezzo, that.prezzo) == 0 && quantita == that.quantita && idUtente == that.idUtente && idVinile == that.idVinile && preferito == that.preferito && Objects.equals(nomeArtista, that.nomeArtista) && Objects.equals(nomeVinile, that.nomeVinile) && Objects.equals(genereVinile, that.genereVinile) && Objects.equals(immagine1, that.immagine1);
    }

    @Override
    public String toString() {
        return "CardPreferitiVinile{" +
                "nomeArtista='" + nomeArtista + '\'' +
                ", nomeVinile='" + nomeVinile + '\'' +
                ", genereVinile='" + genereVinile + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", immagine1='" + immagine1 + '\'' +
                ", idUtente=" + idUtente +
                ", idVinile=" + idVinile +
                ", preferito=" + preferito +
                '}';
    }

    public String toJSON() {
        return "{" +
                "\"nomeArtista\":\"" + nomeArtista + "\"," +
                "\"nomeVinile\":\"" + nomeVinile + "\"," +
                "\"genereVinile\":\"" + genereVinile + "\"," +
                "\"prezzo\":" + prezzo + "," +
                "\"quantita\":" + quantita + "," +
                "\"immagine1\":\"" + immagine1 + "\"," +
                "\"idUtente\":" + idUtente + "," +
                "\"idVinile\":" + idVinile + "," +
                "\"preferito\":" + preferito +
                "}";
    }
}
