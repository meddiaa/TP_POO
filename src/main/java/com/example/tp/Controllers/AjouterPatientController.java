package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class AjouterPatientController {

    @FXML
    private TextField NomAdulte;
    @FXML
    private TextField Num;
    @FXML
    private TextField PrenomAdulte;
    @FXML
    private TextField LieuAdulte;
    @FXML
    private TextField AdresseAdulte;
    @FXML
    private TextField Diplome;
    @FXML
    private TextField Proffesion;
    @FXML
    private DatePicker DatePickerAdulte;
    @FXML
    private TextField NomEnfant;
    @FXML
    private TextField NumPere;
    @FXML
    private TextField PrenomEnfant;
    @FXML
    private TextField LieuEnfant;
    @FXML
    private TextField AdresseEnfant;
    @FXML
    private TextField NiveauEtude;
    @FXML
    private DatePicker DatePickerEnfant;

    @FXML
    public void buttonSaveAdulte(ActionEvent event) throws SQLException {
        // Validation des champs
        if (NomAdulte.getText().isEmpty() || PrenomAdulte.getText().isEmpty() || Num.getText().isEmpty() ||
                LieuAdulte.getText().isEmpty() || AdresseAdulte.getText().isEmpty() || Diplome.getText().isEmpty() ||
                Proffesion.getText().isEmpty() || DatePickerAdulte.getValue() == null) {

            if (NomAdulte.getText().isEmpty()) NomAdulte.setStyle("-fx-border-color: red");
            if (PrenomAdulte.getText().isEmpty()) PrenomAdulte.setStyle("-fx-border-color: red");
            if (Num.getText().isEmpty()) Num.setStyle("-fx-border-color: red");
            if (LieuAdulte.getText().isEmpty()) LieuAdulte.setStyle("-fx-border-color: red");
            if (AdresseAdulte.getText().isEmpty()) AdresseAdulte.setStyle("-fx-border-color: red");
            if (Diplome.getText().isEmpty()) Diplome.setStyle("-fx-border-color: red");
            if (Proffesion.getText().isEmpty()) Proffesion.setStyle("-fx-border-color: red");
            if (DatePickerAdulte.getValue() == null) DatePickerAdulte.setStyle("-fx-border-color: red");

        } else {
            inscrireAdulte(NomAdulte.getText(), PrenomAdulte.getText(), AdresseAdulte.getText(),
                    LieuAdulte.getText(), DatePickerAdulte.getValue(), Num.getText(),
                    Diplome.getText(), Proffesion.getText());
            NomAdulte.setText("");
            PrenomAdulte.setText("");
            AdresseAdulte.setText("");
            Num.setText("");
            Diplome.setText("");
            Proffesion.setText("");
            LieuAdulte.setText("");
            DatePickerAdulte.setValue(null);
            NomAdulte.setStyle(null);
            PrenomAdulte.setStyle(null);
            Num.setStyle(null);
            LieuAdulte.setStyle(null);
            AdresseAdulte.setStyle(null);
            Diplome.setStyle(null);
            Proffesion.setStyle(null);
            DatePickerAdulte.setStyle(null);
            showSuccessAlert();
        }
    }

    @FXML
    public void inscrireAdulte(String nom, String prenom, String adresse, String lieu, LocalDate date,
                               String num, String diplome, String profession) throws SQLException {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "INSERT INTO patients (nom, prenom, adresse, lieu_naissance, date_naissance, num_personel, diplome, profession) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                preparedStatement.setString(1, nom);
                preparedStatement.setString(2, prenom);
                preparedStatement.setString(3, adresse);
                preparedStatement.setString(4, lieu);
                preparedStatement.setDate(5, java.sql.Date.valueOf(date)); // Conversion LocalDate to java.sql.Date
                preparedStatement.setString(6, num);
                preparedStatement.setString(7, diplome);
                preparedStatement.setString(8, profession);
                preparedStatement.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                connectDb.close();
            }
        }
    }

    @FXML
    public void buttonSaveEnfant(ActionEvent event) throws SQLException {
        // Validation des champs
        if (NomEnfant.getText().isEmpty() || PrenomEnfant.getText().isEmpty() || NumPere.getText().isEmpty() ||
                LieuEnfant.getText().isEmpty() || AdresseEnfant.getText().isEmpty() || NiveauEtude.getText().isEmpty() ||
                DatePickerEnfant.getValue() == null) {

            if (NomEnfant.getText().isEmpty()) NomEnfant.setStyle("-fx-border-color: red");
            if (PrenomEnfant.getText().isEmpty()) PrenomEnfant.setStyle("-fx-border-color: red");
            if (NumPere.getText().isEmpty()) NumPere.setStyle("-fx-border-color: red");
            if (LieuEnfant.getText().isEmpty()) LieuEnfant.setStyle("-fx-border-color: red");
            if (AdresseEnfant.getText().isEmpty()) AdresseEnfant.setStyle("-fx-border-color: red");
            if (NiveauEtude.getText().isEmpty()) NiveauEtude.setStyle("-fx-border-color: red");
            if (DatePickerEnfant.getValue() == null) DatePickerEnfant.setStyle("-fx-border-color: red");

        } else {
            inscrireEnfant(NomEnfant.getText(), PrenomEnfant.getText(), AdresseEnfant.getText(),
                    LieuEnfant.getText(), DatePickerEnfant.getValue(), NumPere.getText(),
                    NiveauEtude.getText());
            NomEnfant.setText("");
            PrenomEnfant.setText("");
            AdresseEnfant.setText("");
            NumPere.setText("");
            NiveauEtude.setText("");
            LieuEnfant.setText("");
            DatePickerEnfant.setValue(null);
            NomEnfant.setStyle(null);
            PrenomEnfant.setStyle(null);
            NumPere.setStyle(null);
            LieuEnfant.setStyle(null);
            AdresseEnfant.setStyle(null);
            NiveauEtude.setStyle(null);
            DatePickerEnfant.setStyle(null);
            showSuccessAlert();
        }
    }

    @FXML
    public void inscrireEnfant(String nom, String prenom, String adresse, String lieu, LocalDate date,
                               String num, String niveauEtude) throws SQLException {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "INSERT INTO patients (nom, prenom, adresse, lieu_naissance, date_naissance, tlph_parent, classe_etude,enfant) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = connectDb.prepareStatement(query)) {
                preparedStatement.setString(1, nom);
                preparedStatement.setString(2, prenom);
                preparedStatement.setString(3, adresse);
                preparedStatement.setString(4, lieu);
                preparedStatement.setDate(5, java.sql.Date.valueOf(date)); // Conversion LocalDate to java.sql.Date
                preparedStatement.setString(6, num);
                preparedStatement.setString(7, niveauEtude);
                preparedStatement.setInt(8, 1);
                preparedStatement.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                connectDb.close();
            }
        }
    }

    private void showSuccessAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Inscription réussie");
        alert.setHeaderText(null);
        alert.setContentText("L'inscription a été réalisée avec succès !");
        alert.showAndWait();
    }
}
