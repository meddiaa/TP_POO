
package com.example.tp.Controllers;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;


import java.io.IOException;

public class MenuController {
    public void onAfficheDossiers(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/DossiersPatients.fxml"));
            Parent root = loader.load();
            Scene newScene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(newScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }
    public void onAfficheAnam(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/Anamnese.fxml"));
            Parent root = loader.load();
            Scene newScene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(newScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }

    public  void navigateToAccueil(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Accueil.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
    public  void navigateToCalendrier(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Calendrier.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }
    public  void navigateToPlanning(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Planning.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }
    public  void navigateToParametre(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("parametre.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }
    public void onAjouteRendezvous(ActionEvent event) {
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/Consultation.fxml"));
            Parent root = loader.load();
            // Create a new stage if it doesn't exist
            Stage stage = new Stage();
            stage.setTitle("Ajouter Rendez-vous");
            stage.initModality(Modality.APPLICATION_MODAL); // Optionally, make the new stage modal

            // Set up the scene with the loaded FXML content
            Scene scene = new Scene(root, 400, 600);

            // Set the scene for the stage and show the stage
            stage.setScene(scene);
            stage.showAndWait();
        }catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }
    public void onAjouteSeanceDeSuivi(ActionEvent event) {
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/SeanceDeSuivi.fxml"));
            Parent root = loader.load();
            // Create a new stage if it doesn't exist
            Stage stage = new Stage();
            stage.setTitle("Ajouter Rendez-vous");
            stage.initModality(Modality.APPLICATION_MODAL); // Optionally, make the new stage modal

            // Set up the scene with the loaded FXML content
            Scene scene = new Scene(root, 400, 600);

            // Set the scene for the stage and show the stage
            stage.setScene(scene);
            stage.showAndWait();
        }catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }
    public void onAjouteAtelier(ActionEvent event) {
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/Atelier.fxml"));
            Parent root = loader.load();
            // Create a new stage if it doesn't exist
            Stage stage = new Stage();
            stage.setTitle("Ajouter Rendez-vous");
            stage.initModality(Modality.APPLICATION_MODAL); // Optionally, make the new stage modal

            // Set up the scene with the loaded FXML content
            Scene scene = new Scene(root, 400, 600);

            // Set the scene for the stage and show the stage
            stage.setScene(scene);
            stage.showAndWait();
        }catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }


}
