package com.example.tp.Models;

public abstract class Patient {
    private String nom;
    private String prenom;
    private String dateNaissance;
    private String lieuNaissance;
    private String adresse;
    private int numDossier;
    private int age;

    public Patient(String nom, String prenom, String dateNaissance, String lieuNaissance, String adresse, int numDossier, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.adresse = adresse;
        this.numDossier = numDossier;
        this.age = age;
    }

}
