package com.example.tp.Controllers;

import com.example.tp.Models.Orthophoniste;
import com.example.tp.Models.UserSession;
import com.example.tp.ConnexionBdd;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ParamController {
    @FXML
    private TableView<Orthophoniste> tab;
    @FXML
    private TableColumn<Orthophoniste, String> tabNom;
    @FXML
    private TableColumn<Orthophoniste, String> tabPrenom;
    @FXML
    private TableColumn<Orthophoniste, String> tabEmail;
    @FXML
    private TableColumn<Orthophoniste, String> tabNum;

    @FXML
    private Accordion acc;

    @FXML
    private TitledPane infos;
    @FXML
    private TitledPane documentation;
    @FXML
    private TitledPane modif;

    @FXML
    private TextField labelNomUser;
    @FXML
    private TextField labelMdps;
    @FXML
    private TextField labelEmail;
    @FXML
    private TextField labelNum;

    private FXMLLoader loader;

    public void initialize() {
        tabNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        tabPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        tabEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        tabNum.setCellValueFactory(new PropertyValueFactory<>("numeroDeTelephone"));
        // Add listener to the Accordion to call onInfosExpanded when the infos pane is expanded
        acc.expandedPaneProperty().addListener((observable, oldPane, newPane) -> {
            if (newPane == infos) {
                onInfosExpanded();
            }
        });
        String userName = UserSession.getInstance().getUserName();
        loader = new FXMLLoader(getClass().getResource("/com/example/tp/View/menu.fxml"));
    }

    @FXML
    private void onInfosExpanded() {
        documentation.setExpanded(false);
        modif.setExpanded(false);
        Orthophoniste orthophoniste = new Orthophoniste();
        List<Orthophoniste> orthophonistes = orthophoniste.getOrthophonistes();
        ObservableList<Orthophoniste> orthophonistesData = FXCollections.observableArrayList(orthophonistes);
        tab.setItems(orthophonistesData);
    }

    @FXML
    private void onUpdateButtonClick() {
        String selectedOrthophoniste = UserSession.getInstance().getUserName();

        if (selectedOrthophoniste != null) {
            boolean orthophonisteExists = checkIfOrthophonisteExists(selectedOrthophoniste);
            if (orthophonisteExists) {
                String nom = labelNomUser.getText();
                String mdp = labelMdps.getText();
                String email = labelEmail.getText();
                String num = labelNum.getText();
                if(nom.isEmpty() || mdp.isEmpty() || email.isEmpty() || num.isEmpty())
                {
                    showAlert(Alert.AlertType.ERROR, "Error", null, "Il faut remplir tous les champs.");
                }else{
                    boolean updated = updateOrthophoniste(selectedOrthophoniste, nom, mdp, email, num);
                    if (updated) {
                        showAlert(Alert.AlertType.INFORMATION, "Success", null, "Orthophoniste updated successfully.");
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Error", null, "Failed to update orthophoniste.");
                    }
                }
            } else {
                showAlert(Alert.AlertType.WARNING, "Warning", null, "Orthophoniste does not exist in the database.");
            }
        } else {
            showAlert(Alert.AlertType.WARNING, "Warning", null, "Please select an orthophoniste to update.");
        }
    }

    private boolean checkIfOrthophonisteExists(String orthophoniste) {
        boolean orthophonisteExists = false;
        ConnexionBdd connexionBdd = new ConnexionBdd();
        try (Connection connection = connexionBdd.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM users WHERE username = ?")) {
            preparedStatement.setString(1, orthophoniste);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                orthophonisteExists = resultSet.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orthophonisteExists;
    }

    private boolean updateOrthophoniste(String orthophoniste, String nom, String motDePasse, String email, String numeroTel) {
        boolean updated = false;
        try (Connection connection = new ConnexionBdd().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement("UPDATE users SET username = ?, password = ?, email = ?, numero_tel = ? WHERE username = ?")) {
            preparedStatement.setString(1, nom);
            preparedStatement.setString(2, motDePasse);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, numeroTel);
            preparedStatement.setString(5, orthophoniste);
            int rowsAffected = preparedStatement.executeUpdate();
            updated = rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return updated;
    }

    private void showAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
