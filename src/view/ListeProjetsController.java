package view;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;

import models.Projet;
import services.ProjetService;

public class ListeProjetsController {

    @FXML private ListView<Projet> listeProjets;
    @FXML private ComboBox<String> filtreCategorie;

    private ProjetService projetService = new ProjetService();

    @FXML
    private void initialize() {
        filtreCategorie.getItems().addAll("Toutes", "Social", "Environnemental", "Economique");
        filtreCategorie.setValue("Toutes");
        filtreCategorie.setOnAction(e -> actualiser());

        listeProjets.setCellFactory(param -> new ListCell<Projet>() {
            @Override
            protected void updateItem(Projet projet, boolean empty) {
                super.updateItem(projet, empty);
                if (empty || projet == null) {
                    setText(null);
                } else {
                    setText(projet.getTitre()
                            + " | " + projet.getCategorie()
                            + " | " + projet.getMontantCollecte() + " / "
                            + projet.getMontantSouhaite() + " DT");
                }
            }
        });
        actualiser();
    }

    @FXML
    private void actualiser() {
        listeProjets.setItems(FXCollections.observableArrayList(
                projetService.getProjetsValidesParCategorie(filtreCategorie.getValue())));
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
        DetailsProjetController controller = Main.afficher("detailsProjet.fxml");
        controller.setProjet(projet);
    }

    @FXML
    private void retourAccueil() throws IOException {
        Main.afficher("accueil.fxml");
    }
}