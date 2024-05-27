package com.example.tp.Controllers;

import com.example.tp.Models.Orthophoniste;
import com.example.tp.Models.UserSession;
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

import static com.example.tp.HelloApplication.currentOrthophoniste;

public class SeConnecterController {

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private Label WarningLabel;

    @FXML
    public void onConnectButtonClick(ActionEvent event) {
        String enteredUsername = username.getText().trim();
        String enteredPassword = password.getText();
        Orthophoniste orthophoniste = new Orthophoniste(enteredUsername, enteredPassword);

        if (enteredUsername.isEmpty() || enteredPassword.isEmpty()) {
            username.setStyle("-fx-border-color: red;");
            password.setStyle("-fx-border-color: red;");
            return;
        }

        if (!orthophoniste.checkLogin(enteredUsername, enteredPassword)) {
            WarningLabel.setText("Nom d'utilisateur ou mot de passe incorrect.");
            username.setStyle("-fx-border-color: red;");
            password.setStyle("-fx-border-color: red;");
            username.setText("");
            password.setText("");
        } else {
            currentOrthophoniste.setUsername(enteredUsername);
            currentOrthophoniste.setMotDePasse(enteredPassword);
            UserSession.getInstance().setUserName(enteredUsername);
            switchToMainMenu(event);
        }
    }

    private void switchToMainMenu(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/MainMenu.fxml"));
            Parent root = loader.load();
            Scene newScene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(newScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void onSinscrireClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/tp/View/nvCompte.fxml"));
        Parent root = fxmlLoader.load();

        Stage stage = new Stage();
        stage.setTitle("Nouveau compte");
        stage.initModality(Modality.APPLICATION_MODAL);

        Scene scene = new Scene(root, 400, 600);
        scene.getStylesheets().add(getClass().getResource("/com/example/tp/View/style_sheet.css").toExternalForm());

        stage.setScene(scene);
        stage.showAndWait();
    }
}
