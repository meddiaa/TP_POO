package com.example.tp.Models;

import com.example.tp.ConnexionBdd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Consultation extends Rdv{
        private String nom;
        private String prenom;
        private LocalDate date;
        private String heure;
        private String type;
        private int duree;

        public Consultation(String nom, String prenom, LocalDate date, String heure, String type) {
                this.nom = nom;
                this.prenom = prenom;
                this.date = date;
                this.heure = heure;
                this.type = type;
        }

        public Consultation() {
        }

        public Consultation(LocalDate date, String heure) {
                this.date = date;
                this.heure = heure;
                this.type = "Consultation";
        }


        // --------------------------- functions ---------------------------
        public void addConsultation(LocalDate date, String heure, String duree, String name, String prenom, int age) throws SQLException {
                // connexion a la base de donneé
                ConnexionBdd connexionBdd = new ConnexionBdd();
                Connection connectDb = connexionBdd.getConnection();
                if (connectDb != null) {
                        // insertion des données dans la table users
                        String query = "INSERT INTO consultation (date ,heure, duree, nom ,prenom, age) VALUES (?,?,?,?,?,?)";
                        try {
                                java.sql.PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                                preparedStatement.setDate(1, java.sql.Date.valueOf(date));
                                preparedStatement.setString(2, heure);
                                preparedStatement.setString(3, duree);
                                preparedStatement.setString(4, name);
                                preparedStatement.setString(5, prenom);
                                preparedStatement.setInt(6, age);
                                preparedStatement.executeUpdate();
                        } catch (Exception e) {
                                e.printStackTrace();
                        }
                        connectDb.close();
                }
        }


        public ArrayList<Consultation> getConsultationsOfPatient(String nom, String prenom) throws SQLException {
                ArrayList<Consultation> consultations = new ArrayList<>();
                ConnexionBdd connexionBdd = new ConnexionBdd();
                Connection connectDb = connexionBdd.getConnection();

                if (connectDb != null) {
                        String query = "SELECT  date, heure FROM consultation WHERE nom = ? AND prenom = ?";

                        try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                                preparedStatement.setString(1, nom);
                                preparedStatement.setString(2, prenom);
                                try (ResultSet rs = preparedStatement.executeQuery()) {
                                        while (rs.next()) {
                                                consultations.add(new Consultation(
                                                        rs.getDate("date").toLocalDate(),
                                                        rs.getString("heure")
                                                ));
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

                return consultations;
        }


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

}