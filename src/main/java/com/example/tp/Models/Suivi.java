package com.example.tp.Models;

import com.example.tp.ConnexionBdd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Suivi extends Rdv{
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

    public Suivi(LocalDate date , String heure){
        this.date = date;
        this.heure = heure;
        this.type = "Séance de suivi";
    }

    public Suivi(){
        this.type = "Séance de suivi";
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



    public List<Suivi> getSuiviOfPatient(int idPatient) throws SQLException {
        ArrayList<Suivi> suivis = new ArrayList<>();
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();

        if (connectDb != null) {
            // Query to get the date and time from seancesuivi table
            String query = "SELECT date, heure FROM seancesuivie WHERE id_seancesuivi = ?";

            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                preparedStatement.setInt(1, idPatient);
                try (ResultSet rs = preparedStatement.executeQuery()) {
                    while (rs.next()) {
                        suivis.add(new Suivi(
                                rs.getDate("date").toLocalDate(),
                                rs.getString("heure")
                        ));
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                try {
                    if (!connectDb.isClosed()) {
                        connectDb.close();
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return suivis;
    }



    public int getPatientId(String nom , String prenom) throws SQLException {
        int id = 0;
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "SELECT id_patient FROM patients WHERE nom = ? AND prenom = ?";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                preparedStatement.setString(1, nom);
                preparedStatement.setString(2, prenom);
                try (ResultSet rs = preparedStatement.executeQuery()) {
                    while (rs.next()) {
                        id = rs.getInt("id_patient");
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                if (!connectDb.isClosed()) {
                    connectDb.close();
                }
            }
        }
        return id;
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
