package com.example.myact.model;

public class MenuSup {

    private int idMenu;

    private String nomeMenu;


    public MenuSup(int idMenu, String nomeMenu) {
        this.idMenu = idMenu;
        this.nomeMenu = nomeMenu;
    }

    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public String getNomeMenu() {
        return nomeMenu;
    }

    public void setNomeMenu(String nomeMenu) {
        this.nomeMenu = nomeMenu;
    }

    public MenuSup(String nomemenu) {
        this.nomeMenu = nomeMenu;
    }

    public MenuSup()
    {

    }



    @Override
    public String toString() {
        return "MenuSup{" +
                "idMenu=" + idMenu +
                ", nomeMenu='" + nomeMenu + '\'' +
                '}';
    }
}
