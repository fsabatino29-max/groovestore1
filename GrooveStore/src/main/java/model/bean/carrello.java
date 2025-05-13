package model.bean;

import java.util.Objects;

public class carrello {
    private int idCarrello;
    private int idUtente;

    public carrello(int idCarrello, int idUtente) {
        this.idCarrello = idCarrello;
        this.idUtente = idUtente;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        carrello carrello = (carrello) o;
        return idCarrello == carrello.idCarrello && idUtente == carrello.idUtente;
    }

    @Override
    public String toString() {
        return "carrello{" +
                "idCarrello=" + idCarrello +
                ", idUtente=" + idUtente +
                '}';
    }
}
