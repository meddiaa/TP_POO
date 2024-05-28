package com.example.tp.Models;

import com.example.tp.ConnexionBdd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SerieQst {
    private int id;
    private String nom;
    private String capacite;

    public SerieQst(int id, String nom, String capacite) {
        this.id = id;
        this.nom = nom;
        this.capacite = capacite;
    }

    public SerieQst(String nom, String capacite) {
        this.nom = nom;
        this.capacite = capacite;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getCapacite() {
        return capacite;
    }

    public void ajouterSerieQst() throws SQLException {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "INSERT INTO serieQst (nom, capacite) VALUES (?, ?)";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, this.nom);
                preparedStatement.setString(2, this.capacite);
                preparedStatement.executeUpdate();

                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        this.id = generatedKeys.getInt(1);
                    }
                }
            } finally {
                connectDb.close();
            }
        }
    }

    public List<String> getQuestions() throws SQLException {
        List<String> questions = new ArrayList<>();
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "SELECT qst FROM qst WHERE serie_id = ?";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                preparedStatement.setInt(1, this.id);
                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    questions.add(rs.getString("qst"));
                }
            } finally {
                connectDb.close();
            }
        }
        return questions;
    }

    public void addQuestion(String question) throws SQLException {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "INSERT INTO qst (serie_id, qst) VALUES (?, ?)";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                preparedStatement.setInt(1, this.id);
                preparedStatement.setString(2, question);
                preparedStatement.executeUpdate();
            } finally {
                connectDb.close();
            }
        }
    }
}
