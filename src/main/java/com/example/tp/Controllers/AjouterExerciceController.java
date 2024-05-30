package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import com.example.tp.Models.SerieQst;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AjouterExerciceController {
    private SerieQst serieqst;

    @FXML
    private TextField exerciceTextField;
    @FXML
    private ListView<String> exerciceListView;

    public void setSerieExercice(SerieQst serieqst) {
        this.serieqst = serieqst;
        loadExercices();
    }

    @FXML
    private void onAddExercice() {
        String question = exerciceTextField.getText();
        if (question.isEmpty()) {
            exerciceTextField.setStyle("-fx-border-color: red");
        } else {
            try {
                serieqst.addQuestion(question);
                loadExercices();
                exerciceTextField.setText("");
                exerciceTextField.setStyle(null);
                showSuccessAlert();
            } catch (SQLException e) {
                e.printStackTrace();
                showErrorAlert(e.getMessage());
            }
        }
    }

    private void loadExercices()
    {
        try {
            ObservableList<String> exercices = FXCollections.observableArrayList(serieqst.getQuestions());
            exerciceListView.setItems(exercices);
        } catch (SQLException e) {
            e.printStackTrace();
            showErrorAlert(e.getMessage());
        }
    }

   private void showSuccessAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Question ajoutée");
        alert.setHeaderText(null);
        alert.setContentText("La question a été ajoutée avec succès !");
        alert.showAndWait();
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText("L'ajout de la question a échoué : " + message);
        alert.showAndWait();
    }
}
