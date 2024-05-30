package com.example.tp.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import com.example.tp.Models.SerieExercice;
import java.util.Optional;
import com.example.tp.Models.SerieQst;
import com.example.tp.ConnexionBdd;
import javafx.scene.control.Alert;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ButtonType;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import com.example.tp.Models.Anamnese;
import com.example.tp.Models.AnamneseEnfant;
import com.example.tp.Models.AnamneseAdulte;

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
    private TableView<Anamnese> tabAnam;
    @FXML
    private TableColumn<Anamnese, Integer> numAna;
    @FXML
    private TableColumn<Anamnese, String> nomAna;
    @FXML
    private TableColumn<Anamnese, String> typeAna;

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

        numSerieQst.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomSerieQst.setCellValueFactory(new PropertyValueFactory<>("nom"));
        CapaciteQst.setCellValueFactory(new PropertyValueFactory<>("capacite"));
        refreshQuestionsTable();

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

        // Initializing columns for Anamnese
        numAna.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomAna.setCellValueFactory(new PropertyValueFactory<>("nom"));
        typeAna.setCellValueFactory(new PropertyValueFactory<>("type"));
        refreshAnamnesesTable();

        // Add row click listener for Anamnese
        tabAnam.setRowFactory(tv -> {
            TableRow<Anamnese> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && (!row.isEmpty())) {
                    Anamnese rowData = row.getItem();
                    if ("Adulte".equals(rowData.getType())) {
                        openQuestionsAnamAdulteWindow(rowData);
                    } else if ("Enfant".equals(rowData.getType())) {
                        openQuestionsAnamEnfantWindow(rowData);
                    }
                }
            });
            return row;
        });
    }

    private void openQuestionsAnamAdulteWindow(Anamnese anamnese) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/QuestionsAnamAdulte.fxml"));
            Parent root = loader.load();
            QuestionsAnamAdulte questionsAnamController = loader.getController();
            questionsAnamController.setAnamnese(anamnese); // Passer l'anamnèse sélectionnée
            Scene newScene = new Scene(root);
            Stage newStage = new Stage();
            newStage.setScene(newScene);
            newStage.setTitle("Questions Anamnese - " + anamnese.getNom());
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void openQuestionsAnamEnfantWindow(Anamnese anamnese) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/QuestionsAnamEnfant.fxml"));
            Parent root = loader.load();
            QuestionAnamEnfant questionsAnamEnfantController = loader.getController();
            questionsAnamEnfantController.setAnamnese(anamnese); // Passer l'anamnèse sélectionnée
            Scene newScene = new Scene(root);
            Stage newStage = new Stage();
            newStage.setScene(newScene);
            newStage.setTitle("Questions Anamnese - " + anamnese.getNom());
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void refreshAnamnesesTable() {
        ObservableList<Anamnese> anamnesesList = FXCollections.observableArrayList();
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "SELECT * FROM Anamnese";
            try (Statement statement = connectDb.createStatement()) {
                ResultSet rs = statement.executeQuery(query);
                while (rs.next()) {
                    int id = rs.getInt("id_anam");
                    String nom = rs.getString("nom");
                    String type = rs.getString("type");
                    if (type.equals("Adulte")) {
                        anamnesesList.add(new AnamneseAdulte(id, nom));
                    } else {
                        anamnesesList.add(new AnamneseEnfant(id, nom));
                    }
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
        tabAnam.setItems(anamnesesList);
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
    private void onSupprimeAnam(ActionEvent event) {
        // Récupérer l'anamnèse sélectionnée
        Anamnese selectedAnamnese = tabAnam.getSelectionModel().getSelectedItem();

        if (selectedAnamnese != null) {
            // Confirmer la suppression
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation de suppression");
            alert.setHeaderText("Supprimer l'anamnèse sélectionnée ?");
            alert.setContentText("Êtes-vous sûr de vouloir supprimer cette anamnèse ?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                // Supprimer d'abord les enregistrements liés dans la table questionsanam
                deleteRelatedQuestions(selectedAnamnese.getId());

                // Supprimer l'anamnèse de la base de données
                int idAnamnese = selectedAnamnese.getId();
                ConnexionBdd connexionBdd = new ConnexionBdd();
                Connection connectDb = connexionBdd.getConnection();
                if (connectDb != null) {
                    String query = "DELETE FROM Anamnese WHERE id_anam = " + idAnamnese;
                    try (Statement statement = connectDb.createStatement()) {
                        int rowsAffected = statement.executeUpdate(query);
                        if (rowsAffected > 0) {
                            // Actualiser la table des anamnèses après la suppression
                            refreshAnamnesesTable();
                            System.out.println("L'anamnèse a été supprimée avec succès.");
                        } else {
                            System.out.println("Échec de la suppression de l'anamnèse.");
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
            }
        } else {
            // Aucune anamnèse sélectionnée
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aucune sélection");
            alert.setHeaderText("Aucune anamnèse sélectionnée");
            alert.setContentText("Veuillez sélectionner une anamnèse à supprimer.");
            alert.showAndWait();
        }
    }

    // Méthode pour supprimer les questions liées à une anamnèse donnée
    private void deleteRelatedQuestions(int anamneseId) {
        ConnexionBdd connexionBdd = new ConnexionBdd();
        Connection connectDb = connexionBdd.getConnection();
        if (connectDb != null) {
            String query = "DELETE FROM questionsanam WHERE anamnese_id = " + anamneseId;
            try (Statement statement = connectDb.createStatement()) {
                int rowsAffected = statement.executeUpdate(query);
                System.out.println(rowsAffected + " questions ont été supprimées pour l'anamnèse avec l'id " + anamneseId);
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

    @FXML
    public void onAjouteAnamnèse(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/AjouterAnamnese.fxml"));
            Parent root = loader.load();
            Scene newScene = new Scene(root);
            Stage newStage = new Stage();
            newStage.setScene(newScene);
            newStage.setTitle("Ajouter Patient");
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
