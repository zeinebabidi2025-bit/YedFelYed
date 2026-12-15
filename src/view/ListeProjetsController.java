package view;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.collections.FXCollections;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.ListCell;
import javafx.stage.Stage;

import models.Projet;
import services.ProjetService;

public class ListeProjetsController {

    @FXML
    private ListView<Projet> listeProjets;

    private ProjetService projetService = new ProjetService();

    @FXML
    private void initialize() {

        listeProjets.setCellFactory(param -> new ListCell<Projet>() {

            @Override
            protected void updateItem(Projet projet, boolean empty) {
                super.updateItem(projet, empty);

                if (empty || projet == null) {
                    setText(null);
                } else {
                    setText(projet.getTitre()
                            + " | " + projet.getCategorie()
                            + " | " + projet.getStatut());
                }
            }
        });

        actualiser();
    }

    @FXML
    private void actualiser() {

        listeProjets.setItems(
                FXCollections.observableArrayList(
                        projetService.getTousLesProjets()
                )
        );
    }

    @FXML
    private void ouvrirDetails() throws IOException {

        Projet projet = listeProjets.getSelectionModel().getSelectedItem();

        if (projet == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aucun projet sélectionné");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez sélectionner un projet.");
            alert.showAndWait();

            return;
        }

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("detailsProjet.fxml")
        );

        Parent root = loader.load();

        DetailsProjetController controller = loader.getController();
        controller.setProjet(projet);

        Stage stage = (Stage) listeProjets.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
