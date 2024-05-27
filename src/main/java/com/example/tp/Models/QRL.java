package com.example.tp.Models;

public class QRL extends Question{
    private String reponse;

    public QRL(String enonce) {
        super(enonce);
    }

    public String getReponse() {
        return reponse;
    }

    public void setReponse(String reponse) {
        this.reponse = reponse;
    }
}
