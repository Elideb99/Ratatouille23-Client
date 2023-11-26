package com.example.myact.model;


import java.io.Serializable;

public class Avvisi implements Serializable{


    private int idAvvisi;
    private String titoloAvvisi;
    private String descrizioneAvvisi;
    private String dataAvvisi;



    public int getIdAvvisi() {
        return idAvvisi;
    }

    public void setIdAvvisi(int idAvvisi) {
        this.idAvvisi = idAvvisi;
    }

    public String getTitoloAvvisi() {
        return titoloAvvisi;
    }

    public void setTitoloAvvisi(String titoloAvvisi) {
        this.titoloAvvisi = titoloAvvisi;
    }

    public String getDescrizioneAvvisi() {
        return descrizioneAvvisi;
    }

    public void setDescrizioneAvvisi(String descrizioneAvvisi) {
        this.descrizioneAvvisi = descrizioneAvvisi;
    }

    public String getDataAvvisi() {
        return dataAvvisi;
    }

    public void setDataAvvisi(String dataAvvisi) {
        this.dataAvvisi = dataAvvisi;
    }

    @Override
    public String toString() {
        return "Avvisi{" +
                "idAvvisi=" + idAvvisi +
                ", titoloAvvisi='" + titoloAvvisi + '\'' +
                ", descrizioneAvvisi='" + descrizioneAvvisi + '\'' +
                ", dataAvvisi='" + dataAvvisi + '\'' +
                '}';
    }

}
