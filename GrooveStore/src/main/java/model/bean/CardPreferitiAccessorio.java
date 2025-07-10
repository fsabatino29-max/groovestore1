package model.bean;

import java.util.Objects;

public class CardPreferitiAccessorio {
    private String nome;
    private double prezzo;
    private int quantita;
    private String descrizione;
    private String immagine1;
    private int idUtente;
    private int idAccessorio;
    private boolean preferito;

    public CardPreferitiAccessorio() {
    }

    public CardPreferitiAccessorio(String nome, double prezzo, int quantita, String descrizione, String immagine1, int idUtente, int idAccessorio, boolean preferito) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.descrizione = descrizione;
        this.immagine1 = immagine1;
        this.idUtente = idUtente;
        this.idAccessorio = idAccessorio;
        this.preferito = preferito;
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

    public boolean isPreferito() {
        return preferito;
    }

    public void setPreferito(boolean preferito) {
        this.preferito = preferito;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CardPreferitiAccessorio that)) return false;
        return Double.compare(prezzo, that.prezzo) == 0 && quantita == that.quantita && idUtente == that.idUtente && idAccessorio == that.idAccessorio && preferito == that.preferito && Objects.equals(nome, that.nome) && Objects.equals(descrizione, that.descrizione) && Objects.equals(immagine1, that.immagine1);
    }

    @Override
    public String toString() {
        return "CardPreferitiAccessorio{" +
                "nome='" + nome + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", descrizione='" + descrizione + '\'' +
                ", immagine1='" + immagine1 + '\'' +
                ", idUtente=" + idUtente +
                ", idAccessorio=" + idAccessorio +
                ", preferito=" + preferito +
                '}';
    }


    public String toJSON() {
        return "{" +
                "\"nome\":\"" + nome + "\"," +
                "\"prezzo\":" + prezzo + "," +
                "\"quantita\":" + quantita + "," +
                "\"descrizione\":\"" + descrizione + "\"," +
                "\"immagine1\":\"" + immagine1 + "\"," +
                "\"idUtente\":" + idUtente + "," +
                "\"idAccessorio\":" + idAccessorio + "," +
                "\"preferito\":" + preferito +
                "}";
    }
}
