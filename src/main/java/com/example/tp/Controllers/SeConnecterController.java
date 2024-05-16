package com.example.tp.Controllers;
import com.example.tp.ConnexionBdd;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SeConnecterController
{




    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private Label messageLabel;

    @FXML
    public void onConnectButtonClick(ActionEvent event) {
        String enteredUsername = username.getText().trim(); // superession des espaces avant et apres
        String enteredPassword = password.getText();

        if (enteredUsername.isEmpty() || enteredPassword.isEmpty()) { // vérfer si les labels sont vides ?
            messageLabel.setText("Veuillez entrer votre nom d'utilisateur et le mot de passe.");
            return;
        }

        try {
            // établissement de la connexion avec la BDD TP_POO
            ConnexionBdd connexionBdd = new ConnexionBdd();
            Connection connectDb = connexionBdd.getConnection();

            if (connectDb != null) {
                String query = "SELECT * FROM users WHERE username = ?";
                PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                preparedStatement.setString(1, enteredUsername);

                ResultSet resultSet = preparedStatement.executeQuery();

                boolean loginSuccessful = false;

                while (resultSet.next()) {
                    String storedPassword = resultSet.getString("password"); // récupération du mot de passe de la BDD

                    if (enteredPassword.equals(storedPassword)) { // garantir que les majuscule et les miniscules sont different
                        loginSuccessful = true;
                        break;
                    }
                }

                if (loginSuccessful) {
                    messageLabel.setText("connexion avec succées");
                } else {
                    messageLabel.setText("Nom d'utilisateur ou mot de passe incorrect.");
                }


                resultSet.close();
                preparedStatement.close();
                connectDb.close();

            } else {
                System.err.println("Failed to connect to the database.");
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
            messageLabel.setText("Error occurred during login.");
        }
    }
}
