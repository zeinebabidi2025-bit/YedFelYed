package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import models.Utilisateur;
import services.UtilisateurService;

import java.io.IOException;

public class ConnexionController {

    @FXML private TextField champEmail;
    @FXML private PasswordField champMotDePasse;
    @FXML private Label message;

    @FXML
    private void seConnecter() throws IOException {
        String email = champEmail.getText().trim();
        String motDePasse = champMotDePasse.getText();

        if (email.isEmpty() || motDePasse.isEmpty()) {
            message.setText("Veuillez remplir tous les champs.");
            return;
        }

        Utilisateur utilisateur = UtilisateurService.connecter(email, motDePasse);

        if (utilisateur == null) {
            message.setText("Email ou mot de passe incorrect.");
        } else {
            Main.afficher("accueil.fxml");
        }
    }

    @FXML
    private void allerInscription() throws IOException {
        Main.afficher("inscription.fxml");
    }
}