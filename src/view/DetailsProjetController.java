package view;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

import models.Projet;
import models.Utilisateur;
import services.UtilisateurService;

public class DetailsProjetController {

    @FXML private Label labelTitre;
    @FXML private Label labelDescription;
    @FXML private Label labelCategorie;
    @FXML private Label labelImpact;
    @FXML private Label labelMontantSouhaite;
    @FXML private Label labelMontantCollecte;
    @FXML private Label labelMontantRestant;
    @FXML private ProgressBar barreProgression;
    @FXML private Label labelPorteur;
    @FXML private Label labelStatut;
    @FXML private Button boutonContribuer;

    private Projet projet;

    public void setProjet(Projet projet) {
        this.projet = projet;

        labelTitre.setText(projet.getTitre());
        labelDescription.setText(projet.getDescription());
        labelCategorie.setText(projet.getCategorie());
        labelImpact.setText(projet.getImpact());
        labelMontantSouhaite.setText(projet.getMontantSouhaite() + " DT");
        labelMontantCollecte.setText(projet.getMontantCollecte() + " DT");
        labelMontantRestant.setText(projet.getMontantRestant() + " DT");
        barreProgression.setProgress(projet.getTauxFinancement());
        labelPorteur.setText(String.valueOf(projet.getPorteur()));
        labelStatut.setText(projet.getStatut().toString());

        Utilisateur u = UtilisateurService.getUtilisateurConnecte();
        boolean donateur = u != null && u.getRole().equals("Donateur");
        boutonContribuer.setVisible(donateur && projet.estOuvertAuxContributions());
    }

    @FXML
    private void contribuer() throws IOException {
        Main.afficher("contribution.fxml");
    }

    @FXML
    private void retourListe() throws IOException {
        Main.afficher("listeProjets.fxml");
    }
}