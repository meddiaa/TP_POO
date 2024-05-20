package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;

import com.example.tp.HelloApplication;
import com.example.tp.Models.Orthophoniste;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import com.example.tp.Models.Orthophoniste;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;




public class SeConnecterController {


    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private Label WarningLabel;


    @FXML
    public void onConnectButtonClick(ActionEvent event) {
        String enteredUsername = username.getText().trim(); // superession des espaces avant et apres
        String enteredPassword = password.getText();
        Orthophoniste orthophoniste = new Orthophoniste(enteredUsername, enteredPassword);
        if (enteredUsername.isEmpty() || enteredPassword.isEmpty()) { // vérfer si les labels sont vides ?
            username.setStyle("-fx-border-color: red;");
            password.setStyle("-fx-border-color: red;");

            return;
        }
        if (!(orthophoniste.checkLogin(enteredUsername, enteredPassword))) {
            WarningLabel.setText("Nom d'utilisateur ou mot de passe incorrect.");
            username.setStyle("-fx-border-color: red;");
            password.setStyle("-fx-border-color: red;");
            username.setText("");
            password.setText("");
        } else {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/Menu.fxml"));
                Parent root = loader.load();
                Scene newScene = new Scene(root);
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(newScene);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
            }
        }


    }

    @FXML
    public void onSinscrireClick(ActionEvent event) throws IOException {
        // Load the FXML file
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/tp/View/nvCompte.fxml"));
        Parent root = fxmlLoader.load();

        // Create a new stage if it doesn't exist
        Stage stage = new Stage();
        stage.setTitle("Nouveau compte");
        stage.initModality(Modality.APPLICATION_MODAL); // Optionally, make the new stage modal

        // Set up the scene with the loaded FXML content
        Scene scene = new Scene(root, 400, 600);
        scene.getStylesheets().add(getClass().getResource("/com/example/tp/View/style_sheet.css").toExternalForm());

        // Set the scene for the stage and show the stage
        stage.setScene(scene);
        stage.showAndWait(); // Use showAndWait() if you want the new stage to be modal
    }


}
