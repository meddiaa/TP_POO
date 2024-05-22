package com.example.tp.Models;

import com.example.tp.ConnexionBdd;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Atelier{

    private LocalDate date;
    private String heure;
    private String duree;
    private String thematique;

    public Atelier(LocalDate date, String heure, String duree, String thematique) {
        this.date = date;
        this.heure = heure;
        this.duree = duree;
        this.thematique = thematique;
    }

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
}
