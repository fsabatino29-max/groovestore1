package model.bean;

import java.util.Objects;

public class CarrelloContenere1Cd {
    public int idCarrello;
    public int idUtente;
    public int idCd;
    private String nomeCd;
    private String genereCd;
    private double prezzo;
    private int quantita;
    private String immagine1;
    private String immagine2;

    public CarrelloContenere1Cd() {
    }

    public CarrelloContenere1Cd(String nomeCd, String genereCd, double prezzo, int quantita, String immagine1, String immagine2) {
        this.nomeCd = nomeCd;
        this.genereCd = genereCd;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.immagine1 = immagine1;
        this.immagine2 = immagine2;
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

    public int getIdCd() {
        return idCd;
    }

    public void setIdCd(int idCd) {
        this.idCd = idCd;
    }

    public String getNomeCd() {
        return nomeCd;
    }

    public void setNomeCd(String nomeCd) {
        this.nomeCd = nomeCd;
    }

    public String getGenereCd() {
        return genereCd;
    }

    public void setGenereCd(String genereCd) {
        this.genereCd = genereCd;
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

    public String getImmagine2() {
        return immagine2;
    }

    public void setImmagine2(String immagine2) {
        this.immagine2 = immagine2;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CarrelloContenere1Cd that)) return false;
        return idCarrello == that.idCarrello && idUtente == that.idUtente && idCd == that.idCd && Double.compare(prezzo, that.prezzo) == 0 && quantita == that.quantita && Objects.equals(nomeCd, that.nomeCd) && Objects.equals(genereCd, that.genereCd) && Objects.equals(immagine1, that.immagine1) && Objects.equals(immagine2, that.immagine2);
    }

    @Override
    public String toString() {
        return "CarrelloContenere1Cd{" +
                "idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                ", idCd=" + idCd +
                ", nomeCd='" + nomeCd + '\'' +
                ", genereCd='" + genereCd + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", immagine1='" + immagine1 + '\'' +
                ", immagine2='" + immagine2 + '\'' +
                '}';
    }
}

