package model.bean;

import java.util.Objects;

public class CardCd {
    private String nomeArtista;
    private String nomeCd;
    private String genereCd;
    private double prezzo;
    private int quantita;
    private String immagine1;
    private String immagine2;

    public CardCd() {
    }

    public CardCd(String nomeArtista, String nomeCd, String genereCd, double prezzo, int quantita, String immagine1, String immagine2) {
        this.nomeArtista = nomeArtista;
        this.nomeCd = nomeCd;
        this.genereCd = genereCd;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.immagine1 = immagine1;
        this.immagine2 = immagine2;
    }

    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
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
        if (!(o instanceof CardCd cardCd)) return false;
        return Double.compare(prezzo, cardCd.prezzo) == 0 && quantita == cardCd.quantita && Objects.equals(nomeArtista, cardCd.nomeArtista) && Objects.equals(nomeCd, cardCd.nomeCd) && Objects.equals(genereCd, cardCd.genereCd) && Objects.equals(immagine1, cardCd.immagine1) && Objects.equals(immagine2, cardCd.immagine2);
    }

    @Override
    public String toString() {
        return "CardCd{" +
                "nomeArtista='" + nomeArtista + '\'' +
                ", nomeCd='" + nomeCd + '\'' +
                ", genereCd='" + genereCd + '\'' +
                ", prezzo=" + prezzo +
                ", quantita=" + quantita +
                ", immagine1='" + immagine1 + '\'' +
                ", immagine2='" + immagine2 + '\'' +
                '}';
    }

    public String toJSON(){
        return "{\"nomeArtista\":\""+nomeArtista+"\",\"nomeCd\":\""+nomeCd+"\",\"genereCd\":\""+genereCd+"\",\"prezzo\":\""+prezzo+"\",\"quantita\":\""+quantita+"\",\"immagine1\":\""+immagine1+"\",\"immagine2\":\""+immagine2+"\"}";
    }
}
