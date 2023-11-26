package com.example.myact.model;

public enum CategoriaPiatto {

    ANTIPASTI ("Antipasti"),
    PRIMI ("Primi"),
    SECONDI ("Secondi"),
    CONTORNI ("Contorni"),
    DESSERT ("Dessert"),
    BEVANDE ("Bevande");


    public String getCategoriapiatto() {
        return categoriapiatto;
    }

    private final String categoriapiatto;

    CategoriaPiatto(String categoriapiatto) {
        this.categoriapiatto = categoriapiatto;
    }
}
