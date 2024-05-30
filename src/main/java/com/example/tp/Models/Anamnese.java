package com.example.tp.Models;

import java.util.List;

public abstract class Anamnese
{
    protected int id;
    protected String nom;
    protected String type;
    protected List<String> questions;

    public Anamnese(int id, String nom, String type) {
        this.id = id;
        this.nom = nom;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    public abstract void ajouterQuestions();

    public List<String> getQuestions() {
        return questions;
    }
}
