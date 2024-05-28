package com.example.tp.Controllers;

import com.example.tp.Models.UserSession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.w3c.dom.events.MouseEvent;

import java.io.IOException;
import java.util.Objects;

public class SideBarController {
    @FXML
    private Label userLabel;

    @FXML
    private BorderPane bp;

    @FXML
    public void initialize() {
        String userName = UserSession.getInstance().getUserName();
        if (userName != null) {
            userLabel.setText(userName);
        }
    }

    @FXML
    public void init(ActionEvent event, String user) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/SideBar.fxml"));
            Parent root = loader.load();
            SideBarController controller = loader.getController();
            controller.setUserName(user);
            Scene newScene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(newScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Handle potential FXML loading errors
        }
    }

    private void setUserName(String user) {
        this.userLabel.setText(user);
    }

    public void onDossiersClick(ActionEvent event) throws IOException {
        Parent root = null;
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/tp/View/Dossiers.fxml")));
        bp.setCenter(root);
    }

    @FXML
    public void onRDVClick(ActionEvent event) throws IOException {
        Parent root = null;
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/tp/View/RendzVous.fxml")));
        this.bp.setCenter(root);
    }

    public void onAccClick(ActionEvent event) throws IOException {
        // load the MainMenu again and set the username
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/MainMenu.fxml"));
        Parent root = loader.load();
        MenuController controller = loader.getController();
        Scene newScene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(newScene);
        stage.show();
    }

    public void onLogoutClick(ActionEvent event) throws IOException {
        // load the MainMenu again and set the username
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/SeConnecter.fxml"));
        Parent root = loader.load();
        Scene newScene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(newScene);
        stage.show();
    }

    public void onStatsClicked(ActionEvent event) throws IOException {
        Parent root = null;
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/tp/View/Stats.fxml")));
        this.bp.setCenter(root);
    }

    public void onParamClicked(ActionEvent event) throws IOException {
        Parent root = null;
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/tp/View/Param.fxml")));
        this.bp.setCenter(root);
    }
    public void onTestClick(ActionEvent event) throws IOException {
        Parent root = null;
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/tp/View/TestsEtAnamneses.fxml")));
        this.bp.setCenter(root);
    }


}