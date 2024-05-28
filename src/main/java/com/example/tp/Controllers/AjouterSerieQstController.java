package com.example.tp.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import com.example.tp.Models.SerieQst;
import java.sql.SQLException;

public class AjouterSerieQstController {
    @FXML
    TextField nomSerieQst;
    @FXML
    TextField CapaciteSerieQst;

    private TestsEtAnamneseController parentController;

    public void setParentController(TestsEtAnamneseController parentController) {
        this.parentController = parentController;
    }

    @FXML
    public void onAjouteSerieQst(ActionEvent event) {
        if (nomSerieQst.getText().isEmpty() || CapaciteSerieQst.getText().isEmpty()) {
            if (nomSerieQst.getText().isEmpty()) nomSerieQst.setStyle("-fx-border-color: red");
            if (CapaciteSerieQst.getText().isEmpty()) CapaciteSerieQst.setStyle("-fx-border-color: red");
        } else {
            try {
                SerieQst serieqst = new SerieQst(nomSerieQst.getText(), CapaciteSerieQst.getText());
                serieqst.ajouterSerieQst();
                nomSerieQst.setText("");
                CapaciteSerieQst.setText("");
                nomSerieQst.setStyle(null);
                CapaciteSerieQst.setStyle(null);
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
