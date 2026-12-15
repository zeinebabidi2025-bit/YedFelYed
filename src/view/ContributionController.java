package view;

import java.io.IOException;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import models.Donateur;
import models.Projet;
import models.StatutProjet;
import models.Utilisateur;
import services.ContributionService;
import services.ProjetService;
import services.UtilisateurService;

public class ContributionController {

    @FXML
    private ListView<String> listeProjets;
    @FXML
    private VBox panneauDetails;
    @FXML
    private Label labelNom;
    @FXML
    private Label labelObjectif;
    @FXML
    private Label labelCollecte;
    @FXML
    private Label labelRestant;
    @FXML
    private ProgressBar barreProgression;
    @FXML
    private TextField champMontant;
    @FXML
    private Button boutonContribuer;
    @FXML
    private Label message;

    private Projet projetSelectionne;

    // La liste unique des projets (vient de ProjetService, plus de Main)
    private List<Projet> projets;

    // Au chargement de l'écran : remplir la liste des projets
    @FXML
    private void initialize() {
        projets = new ProjetService().getTousLesProjets();
        for (Projet p : projets) {
            listeProjets.getItems().add(p.getTitre() + " [" + p.getStatut() + "]");
        }
        panneauDetails.setVisible(false);
    }

    // Appelée quand on clique sur un projet de la liste
    @FXML
    private void choisirProjet() {
        int position = listeProjets.getSelectionModel().getSelectedIndex();
        if (position < 0) {
            return;
        }
        projetSelectionne = projets.get(position);
        message.setText("");
        champMontant.setText("");

        // Projet pas encore validé (ou refusé) par l'administrateur ?
        if (projetSelectionne.getStatut() == StatutProjet.EN_ATTENTE
                || projetSelectionne.getStatut() == StatutProjet.REFUSE) {
            panneauDetails.setVisible(false);
            afficherErreur("Projet non disponible : il n'est pas validé.");
            return;
        }

        panneauDetails.setVisible(true);
        afficherDetails();

        if (ContributionService.objectifAtteint(projetSelectionne)) {
            bloquerSaisie(true);
            message.setStyle("-fx-text-fill: green;");
            message.setText("L'objectif de ce projet est atteint.");
        } else {
            bloquerSaisie(false);
        }
    }

    // Affiche l'objectif, le montant collecté et le montant restant
    private void afficherDetails() {
        labelNom.setText(projetSelectionne.getTitre());
        labelObjectif.setText("Objectif : " + projetSelectionne.getMontantSouhaite() + " DT");
        labelCollecte.setText("Collecté : " + projetSelectionne.getMontantCollecte() + " DT");
        labelRestant.setText("Restant : " + ContributionService.montantRestant(projetSelectionne) + " DT");
        barreProgression.setProgress(ContributionService.tauxFinancement(projetSelectionne));
    }

    // Appelée quand on clique sur "Contribuer"
    @FXML
    private void contribuer() {
        Utilisateur utilisateur = UtilisateurService.getUtilisateurConnecte();
        if (utilisateur == null || !utilisateur.getRole().equals("Donateur")) {
            afficherErreur("Seul un donateur connecté peut contribuer.");
            return;
        }

        double montant;
        try {
            montant = Double.parseDouble(champMontant.getText().replace(",", "."));
        } catch (NumberFormatException e) {
            afficherErreur("Veuillez saisir un montant valide.");
            return;
        }

        String resultat = ContributionService.contribuer((Donateur) utilisateur, projetSelectionne, montant);

        if (resultat.equals("OK")) {
            message.setStyle("-fx-text-fill: green;");
            message.setText("Merci pour votre contribution de " + montant + " DT !");
            champMontant.setText("");
            afficherDetails();
            if (ContributionService.objectifAtteint(projetSelectionne)) {
                bloquerSaisie(true);
            }
        } else {
            afficherErreur(resultat);
        }
    }

    private void bloquerSaisie(boolean bloque) {
        boutonContribuer.setDisable(bloque);
        champMontant.setDisable(bloque);
    }

    @FXML
    private void allerSuivi() throws IOException {
        Main.afficher("suivi.fxml");
    }

    @FXML
    private void retourAccueil() throws IOException {
        Main.afficher("accueil.fxml");
    }

    private void afficherErreur(String texte) {
        message.setStyle("-fx-text-fill: red;");
        message.setText(texte);
    }
}