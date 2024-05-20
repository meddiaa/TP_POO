package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class ConsultationController implements Initializable {
    @FXML
    DatePicker datepicker;
    @FXML
    TextField textHeure;
    @FXML
    TextField textnom;
    @FXML
    TextField textPrenom;
    @FXML
    TextField textAge;
    @FXML
    Label Success;
    @FXML
    private ComboBox<String> myChoiceBox;
    private String[] types = {"1h:30 (adulte)", "2h:30 (enfant)"};

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        myChoiceBox.getItems().addAll(types);
    }

    @FXML
    public void onInsere(ActionEvent event) throws SQLException {
        if (textnom.getText().isEmpty() || textPrenom.getText().isEmpty() || textAge.getText().isEmpty() || textHeure.getText().isEmpty() || datepicker.getValue() == null || myChoiceBox.getValue() == null ) {
            textnom.setStyle("-fx-border-color: red");
            textPrenom.setStyle("-fx-border-color: red");
            textAge.setStyle("-fx-border-color: red");
            textHeure.setStyle("-fx-border-color: red");
            datepicker.setStyle("-fx-border-color: red");
            myChoiceBox.setStyle("-fx-border-color: red");
        } else {
            addConsultation(datepicker.getValue(), textHeure.getText(), myChoiceBox.getValue(), textnom.getText(), textPrenom.getText(), Integer.parseInt(textAge.getText()));
            Success.setText("Ajout avec success");
            textnom.setText("");
            textPrenom.setText("");
            textAge.setText("");
            textHeure.setText("");
            myChoiceBox.setValue(null);
            datepicker.setValue(null);
        }
    }
    @FXML
    public void addConsultation(LocalDate date , String heure , String duree , String name , String prenom , int age ) throws SQLException {
        // connexion a la base de donneé
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            // insertion des données dans la table users
            String query = "INSERT INTO consultation (date ,heure, duree, nom ,prenom, age) VALUES (?,?,?,?,?,?)";
            try {
                java.sql.PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                preparedStatement.setDate(1, java.sql.Date.valueOf(date));
                preparedStatement.setString(2, heure);
                preparedStatement.setString(3, duree);
                preparedStatement.setString(4, name);
                preparedStatement.setString(5, prenom);
                preparedStatement.setInt(6, age);
                preparedStatement.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
            connectDb.close();
        }
    }
}