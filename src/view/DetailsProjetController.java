
package view;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import models.Projet;

public class DetailsProjetController {

    @FXML
    private Label labelTitre;

    @FXML
    private Label labelDescription;

    @FXML
    private Label labelCategorie;

    @FXML
    private Label labelMontantSouhaite;

    @FXML
    private Label labelMontantCollecte;

    @FXML
    private Label labelPorteur;

    @FXML
    private Label labelStatut;

    private Projet projet;

    public void setProjet(Projet projet) {

        this.projet = projet;

        labelTitre.setText(projet.getTitre());
        labelDescription.setText(projet.getDescription());
        labelCategorie.setText(projet.getCategorie());

        labelMontantSouhaite.setText(
                projet.getMontantSouhaite() + " TND");

        labelMontantCollecte.setText(
                projet.getMontantCollecte() + " TND");

        labelPorteur.setText(
                String.valueOf(projet.getPorteur()));

        labelStatut.setText(
                projet.getStatut().toString());
    }

    @FXML
    private void retourListe() throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("listeProjets.fxml"));

        Stage stage = (Stage) labelTitre.getScene().getWindow();

        stage.setScene(new Scene(root));
    }
}
