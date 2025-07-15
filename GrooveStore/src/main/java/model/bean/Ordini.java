package model.bean;

import java.util.Objects;

public class Ordini {
    private int codiceOrdine;
    private int idCarrello;
    private int idUtente;
    private String dataOrdine;
    private String stato;
    private String metodoPagamento;
    private double totale;

    public Ordini() {
    }

    public Ordini(int idCarrello, int idUtente, String dataOrdine, String stato, String metodoPagamento, double totale) {
        this.idCarrello = idCarrello;
        this.idUtente = idUtente;
        this.dataOrdine = dataOrdine;
        this.stato = stato;
        this.metodoPagamento = metodoPagamento;
        this.totale = totale;
    }

    public Ordini(int codiceOrdine,String dataOrdine, String stato, String metodoPagamento, double totale) {
        this.codiceOrdine = codiceOrdine;
        this.dataOrdine = dataOrdine;
        this.stato = stato;
        this.metodoPagamento = metodoPagamento;
        this.totale = totale;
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

    public String getDataOrdine() {
        return dataOrdine;
    }

    public void setDataOrdine(String dataOrdine) {
        this.dataOrdine = dataOrdine;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public String getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public double getTotale() {
        return totale;
    }

    public void setTotale(double totale) {
        this.totale = totale;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ordini ordini = (Ordini) o;
        return codiceOrdine == ordini.codiceOrdine && idCarrello == ordini.idCarrello && idUtente == ordini.idUtente && Double.compare(totale, ordini.totale) == 0 && Objects.equals(dataOrdine, ordini.dataOrdine) && Objects.equals(stato, ordini.stato) && Objects.equals(metodoPagamento, ordini.metodoPagamento);
    }

    @Override
    public String toString() {
        return "Ordini{" +
                "codiceOrdine=" + codiceOrdine +
                ", idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                ", dataOrdine='" + dataOrdine + '\'' +
                ", stato='" + stato + '\'' +
                ", metodoPagamento='" + metodoPagamento + '\'' +
                ", totale=" + totale +
                '}';
    }

    public String toJSON() {
        return "{" +
                "\"codiceOrdine\":" + codiceOrdine + "," +
                "\"idCarrello\":" + idCarrello + "," +
                "\"idUtente\":" + idUtente + "," +
                "\"dataOrdine\":\"" + dataOrdine + "\"," +
                "\"stato\":\"" + stato + "\"," +
                "\"metodoPagamento\":\"" + metodoPagamento + "\"," +
                "\"totale\":" + totale +
                '}';
    }

}
