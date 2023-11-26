package com.example.myact.model;

import java.io.Serializable;

public class ElementoDetails implements Serializable {


    private int idElementod;
    private int quantita;
    private String note;
    private String tavolo;

    private Elemento elem;

    public Elemento getElem() {
        return elem;
    }

    public void setElem(Elemento elem) {
        this.elem = elem;
    }

    public int getIdElementod() {
        return idElementod;
    }

    public void setIdElementod(int idElementod) {
        this.idElementod = idElementod;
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

    @Override
    public String toString() {
        return "ElementoDetails{" +
                "id_elementod"+idElementod+
                ", quantita=" + quantita +
                ", note='" + note + '\'' +
                ", tavolo='" + tavolo + '\'' +
                " elem="+elem+
                '}';
    }
}
