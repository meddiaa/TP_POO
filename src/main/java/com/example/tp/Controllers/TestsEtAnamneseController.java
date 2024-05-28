package com.example.tp.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import com.example.tp.Models.SerieExercice;
import com.example.tp.Models.SerieQst;
import com.example.tp.ConnexionBdd;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestsEtAnamneseController {
    @FXML
    private TableView<SerieExercice> tabExos;
    @FXML
    private TableColumn<SerieExercice, Integer> numSerieExo;
    @FXML
    private TableColumn<SerieExercice, String> nomSerieExo;
    @FXML
    private TableColumn<SerieExercice, String> CapaciteExos;

    @FXML
    private TableView<SerieQst> tabQst;
    @FXML
    private TableColumn<SerieQst, Integer> numSerieQst;
    @FXML
    private TableColumn<SerieQst, String> nomSerieQst;
    @FXML
    private TableColumn<SerieQst, String> CapaciteQst;

    @FXML
    private void initialize() {
        // Initializing columns for Series Exos
        numSerieExo.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomSerieExo.setCellValueFactory(new PropertyValueFactory<>("nom"));
        CapaciteExos.setCellValueFactory(new PropertyValueFactory<>("capacite"));
        refreshSeriesTable();

        // Add row click listener for Series Exos
        tabExos.setRowFactory(tv -> {
            TableRow<SerieExercice> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && (!row.isEmpty())) {
                    SerieExercice rowData = row.getItem();
                    openAddQuestionsWindow(rowData);
                }
            });
            return row;
        });

        // Initializing columns for Series Qst
        numSerieQst.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomSerieQst.setCellValueFactory(new PropertyValueFactory<>("nom"));
        CapaciteQst.setCellValueFactory(new PropertyValueFactory<>("capacite"));
        refreshQuestionsTable();

        // Add row click listener for Series Qst
        tabQst.setRowFactory(tv -> {
            TableRow<SerieQst> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && (!row.isEmpty())) {
                    SerieQst rowData = row.getItem();
                    openAddQuestionsWindow(rowData);
                }
            });
            return row;
        });
    }

    @FXML
    private void onAjouteSerieExo(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/AjouterSerie.fxml"));
            Parent root = loader.load();
            AjouterSerieController ajouterSerieController = loader.getController();
            ajouterSerieController.setParentController(this);

            Scene newScene = new Scene(root);
            Stage newStage = new Stage();
            newStage.setScene(newScene);
            newStage.setTitle("Ajouter Série d'exercices");
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onAjouteSerieQst(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/AjouterSerieQst.fxml"));
            Parent root = loader.load();
            AjouterSerieQstController ajouterSerieQstController = loader.getController();
            ajouterSerieQstController.setParentController(this);

            Scene newScene = new Scene(root);
            Stage newStage = new Stage();
            newStage.setScene(newScene);
            newStage.setTitle("Ajouter Série de questions");
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void refreshSeriesTable() {
        ObservableList<SerieExercice> seriesList = FXCollections.observableArrayList();
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "SELECT * FROM serieexercices";
            try (Statement statement = connectDb.createStatement()) {
                ResultSet rs = statement.executeQuery(query);
                while (rs.next()) {
                    int id = rs.getInt("id_série");
                    String nom = rs.getString("nom");
                    String capacite = rs.getString("capacite");
                    seriesList.add(new SerieExercice(id, nom, capacite));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                try {
                    connectDb.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        tabExos.setItems(seriesList);
    }

    public void refreshQuestionsTable() {
        ObservableList<SerieQst> seriesList = FXCollections.observableArrayList();
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "SELECT * FROM serieqst";
            try (Statement statement = connectDb.createStatement()) {
                ResultSet rs = statement.executeQuery(query);
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nom = rs.getString("nom");
                    String capacite = rs.getString("capacite");
                    seriesList.add(new SerieQst(id, nom, capacite));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                try {
                    connectDb.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        tabQst.setItems(seriesList);
    }

    private void openAddQuestionsWindow(SerieExercice serieExercice) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/AjouterQuestion.fxml"));
            Parent root = loader.load();
            AjouterQuestionController ajouterQuestionController = loader.getController();
            ajouterQuestionController.setSerieExercice(serieExercice);

            Scene newScene = new Scene(root);
            Stage newStage = new Stage();
            newStage.setScene(newScene);
            newStage.setTitle("Ajouter Questions à " + serieExercice.getNom());
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void openAddQuestionsWindow(SerieQst serieQst) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/AjouterExercice.fxml"));
            Parent root = loader.load();
            AjouterExerciceController ajouterQuestionQstController = loader.getController();
            ajouterQuestionQstController.setSerieExercice(serieQst);

            Scene newScene = new Scene(root);
            Stage newStage = new Stage();
            newStage.setScene(newScene);
            newStage.setTitle("Ajouter Questions à " + serieQst.getNom());
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
