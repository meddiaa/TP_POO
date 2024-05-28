package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import com.example.tp.Models.Atelier;
import com.example.tp.Models.Consultation;
import com.example.tp.Models.Suivi;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.tp.Models.Rdv;
import javafx.stage.Stage;

public class DossiersController {
    @FXML
    private TextField nom;

    @FXML
    private TextField prenom;

    @FXML
    private TableView<Rdv> table;

    @FXML
    private TableColumn<Rdv, String> TableDate;

    @FXML
    private TableColumn<Rdv, String> TableHeure;

    @FXML
    private TableColumn<Rdv, String> TableRdv;

    @FXML
    public void initialize() {
        // Initialize the table columns with the Rdv properties
        TableDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        TableHeure.setCellValueFactory(new PropertyValueFactory<>("heure"));
        TableRdv.setCellValueFactory(new PropertyValueFactory<>("type"));
    }

    @FXML
    public void onAfficherListeRdvClick(ActionEvent event) throws SQLException {
        if(nom.getText().isEmpty() || prenom.getText().isEmpty()){
            nom.setStyle("-fx-border-color: red");
            prenom.setStyle("-fx-border-color: red");
        }else {
            nom.setStyle("-fx-border-color: none");
            prenom.setStyle("-fx-border-color: none");
            Consultation consultationService = new Consultation();
            Suivi suiviservice = new Suivi();
            Atelier atelier = new Atelier();
            List<Consultation> consultations = consultationService.getConsultationsOfPatient(nom.getText(), prenom.getText());
            List<Suivi> suivis = suiviservice.getSuiviOfPatient(suiviservice.getPatientId(nom.getText(), prenom.getText()));
            List<Atelier> ateliers = atelier.getPatientAteliers(atelier.getIdAteliers(atelier.getPatientId(nom.getText(), prenom.getText())));
            List<Rdv> rdvList = new ArrayList<>();
            rdvList.addAll(consultations);
            rdvList.addAll(suivis);
            rdvList.addAll(ateliers);
            table.getItems().clear();
            table.setItems(FXCollections.observableArrayList(rdvList));
        }
    }

    @FXML
    private void onAjouterPatient(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/AjouterPatient.fxml"));
            Parent root = loader.load();
            Scene newScene = new Scene(root);
            Stage newStage = new Stage();
            newStage.setScene(newScene);
            newStage.setTitle("Ajouter Patient");
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}



