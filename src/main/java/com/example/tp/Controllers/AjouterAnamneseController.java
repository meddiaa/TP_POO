package com.example.tp.Controllers;

import com.example.tp.ConnexionBdd;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.Parent;
import com.example.tp.Models.Anamnese;
import com.example.tp.Models.AnamneseAdulte;
import com.example.tp.Models.AnamneseEnfant;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;

public class AjouterAnamneseController implements Initializable
{
    @FXML
    TextField NomAnam;
    @FXML
    ComboBox<String> TypeAnam;
    private final String[] types = {"Enfant", "Adulte"};

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        TypeAnam.getItems().addAll(types);
    }
    @FXML
    private void onAjouteAnam() {
        String nom = NomAnam.getText();
        String type = TypeAnam.getValue();

        if (nom == null || nom.isEmpty() || type == null) {
            showErrorAlert();
            return; // Sortie de la méthode si l'un des champs est vide ou si le type est null
        }
        Anamnese anamnese;
        if (type.equals("Adulte")) {
            anamnese = new AnamneseAdulte(0, nom);
        } else {
            anamnese = new AnamneseEnfant(0, nom);
        }
        sauvegarderAnamnese(anamnese);
    }


    private void sauvegarderAnamnese(Anamnese anamnese) {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        try (Connection connection = connexionBdd.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO Anamnese (nom, type) VALUES (?, ?)")) {
            preparedStatement.setString(1, anamnese.getNom());
            preparedStatement.setString(2, anamnese.getType());
            preparedStatement.executeUpdate(); // Exécuter la requête SQL
            showSuccessAlert();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    private void showSuccessAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Question ajoutée");
        alert.setHeaderText(null);
        alert.setContentText("La question a été ajoutée avec succès !");
        alert.showAndWait();
    }

    private void showErrorAlert() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText("Remplir tous les champs");
        alert.showAndWait();
    }
}


