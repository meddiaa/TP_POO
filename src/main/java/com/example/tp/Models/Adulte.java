package com.example.tp.Models;

public class Adulte extends Patient{
    private String diplome;
    private String profession;
    private String tel;

    public Adulte(String nom, String prenom, String dateNaissance, String lieuNaissance, String adresse, int numDossier, int age, String diplome, String profession, String tel) {
        super(nom, prenom, dateNaissance, lieuNaissance, adresse, numDossier, age);
        this.diplome = diplome;
        this.profession = profession;
        this.tel = tel;
    }
}
