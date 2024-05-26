package com.example.tp.Models;

import com.example.tp.ConnexionBdd;
import com.example.tp.HelloApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class Orthophoniste {
    private String nom;
    private String prenom;
    private String adresse;
    private String numeroDeTelephone;
    private String email;
    private String motDePasse;
    private String username;
    //---------------------------------- constructors ----------------------------------

    public Orthophoniste(String nom, String prenom, String adresse, String numeroDeTelephone, String email, String motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.numeroDeTelephone = numeroDeTelephone;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    public Orthophoniste(String username, String password) {
        this.username = username;
        this.motDePasse = password;
    }

    public Orthophoniste(String nom , String prenom , String email , String num){
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.numeroDeTelephone = num;

    }

    public Orthophoniste() {
    }


    //---------------------------------- methods ----------------------------------

    public boolean checkLogin(String username, String password) {
        boolean loginSuccessful = false;
        try {
            // établissement de la connexion avec la BDD TP_POO
            ConnexionBdd connexionBdd = new ConnexionBdd();
            Connection connectDb = connexionBdd.getConnection();

            if (connectDb != null) {
                String query = "SELECT * FROM users WHERE username = ?";
                PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                preparedStatement.setString(1, username);

                ResultSet resultSet = preparedStatement.executeQuery();

                while (resultSet.next()) {
                    String storedPassword = resultSet.getString("password"); // récupération du mot de passe de la BDD

                    if (password.equals(storedPassword)) { // garantir que les majuscule et les miniscules sont different
                        loginSuccessful = true;
                        HelloApplication.currentOrthophoniste = new Orthophoniste(username,password);
                        break;
                    }
                }

                resultSet.close();
                preparedStatement.close();
                connectDb.close();

            } else {
                System.err.println("Failed to connect to the database.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return loginSuccessful;
    }

    public ObservableList<Orthophoniste> getOrthophonistes() {
        // Connect to database
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        ObservableList<Orthophoniste> orthophonistes = FXCollections.observableArrayList();

        if (connectDb != null) {
            String query = "SELECT nom,prenom,email,numero_tel FROM users";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {
                    Orthophoniste orthophoniste = new Orthophoniste();
                    orthophoniste.setNom(resultSet.getString("nom"));
                    orthophoniste.setPrenom(resultSet.getString("prenom"));
                    orthophoniste.setEmail(resultSet.getString("email"));
                    orthophoniste.setNum(resultSet.getString("numero_tel"));
                    orthophonistes.add(orthophoniste);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                try {
                    connectDb.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        } else {
            System.err.println("Failed to connect to the database.");
        }

        return orthophonistes;
    }


    // ---------------------------------- getters and setters ----------------------------------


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

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getNumeroDeTelephone() {
        return numeroDeTelephone;
    }

    public void setNumeroDeTelephone(String numeroDeTelephone) {
        this.numeroDeTelephone = numeroDeTelephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setNum(String num){
        this.numeroDeTelephone = num;
    }

    public String getNum(){
        return this.numeroDeTelephone;
    }
}
