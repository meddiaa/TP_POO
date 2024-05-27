package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import com.example.tp.Models.Suivi;
import com.example.tp.Models.Atelier;
import com.example.tp.Models.Consultation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class RendezVousController implements Initializable {
    @FXML
    private ListView<String> listView;
    private ObservableList<String> patientsList = FXCollections.observableArrayList();

    @FXML
    private DatePicker datePickerConsultation;
    @FXML
    private TextField HeureConsultation;
    @FXML
    private TextField NomConsultation;
    @FXML
    private TextField PrenomConsultation;
    @FXML
    private TextField Age;
    @FXML
    private Label MessageLabel;
    @FXML
    private ComboBox<String> Durée;

    @FXML
    private DatePicker datePickerSuivi;
    @FXML
    private TextField HeureSuivi;
    @FXML
    private TextField NumDossier;
    @FXML
    private TextField Duree;
    @FXML
    private Label LabelSuivi;
    @FXML
    private ComboBox<String> type;

    @FXML
    private DatePicker datePickerAtelier;
    @FXML
    private TextField HeureAtelier;
    @FXML
    private TextField DuréeAtelier;
    @FXML
    private TextArea Thématique;
    @FXML
    private Label LabelAtelier;
    @FXML
    private ListView<String> listViewSelectedPatients;
    private ObservableList<String> selectedPatientsList = FXCollections.observableArrayList();

    private static final String[] types = {"Présentiel", "En ligne"};
    private static final String[] typess = {"1h:30 (adulte)", "2h:30 (enfant)"};

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation des ComboBox
        Durée.getItems().addAll(typess);
        type.getItems().addAll(types);
        listView.setItems(patientsList);
        listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        listViewSelectedPatients.setItems(selectedPatientsList);
        // Charger les patients dans la ListView
        loadPatientsData();
    }

    public void onAjoutConsultation(ActionEvent event) throws SQLException {
        // Expressions régulières pour valider les entrées
        String namePattern = "^[a-zA-Z ]+$"; // Nom et prénom peuvent contenir des lettres et des espaces
        String agePattern = "^(0?[0-9]?[0-9]|100)$"; // Âge doit être un nombre entre 0 et 100
        String timePattern = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$"; // Heure doit être au format HH:MM

        // Récupérer les valeurs des champs
        String nom = NomConsultation.getText();
        String prenom = PrenomConsultation.getText();
        String age = Age.getText();
        String heure = HeureConsultation.getText();
        LocalDate date = datePickerConsultation.getValue();
        String duree = Durée.getValue(); // Durée est une ComboBox<String>

        // Variables pour vérifier si tous les champs sont valides
        boolean isNomValid = nom.matches(namePattern);
        boolean isPrenomValid = prenom.matches(namePattern);
        boolean isAgeValid = age.matches(agePattern);
        boolean isHeureValid = heure.matches(timePattern);
        boolean isDateValid = date != null;
        boolean isDureeValid = duree != null;

        // Vérifier si tous les champs sont valides
        if (!isNomValid || !isPrenomValid || !isAgeValid || !isHeureValid || !isDateValid || !isDureeValid) {
            if (!isNomValid) {
                NomConsultation.setStyle("-fx-border-color: red");
            } else {
                NomConsultation.setStyle(null); // Réinitialiser le style si valide
            }

            if (!isPrenomValid) {
                PrenomConsultation.setStyle("-fx-border-color: red");
            } else {
                PrenomConsultation.setStyle(null); // Réinitialiser le style si valide
            }

            if (!isAgeValid) {
                Age.setStyle("-fx-border-color: red");
            } else {
                Age.setStyle(null); // Réinitialiser le style si valide
            }

            if (!isHeureValid) {
                HeureConsultation.setStyle("-fx-border-color: red");
            } else {
                HeureConsultation.setStyle(null); // Réinitialiser le style si valide
            }

            if (!isDateValid) {
                datePickerConsultation.setStyle("-fx-border-color: red");
            } else {
                datePickerConsultation.setStyle(null); // Réinitialiser le style si valide
            }

            if (!isDureeValid) {
                Durée.setStyle("-fx-border-color: red");
            } else {
                Durée.setStyle(null); // Réinitialiser le style si valide
            }

            // Afficher une alerte à l'utilisateur
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur de validation");
            alert.setHeaderText("Certains champs sont invalides");
            alert.setContentText("Veuillez corriger les champs en rouge.");
            alert.showAndWait();
        } else {
            // Tous les champs sont valides, procéder à l'ajout de la consultation
            Consultation consultation = new Consultation(nom, prenom, date, heure, duree); // Conversion de duree en int
            consultation.addConsultation(date, heure, duree, nom, prenom, Integer.parseInt(age));
            MessageLabel.setText("Ajout avec succès");

            // Réinitialiser les champs après ajout
            NomConsultation.setText("");
            PrenomConsultation.setText("");
            Age.setText("");
            HeureConsultation.setText("");
            Durée.setValue(null);
            datePickerConsultation.setValue(null);

            // Réinitialiser le style des champs
            NomConsultation.setStyle(null);
            PrenomConsultation.setStyle(null);
            Age.setStyle(null);
            HeureConsultation.setStyle(null);
            datePickerConsultation.setStyle(null);
            Durée.setStyle(null);
        }
    }



    public boolean patientExists(int numDossier) {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        String query = "SELECT COUNT(*) FROM patients WHERE id_patient = ?";
        try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
            preparedStatement.setInt(1, numDossier);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @FXML
    public void onAjouteSuivi(ActionEvent event) throws SQLException {
        if (NumDossier.getText().isEmpty() || Duree.getText().isEmpty() || HeureSuivi.getText().isEmpty() || datePickerSuivi.getValue() == null || type.getValue() == null) {
            NumDossier.setStyle("-fx-border-color: red");
            Duree.setStyle("-fx-border-color: red");
            HeureSuivi.setStyle("-fx-border-color: red");
            datePickerSuivi.setStyle("-fx-border-color: red");
            type.setStyle("-fx-border-color: red");
        } else {
            int numDossier = Integer.parseInt(NumDossier.getText());
            if (patientExists(numDossier)) {
                Suivi suivi = new Suivi(datePickerSuivi.getValue(), HeureSuivi.getText(), type.getValue());
                suivi.addSeanceSuivi(datePickerSuivi.getValue(), HeureSuivi.getText(), Duree.getText(), numDossier, type.getValue());
                LabelSuivi.setText("Ajout avec succès");
                String query = "insert into patient_dossier values (?,?)";
                ConnexionBdd connexionBdd = new ConnexionBdd();
                Connection connectDb = connexionBdd.getConnection();
                try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                    preparedStatement.setInt(1, numDossier);
                    preparedStatement.setInt(2, numDossier);
                    preparedStatement.executeUpdate();
                }
                NumDossier.setText("");
                Duree.setText("");
                HeureSuivi.setText("");
                type.setValue(null);
                datePickerSuivi.setValue(null);
            } else {
                LabelSuivi.setText("Le patient n'existe pas");
            }
        }
    }

    private void loadPatientsData() {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        String query = "SELECT id_patient, nom, prenom FROM patients";
        try (PreparedStatement preparedStatement = connectDb.prepareStatement(query);
             ResultSet rs = preparedStatement.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_patient");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String patientInfo = id + ": " + nom + " " + prenom;
                patientsList.add(patientInfo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        listView.setItems(patientsList);
    }

    @FXML
    private void onAjouteAtelier(ActionEvent event) {
        LocalDate date = datePickerAtelier.getValue();
        String heure = HeureAtelier.getText();
        String duree = DuréeAtelier.getText();
        String thematique = Thématique.getText();

        if (listViewSelectedPatients.getItems().isEmpty() || date == null || heure == "" || duree == "" || thematique == "") {
            datePickerAtelier.setStyle("-fx-border-color: red");
            DuréeAtelier.setStyle("-fx-border-color: red");
            HeureAtelier.setStyle("-fx-border-color: red");
            Thématique.setStyle("-fx-border-color: red");
            LabelAtelier.setText("Veuillez sélectionner au moins un patient.");
        } else {
            List<String> selectedPatients = listViewSelectedPatients.getItems();
            List<Integer> patientIds = new ArrayList<>();

            for (String patient : selectedPatients)
            {
                int id = Integer.parseInt(patient.split(":")[0]);
                patientIds.add(id);
            }

            Atelier atelier = new Atelier(date, heure, duree, thematique);
            atelier.addAtelier(patientIds);

            // Afficher un message de succès ou effectuer d'autres actions nécessaires
            LabelAtelier.setText("Atelier créé avec succès !");

            // Clear fields after successful addition
            datePickerAtelier.setValue(null);
            HeureAtelier.setText("");
            DuréeAtelier.setText("");
            Thématique.setText("");
            listView.getSelectionModel().clearSelection();
        }
    }

    @FXML
    private void onAjouterPatientToAtelier(ActionEvent event) {
        List<String> selectedPatients = listView.getSelectionModel().getSelectedItems();
        selectedPatientsList.addAll(selectedPatients);
        listViewSelectedPatients.setItems(selectedPatientsList);
    }
    @FXML
    private void onRemoveButtonClicked(ActionEvent event)
    {
        String selectedItem = listViewSelectedPatients.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            listViewSelectedPatients.getItems().remove(selectedItem);
        }
    }
}
