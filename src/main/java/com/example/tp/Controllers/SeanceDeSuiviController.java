package com.example.tp.Controllers;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import com.example.tp.Models.Suivi;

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
    private static String[] types = {"Présentiel", "En ligne"};

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        myChoiceBox.getItems().addAll(types);
    }
    @FXML
    public void onAjouteSuivi(ActionEvent event) throws SQLException {
        if (textNumDoss.getText().isEmpty() || textDuree.getText().isEmpty() || textHeure.getText().isEmpty() || datepicker.getValue() == null || myChoiceBox.getValue() == null ) {
            textNumDoss.setStyle("-fx-border-color: red");
            textDuree.setStyle("-fx-border-color: red");
            textHeure.setStyle("-fx-border-color: red");
            datepicker.setStyle("-fx-border-color: red");
            myChoiceBox.setStyle("-fx-border-color: red");
        } else {
            Suivi suivi = new Suivi( datepicker.getValue(), textHeure.getText(), myChoiceBox.getValue());
            suivi.addSeanceSuivi(datepicker.getValue(), textHeure.getText(), textDuree.getText(), Integer.parseInt(textNumDoss.getText()), myChoiceBox.getValue());
            Success.setText("Ajout avec success");
            textNumDoss.setText("");
            textDuree.setText("");
            textHeure.setText("");
            myChoiceBox.setValue(null);
            datepicker.setValue(null);
        }
    }

}