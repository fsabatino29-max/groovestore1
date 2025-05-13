package model.bean;

import java.util.Objects;

public class Utente {
    private int id;
    private String nome;
    private String cognome;
    private String email;
    private String pass;
    private String data_nascita;
    private String telefono;
    private String citta;
    private String via;
    private String cap;
    private String provincia;

    public Utente(){}

    public Utente(String nome, String cognome, String email, String pass, String data_nascita, String telefono, String citta, String via, String cap, String provincia) {
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.pass = pass;
        this.data_nascita = data_nascita;
        this.telefono = telefono;
        this.citta = citta;
        this.via = via;
        this.cap = cap;
        this.provincia = provincia;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getData_nascita() {
        return data_nascita;
    }

    public void setData_nascita(String data_nascita) {
        this.data_nascita = data_nascita;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getCap() {
        return cap;
    }

    public void setCap(String cap) {
        this.cap = cap;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Utente utente = (Utente) o;
        return id == utente.id && Objects.equals(nome, utente.nome) && Objects.equals(cognome, utente.cognome) && Objects.equals(email, utente.email) && Objects.equals(pass, utente.pass) && Objects.equals(data_nascita, utente.data_nascita) && Objects.equals(telefono, utente.telefono) && Objects.equals(citta, utente.citta) && Objects.equals(via, utente.via) && Objects.equals(cap, utente.cap) && Objects.equals(provincia, utente.provincia);
    }

    @Override
    public String toString() {
        return "Utente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", email='" + email + '\'' +
                ", pass='" + pass + '\'' +
                ", data_nascita='" + data_nascita + '\'' +
                ", telefono='" + telefono + '\'' +
                ", citta='" + citta + '\'' +
                ", via='" + via + '\'' +
                ", cap='" + cap + '\'' +
                ", provincia='" + provincia + '\'' +
                '}';
    }
}
