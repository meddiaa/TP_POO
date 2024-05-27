package com.example.tp.Models;

public class Exercice {
    private String consigne;
    private String materiel;
    private  int Score;

    public  Exercice(String consigne, String materiel){
        this.consigne=consigne;
        this.materiel=materiel;
        this.Score=0;
    }

    public int getScore() {
        return Score;
    }

    public String getConsigne() {
        return consigne;
    }

    public String getMateriel() {
        return materiel;
    }

    public void setScore(int score) {
        if (score >=1 && score <=10)
            Score = score;
        else
            System.out.println("score non valide");
    }

    public void setConsigne(String consigne) {
        this.consigne = consigne;
    }

    public void setMateriel(String materiel) {
        this.materiel = materiel;
    }
}
