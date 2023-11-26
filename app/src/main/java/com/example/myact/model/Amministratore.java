package com.example.myact.model;


public class Amministratore {

    private int idAdmin;
    private String nomeAdmin;
    private String cognomeAdmin;
    private String emailAdmin;
    private String telefonoAdmin;
    private String usernameAdmin;
    private String passwordAdmin;
    private String confermapasswordAdmin;


    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public String getNomeAdmin() {
        return nomeAdmin;
    }

    public void setNomeAdmin(String nomeAdmin) {
        this.nomeAdmin = nomeAdmin;
    }

    public String getCognomeAdmin() {
        return cognomeAdmin;
    }

    public void setCognomeAdmin(String cognomeAdmin) {
        this.cognomeAdmin = cognomeAdmin;
    }

    public String getEmailAdmin() {
        return emailAdmin;
    }

    public void setEmailAdmin(String emailAdmin) {
        this.emailAdmin = emailAdmin;
    }

    public String getTelefonoAdmin() {
        return telefonoAdmin;
    }

    public void setTelefonoAdmin(String telefonoAdmin) {
        this.telefonoAdmin = telefonoAdmin;
    }

    public String getUsernameAdmin() {
        return usernameAdmin;
    }

    public void setUsernameAdmin(String usernameAdmin) {
        this.usernameAdmin = usernameAdmin;
    }

    public String getPasswordAdmin() {
        return passwordAdmin;
    }

    public void setPasswordAdmin(String passwordAdmin) {
        this.passwordAdmin = passwordAdmin;
    }

    public String getConfermapasswordAdmin() {
        return confermapasswordAdmin;
    }

    public void setConfermapasswordAdmin(String confermapasswordAdmin) {
        this.confermapasswordAdmin = confermapasswordAdmin;
    }

    @Override
    public String toString() {
        return "Amministratore{" +
                "idAdmin=" + idAdmin +
                ", nomeAdmin='" + nomeAdmin + '\'' +
                ", cognomeAdmin='" + cognomeAdmin + '\'' +
                ", emailAdmin='" + emailAdmin + '\'' +
                ", telefonoAdmin='" + telefonoAdmin + '\'' +
                ", usernameAdmin='" + usernameAdmin + '\'' +
                ", passwordAdmin='" + passwordAdmin + '\'' +
                ", confermapasswordAdmin='" + confermapasswordAdmin + '\'' +
                '}';
    }
}
