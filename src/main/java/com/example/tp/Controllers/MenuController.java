
package com.example.tp.Controllers;

import com.example.tp.HelloApplication;
import com.example.tp.Models.Orthophoniste;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import com.example.tp.Controllers.SideBarController;

import java.io.IOException;
import java.util.Objects;

import static com.example.tp.HelloApplication.currentOrthophoniste;

public class MenuController {
    @FXML
    public Label LabelNomUtilisateur;


    @FXML
    public void init(ActionEvent event, String user){

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/MainMenu.fxml"));
            Parent root = loader.load();
            MenuController controller = loader.getController();
            controller.setUserName(user);
            Scene newScene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(newScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }

    private void setUserName(String user) {
        this.LabelNomUtilisateur.setText(user);
    }

    @FXML
    public void onRdvClick(ActionEvent event) throws IOException {
        // load the side bar menu
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/SideBar.fxml"));
        Parent root = loader.load();
        Scene newScene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(newScene);
        SideBarController controller = loader.getController();
        controller.onRDVClick(event);
        stage.show();
    }

    public void onAfficheRendezVous(ActionEvent event)
    {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/RendzVous.fxml"));
            Parent root = loader.load();
            Scene newScene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(newScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Gérer les éventuelles erreurs de chargement du FXML
        }
    }


    @FXML
    public void onDossierClick(ActionEvent event) throws IOException {
        // load the side bar menu
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/SideBar.fxml"));
        Parent root = loader.load();
        Scene newScene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(newScene);
        SideBarController controller = loader.getController();
        controller.onDossiersClick(event);
        stage.show();

    }

    @FXML
    public void onParamClick(ActionEvent event) throws IOException {
        // load the side bar menu
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/SideBar.fxml"));
        Parent root = loader.load();
        Scene newScene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(newScene);
        SideBarController controller = loader.getController();
        controller.onParamClicked(event);
        stage.show();

    }

    @FXML
    public void onStatsClick(ActionEvent event) throws IOException {
        // load the side bar menu
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/SideBar.fxml"));
        Parent root = loader.load();
        Scene newScene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(newScene);
        SideBarController controller = loader.getController();
        controller.onStatsClicked(event);
        stage.show();

    }
}
