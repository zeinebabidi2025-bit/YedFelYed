package view;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import models.Administrateur;
import models.Donateur;
import models.PorteurProjet;
import models.Utilisateur;
import services.NotificationService;
import services.UtilisateurService;

public class AccueilController {

    @FXML private Label labelBienvenue;
    @FXML private Button boutonContribuer;
    @FXML private Button boutonSuivi;
    @FXML private Button boutonCreerProjet;
    @FXML private Button boutonAdministration;
    @FXML private Button boutonNotifications;

    @FXML
    private void initialize() {
        Utilisateur u = UtilisateurService.getUtilisateurConnecte();

        montrer(boutonContribuer, u instanceof Donateur);
        montrer(boutonSuivi, u instanceof Donateur);
        montrer(boutonCreerProjet, u instanceof PorteurProjet);
        montrer(boutonAdministration, u instanceof Administrateur);
        montrer(boutonNotifications, u != null);

        if (u != null) {
            labelBienvenue.setText("Bonjour " + u.getPrenom() + " (" + u.getRole() + ")");
            int nb = NotificationService.getInstance().nbNonLues(u);
            boutonNotifications.setText("Notifications (" + nb + ")");
        }
    }

    private void montrer(Button b, boolean visible) {
        b.setVisible(visible);
        b.setManaged(visible);
    }

    @FXML
    private void seDeconnecter() throws IOException {
        UtilisateurService.deconnecter();
        Main.afficher("connexion.fxml");
    }

    @FXML
    private void allerProjets() throws IOException {
        Main.afficher("listeProjets.fxml");
    }

    @FXML
    private void allerCategories() {
        Main.afficherVue(new CategoriesController().getVue());
    }

    @FXML
    private void allerContribution() throws IOException {
        Main.afficher("contribution.fxml");
    }

    @FXML
    private void allerSuivi() throws IOException {
        Main.afficher("suivi.fxml");
    }

    @FXML
    private void allerCreerProjet() throws IOException {
        Main.afficher("creationprojet.fxml");
    }

    @FXML
    private void allerAdministration() throws IOException {
        Main.afficher("administration.fxml");
    }

    @FXML
    private void allerNotifications() throws IOException {
        Main.afficher("notifications.fxml");
    }
}