package view;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import models.Donateur;
import models.PorteurProjet;
import models.Utilisateur;
import services.UtilisateurService;

public class InscriptionController {

    @FXML private TextField champNom;
    @FXML private TextField champPrenom;
    @FXML private TextField champEmail;
    @FXML private PasswordField champMotDePasse;
    @FXML private PasswordField champConfirmation;
    @FXML private ComboBox<String> choixRole;
    @FXML private Label labelTelephone;
    @FXML private TextField champTelephone;
    @FXML private Label message;

    @FXML
    private void initialize() {
        choixRole.getItems().addAll("Donateur", "Porteur de projet");
        choixRole.setValue("Donateur");
        choixRole.setOnAction(e -> majChampTelephone());
        majChampTelephone();
    }

    private void majChampTelephone() {
        boolean porteur = "Porteur de projet".equals(choixRole.getValue());
        labelTelephone.setVisible(porteur);
        labelTelephone.setManaged(porteur);
        champTelephone.setVisible(porteur);
        champTelephone.setManaged(porteur);
    }

    @FXML
    private void sInscrire() {
        String nom = champNom.getText().trim();
        String prenom = champPrenom.getText().trim();
        String email = champEmail.getText().trim();
        String motDePasse = champMotDePasse.getText();
        String confirmation = champConfirmation.getText();
        String role = choixRole.getValue();

        if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || motDePasse.isEmpty()) {
            afficherErreur("Veuillez remplir tous les champs.");
            return;
        }
        if (!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            afficherErreur("L'adresse email n'est pas valide.");
            return;
        }
        if (motDePasse.length() < 4) {
            afficherErreur("Le mot de passe doit contenir au moins 4 caractères.");
            return;
        }
        if (!motDePasse.equals(confirmation)) {
            afficherErreur("Les mots de passe ne correspondent pas.");
            return;
        }

        Utilisateur nouveau;
        if ("Porteur de projet".equals(role)) {
            String tel = champTelephone.getText().trim();
            if (!tel.matches("\\d{8}")) {
                afficherErreur("Le téléphone doit contenir 8 chiffres.");
                return;
            }
            nouveau = new PorteurProjet(nom, prenom, email, motDePasse, tel);
        } else {
            nouveau = new Donateur(nom, prenom, email, motDePasse);
        }

        if (UtilisateurService.inscrire(nouveau)) {
            message.setStyle("-fx-text-fill: green;");
            message.setText("Compte " + nouveau.getRole() + " créé ! Vous pouvez vous connecter.");
        } else {
            afficherErreur("Cet email est déjà utilisé.");
        }
    }

    @FXML
    private void allerConnexion() throws IOException {
        Main.afficher("connexion.fxml");
    }

    private void afficherErreur(String texte) {
        message.setStyle("-fx-text-fill: red;");
        message.setText(texte);
    }
}