package model.bean;

import java.util.Objects;

public class Accessorio {
    private int id;
    private String nome;
    private double prezzo;
    private int quantita;
    private String descrizione;
    private String immagine1;

    public Accessorio() {
    }

    public Accessorio(String nome, double prezzo, int quantita, String descrizione, String immagine1) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.descrizione = descrizione;
        this.immagine1 = immagine1;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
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
        Accessorio that = (Accessorio) o;
        return id == that.id && prezzo == that.prezzo && quantita == that.quantita && Objects.equals(nome, that.nome) && Objects.equals(descrizione, that.descrizione) && Objects.equals(immagine1, that.immagine1);
    }

    @Override
    public String toString() {
        return "Accessorio{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", descrizione='" + descrizione + '\'' +
                ", immagine1='" + immagine1 + '\'' +
                '}';
    }

    public String toJSON() {
        return "{" +
                "\"idAccessorio\":" + id + "," +
                "\"nome\":\"" + nome + "\"," +
                "\"prezzo\":" + prezzo + "," +
                "\"quantita\":" + quantita + "," +
                "\"descrizione\":\"" + descrizione + "\"," +
                "\"immagine1\":\"" + immagine1 + "\"" +
                "}";
    }
}
