package com.example.tp.Models;

public class Trouble {
    private String nom ;

    private TypeTroubles type;

    public Trouble()
    {
    }

    public Trouble(String nom, TypeTroubles type)
    {
        this.nom = nom;
        this.type = type;
    }




    public String getNom(){return nom;}

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setType(TypeTroubles type) {
        this.type = type;
    }

    public TypeTroubles getType() {
        return type;
    }
}
