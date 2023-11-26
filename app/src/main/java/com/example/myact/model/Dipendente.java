package com.example.myact.model;


import java.io.Serializable;

public class Dipendente implements Serializable {

    private int idDipendente;
    private String nomeDipendente;
    private String cognomeDipendente;
    private String incaricoDipendente;
    private String attivitàDipendente;
    private String passwordDipendente;
    private String tipoDipendente;
    private String emailDipendente;
    private String telefonoDipendente;






    public int getIdDipendente() {
        return idDipendente;
    }

    public void setIdDipendente(int idDipendente) {
        this.idDipendente = idDipendente;
    }

    public String getNomeDipendente() {
        return nomeDipendente;
    }

    public void setNomeDipendente(String nomeDipendente) {
        this.nomeDipendente = nomeDipendente;
    }

    public String getCognomeDipendente() {
        return cognomeDipendente;
    }

    public void setCognomeDipendente(String cognomeDipendente) {
        this.cognomeDipendente = cognomeDipendente;
    }

    public String getPasswordDipendente() {
        return passwordDipendente;
    }

    public void setPasswordDipendente(String passwordDipendente) {
        this.passwordDipendente = passwordDipendente;
    }

    public String getTipoDipendente() {
        return tipoDipendente;
    }

    public void setTipoDipendente(String tipoDipendente) {
        this.tipoDipendente = tipoDipendente;
    }

    public String getEmailDipendente() {
        return emailDipendente;
    }

    public void setEmailDipendente(String emailDipendente) {
        this.emailDipendente = emailDipendente;
    }

    public String getTelefonoDipendente() {
        return telefonoDipendente;
    }

    public void setTelefonoDipendente(String telefonoDipendente) {
        this.telefonoDipendente = telefonoDipendente;
    }
    public String getAttivitàDipendente() {
        return attivitàDipendente;
    }

    public void setAttivitàDipendente(String attivitàDipendente) {
        this.attivitàDipendente = attivitàDipendente;
    }


    public String getIncaricoDipendente() {
        return incaricoDipendente;
    }

    public void setIncaricoDipendente(String incaricoDipendente) {
        this.incaricoDipendente = incaricoDipendente;
    }

    @Override
    public String toString() {
        return "Dipendente{" +
                "idDipendente=" + idDipendente +
                ", nomeDipendente='" + nomeDipendente + '\'' +
                ", cognomeDipendente='" + cognomeDipendente + '\'' +
                ", incaricoDipendente='" + incaricoDipendente + '\'' +
                ", attivitàDipendente='" + attivitàDipendente + '\'' +
                ", passwordDipendente='" + passwordDipendente + '\'' +
                ", tipoDipendente='" + tipoDipendente + '\'' +
                ", emailDipendente='" + emailDipendente + '\'' +
                ", telefonoDipendente='" + telefonoDipendente + '\'' +
                '}';

    }


}
