package com.example.myact.model;

import java.io.Serializable;

public class ElementoDetailsDTO implements Serializable {

    private int id;
    private int quantita;
    private String note;
    private String tavolo;
    private String fk_elemento;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getTavolo() {
        return tavolo;
    }

    public void setTavolo(String tavolo) {
        this.tavolo = tavolo;
    }

    public String getFk_elemento() {
        return fk_elemento;
    }

    public void setFk_elemento(String fk_elemento) {
        this.fk_elemento = fk_elemento;
    }


}
