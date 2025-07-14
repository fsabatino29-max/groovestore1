package model.bean;

import java.util.Objects;

public class Artisti {
    private int id;
    private String nome;
    private String nazionalita;
    private String genere;
    private int giorno_nascita;
    private int mese_nascita;
    private int anno_nascita;
    private String descrizione;
    private String immagine1;
    private String immagine2;

    public Artisti() {
    }

    public Artisti(String nome, String nazionalita, String genere, int giorno_nascita, int mese_nascita, int anno_nascita, String descrizione, String immagine1, String immagine2) {
        this.nome = nome;
        this.nazionalita = nazionalita;
        this.genere = genere;
        this.giorno_nascita = giorno_nascita;
        this.mese_nascita = mese_nascita;
        this.anno_nascita = anno_nascita;
        this.descrizione = descrizione;
        this.immagine1 = immagine1;
        this.immagine2 = immagine2;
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

    public String getNazionalita() {
        return nazionalita;
    }

    public void setNazionalita(String nazionalita) {
        this.nazionalita = nazionalita;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public int getGiorno_nascita() {
        return giorno_nascita;
    }

    public void setGiorno_nascita(int giorno_nascita) {
        this.giorno_nascita = giorno_nascita;
    }

    public int getMese_nascita() {
        return mese_nascita;
    }

    public void setMese_nascita(int mese_nascita) {
        this.mese_nascita = mese_nascita;
    }

    public int getAnno_nascita() {
        return anno_nascita;
    }

    public void setAnno_nascita(int anno_nascita) {
        this.anno_nascita = anno_nascita;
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

    public String getImmagine2() {
        return immagine2;
    }

    public void setImmagine2(String immagine2) {
        this.immagine2 = immagine2;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Artisti artisti = (Artisti) o;
        return id == artisti.id && giorno_nascita == artisti.giorno_nascita && mese_nascita == artisti.mese_nascita && anno_nascita == artisti.anno_nascita && Objects.equals(nome, artisti.nome) && Objects.equals(nazionalita, artisti.nazionalita) && Objects.equals(genere, artisti.genere) && Objects.equals(descrizione, artisti.descrizione) && Objects.equals(immagine1, artisti.immagine1) && Objects.equals(immagine2, artisti.immagine2);
    }

    @Override
    public String toString() {
        return "Artisti{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", nazionalita='" + nazionalita + '\'' +
                ", genere='" + genere + '\'' +
                ", giorno_nascita=" + giorno_nascita +
                ", mese_nascita=" + mese_nascita +
                ", anno_nascita=" + anno_nascita +
                ", descrizione='" + descrizione + '\'' +
                ", immagine1='" + immagine1 + '\'' +
                ", immagine2='" + immagine2 + '\'' +
                '}';
    }

    public String toJSON() {
        return "{" +
                "\"idArtista\":" + id + "," +
                "\"nome\":\"" + nome + "\"," +
                "\"nazionalita\":\"" + nazionalita + "\"," +
                "\"genere\":\"" + genere + "\"," +
                "\"giorno_nascita\":" + giorno_nascita + "," +
                "\"mese_nascita\":" + mese_nascita + ","+
                "\"anno_nascita\":" + anno_nascita + "," +
                "\"descrizione\":\"" + descrizione + "\"," +
                "\"immagine1\":\"" + immagine1 + "\"," +
                "\"immagine2\":\"" + immagine2 + "\"" +
                '}';
    }

}
