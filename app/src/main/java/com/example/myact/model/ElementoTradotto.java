package com.example.myact.model;

import java.io.Serializable;

public class ElementoTradotto implements Serializable {

    private String nome;
    private String ingredienti;
    private String categoriaPiatto;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(String ingredienti) {
        this.ingredienti = ingredienti;
    }
    public String getCategoriaPiatto() {
        return categoriaPiatto;
    }

    public void setCategoriaPiatto(String categoriaPiatto) {
        this.categoriaPiatto = categoriaPiatto;
    }
}
