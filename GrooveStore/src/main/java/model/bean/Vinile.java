package model.bean;

import java.util.Objects;

public class Vinile {
    private int id;
    private String genere;
    private String nome;
    private double prezzo;
    private int quantita;
    private String immagine1;

    public Vinile() {
    }

    public Vinile(String genere, String nome, double prezzo, int quantita, String immagine1) {
        this.genere = genere;
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.immagine1 = immagine1;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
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

    public String getImmagine1() {
        return immagine1;
    }

    public void setImmagine1(String immagine1) {
        this.immagine1 = immagine1;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vinile vinile = (Vinile) o;
        return id == vinile.id && Double.compare(prezzo, vinile.prezzo) == 0 && quantita == vinile.quantita && Objects.equals(genere, vinile.genere) && Objects.equals(nome, vinile.nome) && Objects.equals(immagine1, vinile.immagine1);
    }

    @Override
    public String toString() {
        return "Vinile{" +
                "id=" + id +
                ", genere='" + genere + '\'' +
                ", nome='" + nome + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", immagine1='" + immagine1 + '\'' +
                '}';
    }
}
