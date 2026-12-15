package view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import models.Utilisateur;
import services.UtilisateurService;

import java.io.IOException;

public class AccueilController {
    @FXML
    private Label labelBienvenue;
    @FXML
    private void initialize() {
        Utilisateur utilisateur = UtilisateurService.getUtilisateurConnecte();

        if (utilisateur != null) {
            labelBienvenue.setText("Bonjour " + utilisateur.getPrenom()
                    + " (" + utilisateur.getRole() + ")");
        }
    }
    // Déconnexion
    @FXML
    private void seDeconnecter() throws IOException {
        UtilisateurService.deconnecter();

        Parent root = FXMLLoader.load(getClass().getResource("connexion.fxml"));
        Stage stage = (Stage) labelBienvenue.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
    @FXML
    private void allerContribution() throws IOException {
        Main.afficher("contribution.fxml");
    }

    @FXML
    private void allerSuivi() throws IOException {
        Main.afficher("suivi.fxml");
    }


}
