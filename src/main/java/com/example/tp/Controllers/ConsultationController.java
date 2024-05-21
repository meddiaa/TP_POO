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
import com.example.tp.Models.Consultation;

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
    private final String[] types = {"1h:30 (adulte)", "2h:30 (enfant)"};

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
            Consultation consultation = new Consultation( textnom.getText(), textPrenom.getText(), datepicker.getValue(), textHeure.getText(), myChoiceBox.getValue());
            consultation.addConsultation(datepicker.getValue(), textHeure.getText(), myChoiceBox.getValue(), textnom.getText(), textPrenom.getText(), Integer.parseInt(textAge.getText()));
            Success.setText("Ajout avec success");
            textnom.setText("");
            textPrenom.setText("");
            textAge.setText("");
            textHeure.setText("");
            myChoiceBox.setValue(null);
            datepicker.setValue(null);
        }
    }
}