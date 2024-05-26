package com.example.tp.Controllers;

import com.example.tp.Models.Orthophoniste;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Accordion;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TitledPane;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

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
    }

    @FXML
    private void onInfosExpanded() {
        documentation.setExpanded(false);
        modif.setExpanded(false);

        // Fetch the orthophonists from the database
        Orthophoniste orthophoniste = new Orthophoniste();
        List<Orthophoniste> orthophonistes = orthophoniste.getOrthophonistes();

        // Set the table values to the orthophonists
        ObservableList<Orthophoniste> orthophonistesData = FXCollections.observableArrayList(orthophonistes);
        tab.setItems(orthophonistesData);
    }
}
