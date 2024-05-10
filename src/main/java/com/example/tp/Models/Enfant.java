package com.example.tp.Models;

public class Enfant extends Patient {
    private String classe;
    private String telPere;
    private String telMere;


    public Enfant(String nom, String prenom, String dateNaissance, String lieuNaissance, String adresse, int numDossier, int age , String classe, String telPere, String telMere) {
        super(nom, prenom, dateNaissance, lieuNaissance, adresse, numDossier, age);
        this.classe = classe;
        this.telPere = telPere;
        this.telMere = telMere;
    }
}
