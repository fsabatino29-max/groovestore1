package model.bean;

import java.util.Objects;

public class CarrelloContenereProdotti {
    private int id;
    private int codiceOrdine;
    private int idCarrello;
    private int idUtente;
    private int idProdotto;
    private String tipo;
    private String nomeProdotto;
    private int qtaProdotto;
    private double prezzoProdotto;

    public CarrelloContenereProdotti() {
    }

    public CarrelloContenereProdotti(int id, int codiceOrdine, int idCarrello, int idUtente, int idProdotto,String tipo ,String nomeProdotto, int qtaProdotto,double prezzoProdotto) {
        this.id = id;
        this.codiceOrdine = codiceOrdine;
        this.idCarrello = idCarrello;
        this.idUtente = idUtente;
        this.idProdotto = idProdotto;
        this.tipo = tipo;
        this.nomeProdotto = nomeProdotto;
        this.qtaProdotto = qtaProdotto;
        this.prezzoProdotto = prezzoProdotto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCodiceOrdine() {
        return codiceOrdine;
    }

    public void setCodiceOrdine(int codiceOrdine) {
        this.codiceOrdine = codiceOrdine;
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

    public int getIdProdotto() {
        return idProdotto;
    }

    public void setIdProdotto(int idProdotto) {
        this.idProdotto = idProdotto;
    }

    public String getNomeProdotto() {
        return nomeProdotto;
    }

    public void setNomeProdotto(String nomeProdotto) {
        this.nomeProdotto = nomeProdotto;
    }

    public int getQtaProdotto() {
        return qtaProdotto;
    }

    public void setQtaProdotto(int qtaProdotto) {
        this.qtaProdotto = qtaProdotto;
    }

    public double getPrezzoProdotto() {
        return prezzoProdotto;
    }

    public void setPrezzoProdotto(double prezzoProdotto) {
        this.prezzoProdotto = prezzoProdotto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CarrelloContenereProdotti that)) return false;
        return id == that.id && codiceOrdine == that.codiceOrdine && idCarrello == that.idCarrello && idUtente == that.idUtente && idProdotto == that.idProdotto && qtaProdotto == that.qtaProdotto && Double.compare(prezzoProdotto, that.prezzoProdotto) == 0 && Objects.equals(tipo, that.tipo) && Objects.equals(nomeProdotto, that.nomeProdotto);
    }

    @Override
    public String toString() {
        return "CarrelloContenereProdotti{" +
                "id=" + id +
                ", codiceOrdine=" + codiceOrdine +
                ", idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                ", idProdotto=" + idProdotto +
                ", tipo='" + tipo + '\'' +
                ", nomeProdotto='" + nomeProdotto + '\'' +
                ", qtaProdotto=" + qtaProdotto +
                ", prezzoProdotto=" + prezzoProdotto +
                '}';
    }
}
