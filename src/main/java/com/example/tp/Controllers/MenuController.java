package com.example.tp.Controllers;

import com.example.tp.Models.UserSession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuController {
    @FXML
    public Label LabelNomUtilisateur;

    @FXML
    public void initialize() {
        String userName = UserSession.getInstance().getUserName();
        if (userName != null) {
            LabelNomUtilisateur.setText(userName);
        }
    }
    @FXML
    public String getSelectedOrthophoniste() {
        return LabelNomUtilisateur.getText();
    }

    @FXML
    public void onRdvClick(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/SideBar.fxml"));
        Parent root = loader.load();
        Scene newScene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(newScene);
        SideBarController controller = loader.getController();
        controller.onRDVClick(event);
        stage.show();
    }

    @FXML
    public void onAfficheRendezVous(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/RendzVous.fxml"));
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
    public void onDossierClick(ActionEvent event) throws IOException {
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
        UserSession.getInstance().setUserName(LabelNomUtilisateur.getText()); // Définir l'utilisateur connecté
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
