package view;

import java.io.IOException;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import models.Contribution;
import models.Donateur;
import models.Projet;
import models.Utilisateur;
import services.ContributionService;
import services.UtilisateurService;

public class SuiviController {

    @FXML
    private ListView<String> listeContributions;
    @FXML
    private ListView<String> listeProjets;
    @FXML
    private Label labelTotal;

    @FXML
    private void initialize() {
        Utilisateur utilisateur = UtilisateurService.getUtilisateurConnecte();
        if (utilisateur == null || !utilisateur.getRole().equals("Donateur")) {
            labelTotal.setText("Connectez-vous en tant que donateur pour voir votre suivi.");
            return;
        }
        Donateur donateur = (Donateur) utilisateur;

        // Historique des contributions
        ArrayList<Contribution> historique = ContributionService.historique(donateur);
        ArrayList<Projet> projetsSoutenus = new ArrayList<>();

        for (Contribution c : historique) {
            listeContributions.getItems().add(c.getProjet().getTitre() + " : " + c.getMontant()
                    + " DT (" + c.getDate().toLocalDate() + ")");
            if (!projetsSoutenus.contains(c.getProjet())) {
                projetsSoutenus.add(c.getProjet());
            }
        }

        labelTotal.setText("Total donné : " + ContributionService.totalDonne(donateur) + " DT");

        // Évolution de la collecte des projets soutenus
        for (Projet p : projetsSoutenus) {
            String etat = p.getMontantCollecte() + " / " + p.getMontantSouhaite() + " DT";
            if (ContributionService.objectifAtteint(p)) {
                etat = etat + " (objectif atteint)";
            }
            listeProjets.getItems().add(p.getTitre() + " : " + etat);
        }
    }

    @FXML
    private void allerContribuer() throws IOException {
        Main.afficher("contribution.fxml");
    }

    @FXML
    private void retourAccueil() throws IOException {
        Main.afficher("accueil.fxml");
    }
}