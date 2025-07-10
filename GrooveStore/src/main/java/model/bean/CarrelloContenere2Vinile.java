package model.bean;

import java.util.Objects;

public class CarrelloContenere2Vinile {
    private int idCarrello;
    private int idUtente;
    private int idVinile;
    private String nomeArtista;
    private String nomeVinile;
    private String genereVinile;
    private double prezzo;
    private int qtaCd;
    private String immagine1;

    public CarrelloContenere2Vinile() {
    }

    public CarrelloContenere2Vinile(int idCarrello, int idUtente, int idVinile, String nomeArtista, String nomeVinile, String genereVinile, double prezzo, int qtaCd, String immagine1) {
        this.idCarrello = idCarrello;
        this.idUtente = idUtente;
        this.idVinile = idVinile;
        this.nomeArtista = nomeArtista;
        this.nomeVinile = nomeVinile;
        this.genereVinile = genereVinile;
        this.prezzo = prezzo;
        this.qtaCd = qtaCd;
        this.immagine1 = immagine1;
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

    public int getIdVinile() {
        return idVinile;
    }

    public void setIdVinile(int idVinile) {
        this.idVinile = idVinile;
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

    public int getQtaCd() {
        return qtaCd;
    }

    public void setQtaCd(int qtaCd) {
        this.qtaCd = qtaCd;
    }

    public String getImmagine1() {
        return immagine1;
    }

    public void setImmagine1(String immagine1) {
        this.immagine1 = immagine1;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CarrelloContenere2Vinile that)) return false;
        return idCarrello == that.idCarrello && idUtente == that.idUtente && idVinile == that.idVinile && Double.compare(prezzo, that.prezzo) == 0 && qtaCd == that.qtaCd && Objects.equals(nomeArtista, that.nomeArtista) && Objects.equals(nomeVinile, that.nomeVinile) && Objects.equals(genereVinile, that.genereVinile) && Objects.equals(immagine1, that.immagine1);
    }

    @Override
    public String toString() {
        return "CarrelloContenere2Vinile{" +
                "idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                ", idVinile=" + idVinile +
                ", nomeArtista='" + nomeArtista + '\'' +
                ", nomeVinile='" + nomeVinile + '\'' +
                ", genereVinile='" + genereVinile + '\'' +
                ", prezzo=" + prezzo +
                ", qtaCd=" + qtaCd +
                ", immagine1='" + immagine1 + '\'' +
                '}';
    }

    public String toJSON() {
        return "{" +
                "\"idCarrello\":" + idCarrello + "," +
                "\"idUtente\":" + idUtente + "," +
                "\"idVinile\":" + idVinile + "," +
                "\"nomeArtista\":\"" + nomeArtista + "\"," +
                "\"nomeVinile\":\"" + nomeVinile + "\"," +
                "\"genereVinile\":\"" + genereVinile + "\"," +
                "\"prezzo\":" + prezzo + "," +
                "\"qtaCd\":" + qtaCd + "," +
                "\"immagine1\":\"" + immagine1 + "\"," +
                "\"immagine2\":\"" + null + "\"" +
                "}";
    }
}
