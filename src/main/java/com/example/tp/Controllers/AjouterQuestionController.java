package com.example.tp.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import com.example.tp.Models.SerieExercice;

import java.sql.SQLException;

public class AjouterQuestionController {
    private SerieExercice serieExercice;

    @FXML
    private TextField questionTextField;
    @FXML
    private ListView<String> questionsListView;

    public void setSerieExercice(SerieExercice serieExercice) {
        this.serieExercice = serieExercice;
        loadQuestions();
    }

    @FXML
    private void onAddQuestion() {
        String question = questionTextField.getText();
        if (question.isEmpty()) {
            questionTextField.setStyle("-fx-border-color: red");
        } else {
            try {
                serieExercice.addQuestion(question);
                loadQuestions();
                questionTextField.setText("");
                questionTextField.setStyle(null);
                showSuccessAlert();
            } catch (SQLException e) {
                e.printStackTrace();
                showErrorAlert(e.getMessage());
            }
        }
    }

    private void loadQuestions()
    {
        try {
            ObservableList<String> questions = FXCollections.observableArrayList(serieExercice.getQuestions());
            questionsListView.setItems(questions);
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
