package com.example.tp.Models;

import com.example.tp.ConnexionBdd;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Atelier extends Rdv{

    private LocalDate date;
    private String heure;
    private String duree;
    private String thematique;
    private String type;

    public Atelier(LocalDate date, String heure, String duree, String thematique) {
        this.date = date;
        this.heure = heure;
        this.duree = duree;
        this.thematique = thematique;
    }

    public Atelier(LocalDate date , String heure){
        this.date = date;
        this.heure = heure;
        this.type = "Atelier";
    }

    public Atelier(){}

    public void addAtelier(List<Integer> patientIds) {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        String queryAtelier = "INSERT INTO ateliers (date, heure, duree, thematique) VALUES (?, ?, ?, ?)";
        String queryAtelierPatient = "INSERT INTO ateliers_patients (id_atelier, id_patient) VALUES (?, ?)";

        try (PreparedStatement preparedStatementAtelier = connectDb.prepareStatement(queryAtelier, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatementAtelier.setDate(1, Date.valueOf(date));
            preparedStatementAtelier.setString(2, heure);
            preparedStatementAtelier.setString(3, duree);
            preparedStatementAtelier.setString(4, thematique);
            preparedStatementAtelier.executeUpdate();
            try (ResultSet generatedKeys = preparedStatementAtelier.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int atelierId = generatedKeys.getInt(1);

                    try (PreparedStatement preparedStatementAtelierPatient = connectDb.prepareStatement(queryAtelierPatient)) {
                        // Set the common value (atelierId) outside the loop
                        preparedStatementAtelierPatient.setInt(1, atelierId);

                        // Iterate over each patient ID and add it to the batch
                        for (int patientId : patientIds) {
                            preparedStatementAtelierPatient.setInt(2, patientId);
                            preparedStatementAtelierPatient.addBatch();  // Add the parameters to the batch
                        }

                        // Execute the batch update
                        preparedStatementAtelierPatient.executeBatch();
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Integer> getIdAteliers(int patientId) {
//        connect to the database
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        List<Integer> ateliers = new ArrayList<>();
        if (connectDb != null) {
            String query = "SELECT id_atelier FROM ateliers_patients WHERE id_patient = ?";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                preparedStatement.setInt(1, patientId);
                try (ResultSet rs = preparedStatement.executeQuery()) {
                    while (rs.next()) {
                        ateliers.add(rs.getInt("id_atelier"));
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
        return ateliers;
    }

    public List<Atelier> getPatientAteliers(List<Integer> atelierIds){
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        List<Atelier> ateliers = new ArrayList<>();
        if (connectDb != null) {
            String query = "SELECT date, heure FROM ateliers WHERE id_atelier = ?";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                for (int atelierId : atelierIds) {
                    preparedStatement.setInt(1, atelierId);
                    try (ResultSet rs = preparedStatement.executeQuery()) {
                        while (rs.next()) {
                            ateliers.add(new Atelier(
                                    rs.getDate("date").toLocalDate(),
                                    rs.getString("heure")
                            ));
                        }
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
        return ateliers;
    }

    public int getPatientId(String nom, String prenom) {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        int patientId = -1;
        if (connectDb != null) {
            String query = "SELECT id_patient FROM patients WHERE nom = ? AND prenom = ?";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                preparedStatement.setString(1, nom);
                preparedStatement.setString(2, prenom);
                try (ResultSet rs = preparedStatement.executeQuery()) {
                    if (rs.next()) {
                        patientId = rs.getInt("id_patient");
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
        return patientId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getHeure() {
        return heure;
    }

    public String getDuree() {
        return duree;
    }

    public String getThematique() {
        return thematique;
    }

    public String getType() {
        return type;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setHeure(String heure) {
        this.heure = heure;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }

    public void setThematique(String thematique) {
        this.thematique = thematique;
    }

    public void setType(String type) {
        this.type = type;
    }

}
