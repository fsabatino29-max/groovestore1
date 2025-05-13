package model.bean;

import java.util.Objects;

public class Artisti {
    private int id;
    private String nome;
    private String cognome;
    private String genere;
    private int giorno_nascita;
    private int mese_nascita;
    private int anno_nascita;
    private String descrizione;
    private String immagine1;

    public Artisti() {
    }

    public Artisti(String nome, String cognome, String genere, int giorno_nascita, int mese_nascita, int anno_nascita, String descrizione, String immagine1) {
        this.nome = nome;
        this.cognome = cognome;
        this.genere = genere;
        this.giorno_nascita = giorno_nascita;
        this.mese_nascita = mese_nascita;
        this.anno_nascita = anno_nascita;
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

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Artisti artisti = (Artisti) o;
        return id == artisti.id && giorno_nascita == artisti.giorno_nascita && Objects.equals(nome, artisti.nome) && Objects.equals(cognome, artisti.cognome) && Objects.equals(genere, artisti.genere) && Objects.equals(mese_nascita, artisti.mese_nascita) && Objects.equals(anno_nascita, artisti.anno_nascita) && Objects.equals(descrizione, artisti.descrizione) && Objects.equals(immagine1, artisti.immagine1);
    }

    @Override
    public String toString() {
        return "Artisti{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", genere='" + genere + '\'' +
                ", giorno_nascita=" + giorno_nascita +
                ", mese_nascita='" + mese_nascita + '\'' +
                ", anno_nascita='" + anno_nascita + '\'' +
                ", descrizione='" + descrizione + '\'' +
                ", immagine1='" + immagine1 + '\'' +
                '}';
    }
}
