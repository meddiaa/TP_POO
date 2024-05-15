package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import com.example.tp.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.SQLException;

public class SinscrireController {

    @FXML
    TextField textFieldNom;
    @FXML
    TextField textFieldPrenom;
    @FXML
    TextField textFieldEmail;
    @FXML
    TextField textFieldUsername;
    @FXML
    PasswordField passwordField;
    @FXML
    public TextField textFieldAdresse;
    @FXML
    public TextField textFieldNum;
    @FXML
    Label lbl;

    @FXML
    public void inscrire(String nom, String pernom, String adresse, String email, String num, String password, String username) throws SQLException {
        // connexion a la base de donneé
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            // insertion des données dans la table users
            String query = "INSERT INTO users (username ,nom, prenom, email ,password, adresse,numero_tel ) VALUES (?,?,?,?,?,?,?)";
            try {
                java.sql.PreparedStatement preparedStatement = connectDb.prepareStatement(query);
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, nom);
                preparedStatement.setString(3, pernom);
                preparedStatement.setString(4, email);
                preparedStatement.setString(5, password);
                preparedStatement.setString(6, adresse);
                preparedStatement.setString(7,num );
                preparedStatement.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }

            connectDb.close();
        }
    }


    @FXML
    public void onSinscrireClick(ActionEvent event) throws SQLException {
        if (textFieldNom.getText().isEmpty() || textFieldPrenom.getText().isEmpty() || textFieldAdresse.getText().isEmpty() || textFieldEmail.getText().isEmpty() || textFieldNum.getText().isEmpty() || passwordField.getText().isEmpty() || textFieldUsername.getText().isEmpty()) {
            textFieldNom.setStyle("-fx-border-color: red");
            textFieldPrenom.setStyle("-fx-border-color: red");
            textFieldAdresse.setStyle("-fx-border-color: red");
            textFieldEmail.setStyle("-fx-border-color: red");
            textFieldNum.setStyle("-fx-border-color: red");
            passwordField.setStyle("-fx-border-color: red");
            textFieldUsername.setStyle("-fx-border-color: red");

        } else {
            inscrire(textFieldNom.getText(), textFieldPrenom.getText(), textFieldAdresse.getText(), textFieldEmail.getText(), textFieldNum.getText(), passwordField.getText(), textFieldUsername.getText());
            lbl.setText("Inscription réussie");
            textFieldNom.setText("");
            textFieldPrenom.setText("");
            textFieldAdresse.setText("");
            textFieldEmail.setText("");
            textFieldNum.setText("");
            passwordField.setText("");
            textFieldUsername.setText("");


        }


    }
}