package model.bean;

import java.util.Objects;

public class Cd {
    private int id;
    private String genere;
    private String nome;
    private double prezzo;
    private int quantita;
    private String immagine1;
    private String immagine2;

    public Cd() {
    }

    public Cd(String genere, String nome, double prezzo, int quantita, String immagine1, String immagine2) {
        this.genere = genere;
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.immagine1 = immagine1;
        this.immagine2 = immagine2;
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

    public String getImmagine2() {
        return immagine2;
    }

    public void setImmagine2(String immagine2) {
        this.immagine2 = immagine2;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cd cd = (Cd) o;
        return id == cd.id && Double.compare(prezzo, cd.prezzo) == 0 && quantita == cd.quantita && Objects.equals(genere, cd.genere) && Objects.equals(nome, cd.nome) && Objects.equals(immagine1, cd.immagine1) && Objects.equals(immagine2, cd.immagine2);
    }

    @Override
    public String toString() {
        return "Cd{" +
                "id=" + id +
                ", genere='" + genere + '\'' +
                ", nome='" + nome + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", immagine1='" + immagine1 + '\'' +
                ", immagine2='" + immagine2 + '\'' +
                '}';
    }
    public String toJSON(){
        return "{\"IdCd\":\""+id+"\",\"genere\":\""+genere+"\",\"nome\":\""+nome+"\",\"prezzo\":\""+prezzo+"\",\"quantita\":\""+quantita+"\",\"immagine1\":\""+immagine1+"\",\"immagine2\":\""+immagine2+"\"}";
    }
}
