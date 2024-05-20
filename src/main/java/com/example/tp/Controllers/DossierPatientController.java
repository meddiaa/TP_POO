package com.example.tp.Controllers;

import com.example.tp.Models.Consultation;
import com.example.tp.Models.Suivi;
import com.example.tp.ConnexionBdd;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class DossierPatientController implements Initializable {

    @FXML
    private TableView<Object> tableView; // Utilisation de Object pour inclure Consultation et Suivi
    @FXML
    private TableColumn<Object, String> colNom;
    @FXML
    private TableColumn<Object, String> colPrenom;
    @FXML
    private TableColumn<Object, LocalDate> colDate;
    @FXML
    private TableColumn<Object, String> colHeure;
    @FXML
    private TableColumn<Object, String> colType;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Initialisation des colonnes
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colHeure.setCellValueFactory(new PropertyValueFactory<>("heure"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));

        // Charger les données de la base de données
        loadDataFromDatabase();
        loadSeanceSuiviFromDatabase();
    }

    private void loadDataFromDatabase() {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();

        if (connectDb != null) {
            String query = "SELECT nom, prenom, date, heure, 'Consultation' as type FROM consultation";
            try (Statement statement = connectDb.createStatement(); ResultSet resultSet = statement.executeQuery(query)) {
                while (resultSet.next()) {
                    String nom = resultSet.getString("nom");
                    String prenom = resultSet.getString("prenom");
                    LocalDate date = resultSet.getDate("date").toLocalDate();
                    String heure = resultSet.getString("heure");
                    String type = resultSet.getString("type");

                    Consultation consultation = new Consultation(nom, prenom, date, heure, type);
                    tableView.getItems().add(consultation);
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
        }
    }

    private void loadSeanceSuiviFromDatabase() {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();

        if (connectDb != null) {
            String query = "SELECT s.date, s.heure, 'Séance de suivi' as type, p.nom, p.prenom " +
                    "FROM seancesuivie s " +
                    "JOIN patients p ON s.num_dossier = p.id_patient";
            try (Statement statement = connectDb.createStatement(); ResultSet resultSet = statement.executeQuery(query)) {
                while (resultSet.next()) {
                    LocalDate date = resultSet.getDate("date").toLocalDate();
                    String heure = resultSet.getString("heure");
                    String type = resultSet.getString("type");
                    String nom = resultSet.getString("nom");
                    String prenom = resultSet.getString("prenom");
                    Suivi suivi = new Suivi(nom, prenom, date, heure, type);
                    tableView.getItems().add(suivi);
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
        }
    }

    public void onAfficheRendezVous(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/Menu.fxml"));
            Parent root = loader.load();
            Scene newScene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(newScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }

    public void onAfficheAnam(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/Anamnese.fxml"));
            Parent root = loader.load();
            Scene newScene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(newScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }
}
