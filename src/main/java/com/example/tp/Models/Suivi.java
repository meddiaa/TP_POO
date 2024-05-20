package com.example.tp.Models;

import com.example.tp.ConnexionBdd;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

public class Suivi {
    private String nom;
    private String prenom;
    private LocalDate date;
    private String heure;
    private String type;
    private String duree;

    public Suivi(String nom, String prenom, LocalDate date, String heure, String type) {
        this.nom = nom;
        this.prenom = prenom;
        this.date = date;
        this.heure = heure;
        this.type = type;
    }

    public Suivi(LocalDate date , String heure , String duree){
        this.date = date;
        this.heure = heure;
        this.duree = duree;
    }

    //-----------------functions-----------------
    public void addSeanceSuivi(LocalDate date , String heure , String duree , int num , String type ) throws SQLException {
        // connexion a la base de donneé
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            // insertion des données dans la table users
            String query = "INSERT INTO seancesuivie (date ,heure, duree, num_dossier ,type) VALUES (?,?,?,?,?)";
            try {
                java.sql.PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                preparedStatement.setDate(1, java.sql.Date.valueOf(date));
                preparedStatement.setString(2, heure);
                preparedStatement.setString(3, duree);
                preparedStatement.setInt(4, num);
                preparedStatement.setString(5, type);
                preparedStatement.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
            connectDb.close();
        }
    }

    // Getters and Setters

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getHeure() {
        return heure;
    }

    public void setHeure(String heure) {
        this.heure = heure;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDuree() {
        return duree;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }
}
