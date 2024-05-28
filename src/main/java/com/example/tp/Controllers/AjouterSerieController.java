package com.example.tp.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import com.example.tp.Models.SerieExercice;
import java.sql.SQLException;

public class AjouterSerieController {
    @FXML
    TextField nomSerie;
    @FXML
    TextField CapaciteSerie;

    private TestsEtAnamneseController parentController;

    public void setParentController(TestsEtAnamneseController parentController) {
        this.parentController = parentController;
    }

    @FXML
    public void onAjouteSerie(ActionEvent event) {
        if (nomSerie.getText().isEmpty() || CapaciteSerie.getText().isEmpty()) {
            if (nomSerie.getText().isEmpty()) nomSerie.setStyle("-fx-border-color: red");
            if (CapaciteSerie.getText().isEmpty()) CapaciteSerie.setStyle("-fx-border-color: red");
        } else {
            try {
                SerieExercice serieExercice = new SerieExercice(nomSerie.getText(), CapaciteSerie.getText());
                serieExercice.ajouterSerie();
                nomSerie.setText("");
                CapaciteSerie.setText("");
                nomSerie.setStyle(null);
                CapaciteSerie.setStyle(null);
                showSuccessAlert();
                parentController.refreshSeriesTable();
            } catch (SQLException e) {
                e.printStackTrace();
                showErrorAlert(e.getMessage());
            }
        }
    }

    private void showSuccessAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Inscription réussie");
        alert.setHeaderText(null);
        alert.setContentText("L'ajout de la série a été réalisé avec succès !");
        alert.showAndWait();
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur d'inscription");
        alert.setHeaderText(null);
        alert.setContentText("L'ajout de la série a échoué : " + message);
        alert.showAndWait();
    }
}
