package com.example.tp.Controllers;
import com.example.tp.ConnexionBdd;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import javafx.scene.Node;
import java.util.HashMap;
import java.util.Map;

public class StatsController {

    @FXML
    private PieChart pieChart;

    @FXML
    private LineChart<String, Number> lineChart;

    @FXML
    public void initialize() {
        loadPieChartData();
        loadLineChartData();
    }

    private void loadPieChartData() {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connection = connexionBdd.getConnection();
        if (connection != null) {
            try {
                // Requête pour exclure les valeurs NULL
                String query = "SELECT gender, COUNT(*) AS count FROM patients WHERE gender IS NOT NULL GROUP BY gender";
                PreparedStatement stmt = connection.prepareStatement(query);
                ResultSet rs = stmt.executeQuery();
                ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
                while (rs.next()) {
                    String gender = rs.getString("gender");
                    int count = rs.getInt("count");
                    pieChartData.add(new PieChart.Data(gender, count));
                }
                pieChart.setData(pieChartData);
                rs.close();
                stmt.close();
                connection.close();
            } catch (SQLException e) {
                System.err.println("Failed to load data from database: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.err.println("Database connection is null.");
        }
    }


    private void loadLineChartData() {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connection = connexionBdd.getConnection();
        if (connection != null) {
            try {
                LocalDate currentDate = LocalDate.now();
                LocalDate firstDayOfMonth = currentDate.withDayOfMonth(1);
                LocalDate lastDayOfMonth = currentDate.withDayOfMonth(currentDate.lengthOfMonth());
                String consultationQuery = "SELECT DATE_FORMAT(date, '%Y-%m-%d') AS formatted_date, COUNT(*) AS patient_count " +
                        "FROM consultation " +
                        "WHERE date BETWEEN ? AND ? " +
                        "GROUP BY formatted_date";
                String seanceSuiviQuery = "SELECT DATE_FORMAT(date, '%Y-%m-%d') AS formatted_date, COUNT(*) AS patient_count " +
                        "FROM seancesuivie " +
                        "WHERE date BETWEEN ? AND ? " +
                        "GROUP BY formatted_date";
                String atelierQuery = "SELECT DATE_FORMAT(date, '%Y-%m-%d') AS formatted_date, COUNT(*) AS patient_count " +
                        "FROM ateliers " +
                        "WHERE date BETWEEN ? AND ? " +
                        "GROUP BY formatted_date";
                PreparedStatement consultationStmt = connection.prepareStatement(consultationQuery);
                consultationStmt.setString(1, firstDayOfMonth.toString());
                consultationStmt.setString(2, lastDayOfMonth.toString());

                PreparedStatement seanceSuiviStmt = connection.prepareStatement(seanceSuiviQuery);
                seanceSuiviStmt.setString(1, firstDayOfMonth.toString());
                seanceSuiviStmt.setString(2, lastDayOfMonth.toString());

                PreparedStatement atelierStmt = connection.prepareStatement(atelierQuery);
                atelierStmt.setString(1, firstDayOfMonth.toString());
                atelierStmt.setString(2, lastDayOfMonth.toString());

                ResultSet consultationRs = consultationStmt.executeQuery();
                ResultSet seanceSuiviRs = seanceSuiviStmt.executeQuery();
                ResultSet atelierRs = atelierStmt.executeQuery();

                Map<String, Integer> patientCountMap = new HashMap<>();

                while (consultationRs.next())
                {
                    String formattedDate = consultationRs.getString("formatted_date");
                    int patientCount = consultationRs.getInt("patient_count");
                    patientCountMap.merge(formattedDate, patientCount, Integer::sum);
                }

                while (seanceSuiviRs.next()) {
                    String formattedDate = seanceSuiviRs.getString("formatted_date");
                    int patientCount = seanceSuiviRs.getInt("patient_count");
                    patientCountMap.merge(formattedDate, patientCount, Integer::sum);
                }

                while (atelierRs.next()) {
                    String formattedDate = atelierRs.getString("formatted_date");
                    int patientCount = atelierRs.getInt("patient_count");
                    patientCountMap.merge(formattedDate, patientCount, Integer::sum);
                }
                XYChart.Series<String, Number> series = new XYChart.Series<>();
                series.setName("Nombre total de patients");

                for (Map.Entry<String, Integer> entry : patientCountMap.entrySet()) {
                    series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
                }

                lineChart.getData().add(series);

                consultationRs.close();
                consultationStmt.close();
                seanceSuiviRs.close();
                seanceSuiviStmt.close();
                atelierRs.close();
                atelierStmt.close();
                connection.close();
            } catch (SQLException e) {
                System.err.println("Failed to load data from database: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.err.println("Database connection is null.");
        }
    }
}
