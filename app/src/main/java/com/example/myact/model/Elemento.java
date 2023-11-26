package com.example.myact.model;

import java.io.Serializable;

public class Elemento implements Serializable {


    private int idElemento;
    private String nome;
    private float prezzo;

    private String ingredienti;

    private String allergeni;

    public CategoriaPiatto getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaPiatto categoria) {
        this.categoria = categoria;
    }

    public LinguaPiatto getLingua() {
        return lingua;
    }

    public void setLingua(LinguaPiatto lingua) {
        this.lingua = lingua;
    }


    private CategoriaPiatto categoria;

    private LinguaPiatto lingua;

    public String getMenu() {
        return menu;
    }

    public void setMenu(String menu) {
        this.menu = menu;
    }

    private String menu;


    @Override
    public String toString() {
        return "Elemento{" +
                "idElemento=" + idElemento +
                ", nome='" + nome + '\'' +
                ", prezzo=" + prezzo +
                ", ingredienti='" + ingredienti + '\'' +
                ", allergeni='" + allergeni + '\'' +
                ", categoria='" + categoria + '\'' +
                ", lingua='" + lingua + '\'' +
                ",menu=" +menu+
                '}';
    }

    public int getIdElemento() {
        return idElemento;
    }

    public void setIdElemento(int idElemento) {
        this.idElemento = idElemento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(float prezzo) {
        this.prezzo = prezzo;
    }

    public String getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(String ingredienti) {
        this.ingredienti = ingredienti;
    }

    public String getAllergeni() {
        return allergeni;
    }

    public void setAllergeni(String allergeni) {
        this.allergeni = allergeni;
    }


}
