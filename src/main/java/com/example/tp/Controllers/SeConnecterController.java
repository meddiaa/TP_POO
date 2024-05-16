package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import com.example.tp.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;


public class SeConnecterController {

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private Label WarningLabel;

    @FXML
    public boolean checkLogin(String username , String password){
        boolean loginSuccessful = false;
        try {
            // établissement de la connexion avec la BDD TP_POO
            ConnexionBdd connexionBdd = new ConnexionBdd();
            Connection connectDb = connexionBdd.getConnection();

            if (connectDb != null) {
                String query = "SELECT * FROM users WHERE username = ?";
                PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                preparedStatement.setString(1, username);

                ResultSet resultSet = preparedStatement.executeQuery();

                while (resultSet.next()) {
                    String storedPassword = resultSet.getString("password"); // récupération du mot de passe de la BDD

                    if (password.equals(storedPassword)) { // garantir que les majuscule et les miniscules sont different
                        loginSuccessful = true;
                        break;
                    }
                }

                resultSet.close();
                preparedStatement.close();
                connectDb.close();

            } else {
                System.err.println("Failed to connect to the database.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return loginSuccessful;
    }



    @FXML
    public void onConnectButtonClick(ActionEvent event) throws IOException {
        String enteredUsername = username.getText().trim(); // superession des espaces avant et apres
        String enteredPassword = password.getText();

        if (enteredUsername.isEmpty() || enteredPassword.isEmpty()) { // vérfer si les labels sont vides ?
            username.setStyle("-fx-border-color: red;");
            password.setStyle("-fx-border-color: red;");

            return;
        }
        if (!(checkLogin(enteredUsername, enteredPassword))) {
            WarningLabel.setText("Nom d'utilisateur ou mot de passe incorrect.");
            username.setStyle("-fx-border-color: red;");
            password.setStyle("-fx-border-color: red;");
            username.setText("");
            password.setText("");
        }else{
            ((Node) (event.getSource())).getScene().getWindow().hide(); // fermer la fenetre avant
            hh(event);
        }


    }

    @FXML
    public void onSinscrireClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/tp/View/nvCompte.fxml"));
        Parent root = fxmlLoader.load();

        Stage stage = new Stage();
        stage.setTitle("Nouveau compte");
        stage.initModality(Modality.APPLICATION_MODAL); // Optionally, make the new stage modal
        Scene scene = new Scene(root, 400, 600);
        scene.getStylesheets().add(getClass().getResource("/com/example/tp/View/style_sheet.css").toExternalForm());

        stage.setScene(scene);
        stage.showAndWait(); // Use showAndWait() if you want the new stage to be modal
    }


    public void hh(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/tp/View/mainMenu.fxml"));
        Parent root = fxmlLoader.load();

        Stage stage = new Stage();
        stage.setTitle("Nouveau compte");
        stage.initModality(Modality.APPLICATION_MODAL); // Optionally, make the new stage modal
        Scene scene = new Scene(root, 900, 700);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/com/example/tp/View/style_sheet.css")).toExternalForm());

        stage.setScene(scene);
        stage.show(); // Use showAndWait() if you want the new stage to be modal

    }
    }
