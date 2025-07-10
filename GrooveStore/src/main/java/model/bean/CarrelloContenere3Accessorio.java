package model.bean;

import java.util.Objects;

public class CarrelloContenere3Accessorio {
    private int idCarrello;
    private int idUtente;
    private int idAccessorio;
    private String nomeAccessorio;
    private double prezzo;
    private int qtaCd;
    private String immagine1;

    public CarrelloContenere3Accessorio() {
    }

    public CarrelloContenere3Accessorio(int idCarrello, int idUtente, int idAccessorio, String nomeAccessorio, double prezzo, int qtaCd, String immagine1) {
        this.idCarrello = idCarrello;
        this.idUtente = idUtente;
        this.idAccessorio = idAccessorio;
        this.nomeAccessorio = nomeAccessorio;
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

    public int getIdAccessorio() {
        return idAccessorio;
    }

    public void setIdAccessorio(int idAccessorio) {
        this.idAccessorio = idAccessorio;
    }

    public String getNomeAccessorio() {
        return nomeAccessorio;
    }

    public void setNomeAccessorio(String nomeAccessorio) {
        this.nomeAccessorio = nomeAccessorio;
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
        if (!(o instanceof CarrelloContenere3Accessorio that)) return false;
        return idCarrello == that.idCarrello && idUtente == that.idUtente && idAccessorio == that.idAccessorio && Double.compare(prezzo, that.prezzo) == 0 && qtaCd == that.qtaCd && Objects.equals(nomeAccessorio, that.nomeAccessorio) && Objects.equals(immagine1, that.immagine1);
    }



    @Override
    public String toString() {
        return "CarrelloContenere3Accessorio{" +
                "idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                ", idAccessorio=" + idAccessorio +
                ", nomeAccessorio='" + nomeAccessorio + '\'' +
                ", prezzo=" + prezzo +
                ", qtaCd=" + qtaCd +
                ", immagine1='" + immagine1 + '\'' +
                '}';
    }

    public String toJSON() {
        return "{" +
                "\"idCarrello\":" + idCarrello + "," +
                "\"idUtente\":" + idUtente + "," +
                "\"idAccessorio\":" + idAccessorio + "," +
                "\"nomeAccessorio\":\"" + nomeAccessorio + "\"," +
                "\"prezzo\":" + prezzo + "," +
                "\"qtaCd\":" + qtaCd + "," +
                "\"immagine1\":\"" + immagine1 + "\"" +
                "}";
    }
}
