package com.example.myact.model;

import java.io.Serializable;

public class Attivita implements Serializable {

    private int idAttivita;
    private String nomeAttivita;
    private String indirizzoAttivita;
    private String cittaAttivita;
    private String telefonoAttivita;
    private String tipoAttivita;



    String imageUri;

    public String getImageUri() {
        return imageUri;
    }

    public void setImageUri(String imageUri) {
        this.imageUri = imageUri;
    }

    @Override
    public String toString(){
        return "Attivita {" +
                "idAttivita="+ idAttivita +
                ",nomeAttivita="+ nomeAttivita + '\'' +
                ",indirizzoAttivita="+ indirizzoAttivita + '\'' +
                ",cittaAttivita="+ cittaAttivita + '\'' +
                ",telefonoAttivita="+ telefonoAttivita + '\'' +
                ",tipoAttivita="+ tipoAttivita +'\'' +
                ",imageUri="+ imageUri +'\'' +
                '}';
    }

    //GETTER/SETTER
    public int getIdAttivita() {
        return idAttivita;
    }

    public void setIdAttivita(int idAttivita) {
        this.idAttivita = idAttivita;
    }
    public String getNomeAttivita() {
        return nomeAttivita;
    }

    public void setNomeAttivita(String nomeAttivita) {
        this.nomeAttivita = nomeAttivita;
    }

    public String getIndirizzoAttivita() {
        return indirizzoAttivita;
    }

    public void setIndirizzoAttivita(String indirizzoAttivita) {
        this.indirizzoAttivita = indirizzoAttivita;
    }




    public String getCittaAttivita() {
        return cittaAttivita;
    }
    public void setCittaAttivita(String cittaAttivita) {
        this.cittaAttivita = cittaAttivita;
    }
    public String getTelefonoAttivita() {
        return telefonoAttivita;
    }

    public void setTelefonoAttivita(String telefonoAttivita) {
        this.telefonoAttivita = telefonoAttivita;
    }

    public String getTipoAttivita() {
        return tipoAttivita;
    }

    public void setTipoAttivita(String tipoAttivita) {
        this.tipoAttivita = tipoAttivita;
    }

}
