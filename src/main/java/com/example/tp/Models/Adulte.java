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

    public String getDiplome() {
        return diplome;
    }

    public void setDiplome(String diplome) {
        this.diplome = diplome;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }


}
