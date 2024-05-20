package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class SeanceDeSuiviController implements Initializable {
    @FXML
    DatePicker datepicker;
    @FXML
    TextField textHeure;
    @FXML
    TextField textNumDoss;
    @FXML
    TextField textDuree;
    @FXML
    Label Success;
    @FXML
    private ComboBox<String> myChoiceBox;
    private String[] types = {"Présentiel", "En ligne"};

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        myChoiceBox.getItems().addAll(types);
    }
    @FXML
    public void onInsere(ActionEvent event) throws SQLException {
        if (textNumDoss.getText().isEmpty() || textDuree.getText().isEmpty() || textHeure.getText().isEmpty() || datepicker.getValue() == null || myChoiceBox.getValue() == null ) {
            textNumDoss.setStyle("-fx-border-color: red");
            textDuree.setStyle("-fx-border-color: red");
            textHeure.setStyle("-fx-border-color: red");
            datepicker.setStyle("-fx-border-color: red");
            myChoiceBox.setStyle("-fx-border-color: red");
        } else {
            addSeanceSuivi(datepicker.getValue(), textHeure.getText(), textDuree.getText(), Integer.parseInt(textNumDoss.getText()), myChoiceBox.getValue());
            Success.setText("Ajout avec success");
            textNumDoss.setText("");
            textDuree.setText("");
            textHeure.setText("");
            myChoiceBox.setValue(null);
            datepicker.setValue(null);
        }
    }
    @FXML
    public void addSeanceSuivi(LocalDate date , String heure , String duree , int num , String type ) throws SQLException {
        // connexion a la base de donneé
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            // insertion des données dans la table users
            String query = "INSERT INTO seancesuivie (date ,heure, duree, num_dossier ,type) VALUES (?,?,?,?,?)";
            try {
                java.sql.PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                preparedStatement.setDate(1, java.sql.Date.valueOf(date));
                preparedStatement.setString(2, heure);
                preparedStatement.setString(3, duree);
                preparedStatement.setInt(4, num);
                preparedStatement.setString(5, type);
                preparedStatement.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
            connectDb.close();
        }
    }
}