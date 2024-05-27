package com.example.tp.Models;

public class Objectif {
    private String nom;
    private TypesObjectifs type;
    private int note;

    public Objectif(String n, TypesObjectifs t)
    {
        nom = n;
        type = t;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public int getNote() {
        return note;
    }

    public void setNote(int note) {
        this.note = note;
    }

    public TypesObjectifs getType() {
        return type;
    }

    public void setType(TypesObjectifs type) {
        this.type = type;
    }

    public void evaluer(int n)
    {
        if(n<=5 && n>=1)
            note=n;
        else
            System.out.println("Note non valide");
    }
}
