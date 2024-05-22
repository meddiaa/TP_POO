package com.example.tp;

import com.example.tp.Controllers.MenuController;
import com.example.tp.Models.Orthophoniste;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

// start
public class SideBar extends Application {
    public static Orthophoniste currentOrthophoniste;
    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("View/SideBar.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 700);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("View/MainMenuStyle.css")).toExternalForm());
        stage.setTitle("Se connecter");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}