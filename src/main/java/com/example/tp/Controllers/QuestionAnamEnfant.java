package com.example.tp.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import com.example.tp.ConnexionBdd;
import java.sql.ResultSet;
import com.example.tp.Models.Anamnese;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class QuestionAnamEnfant implements Initializable {

    @FXML
    private ComboBox<String> CatégoriesCombo;
    @FXML
    private TextField questionTextField;
    @FXML
    private ListView<String> questionListView;

    private final String[] catégories = {"Structure Familiale", " Dynamique Familiale","Antécédants Familiaux","Conditions natales","Développement psychomoteur","Développement langagier","caractère et comportement"};
    private Anamnese selectedAnamnese;
    private ObservableList<String> questionsList;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        CatégoriesCombo.getItems().addAll(catégories);
        questionsList = FXCollections.observableArrayList();
        questionListView.setItems(questionsList);
    }

    public void setAnamnese(Anamnese anamnese) {
        this.selectedAnamnese = anamnese;
        loadQuestionsFromDatabase();
    }

    private void loadQuestionsFromDatabase() {
        questionsList.clear(); // Efface la liste actuelle des questions
        if (selectedAnamnese != null) {
            ConnexionBdd connexionBdd = new ConnexionBdd();
            Connection connectDb = connexionBdd.getConnection();
            if (connectDb != null) {
                String query = "SELECT category, question FROM QuestionsAnam WHERE anamnese_id = ?";
                try (PreparedStatement ps = connectDb.prepareStatement(query)) {
                    ps.setInt(1, selectedAnamnese.getId());
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        String categorie = rs.getString("category");
                        String question = rs.getString("question");
                        questionsList.add(categorie + ": " + question);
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
    }

    @FXML
    private void onAddQuestion(ActionEvent event) {
        String categorie = CatégoriesCombo.getValue();
        String enonce = questionTextField.getText();
        if (categorie != null && !enonce.isEmpty() && selectedAnamnese != null) {
            saveQuestionToDatabase(categorie, enonce, selectedAnamnese.getId());
            questionsList.add(categorie + ": " + enonce);
            questionTextField.clear();
            CatégoriesCombo.getSelectionModel().clearSelection();
        }
    }

    private void saveQuestionToDatabase(String categorie, String enonce, int anamneseId) {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "INSERT INTO QuestionsAnam (anamnese_id, category, question) VALUES (?, ?, ?)";
            try (PreparedStatement ps = connectDb.prepareStatement(query)) {
                ps.setInt(1, anamneseId);
                ps.setString(2, categorie);
                ps.setString(3, enonce);
                ps.executeUpdate();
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
    public void setSelectedAnamnese(Anamnese anamnese) {
        this.selectedAnamnese = anamnese;
    }
}
