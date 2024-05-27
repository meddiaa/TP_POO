package com.example.tp.Models;

public abstract class Test {
    private String nom;
    private String capacite;
    private String conclusion;


    public Test(String nom , String capacite){
        this.nom = nom;
        this.capacite = capacite;
    }



    public abstract float calculerScoreTotale();

    public String getCapacite() {
        return capacite;
    }

    public String getConclusion() {
        return conclusion;
    }

    public String getNom() {
        return nom;
    }

    public void setCapacite(String capacite) {
        this.capacite = capacite;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
