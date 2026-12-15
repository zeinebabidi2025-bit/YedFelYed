package view;

import java.io.IOException;
import java.util.ArrayList;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.Donateur;
import models.Projet;
import models.ProjetSocial;
import models.StatutProjet;
import services.UtilisateurService;

public class Main extends Application{

    // AJOUT : la fenêtre, pour changer d'écran depuis les autres classes
    private static Stage fenetre;

    // AJOUT : projets de test
    private static ArrayList<Projet> projets = new ArrayList<>();

    @Override
    public void start(Stage stage) throws Exception {
        fenetre = stage; // AJOUT

        // Compte de test
        UtilisateurService.inscrire(new Donateur("Ben foulen", "foulen", "foulen@mail.com", "1234"));

        // AJOUT : projets de test
        projets.add(new ProjetSocial("Jardin partagé du quartier", 2000, 500, StatutProjet.VALIDE, "Familles du quartier", 120));
        projets.add(new ProjetSocial("Atelier solidaire de couture", 1000, 0, StatutProjet.VALIDE, "Femmes au foyer", 40));
        projets.add(new ProjetSocial("Cantine solidaire", 3000, 0, StatutProjet.EN_ATTENTE, "Étudiants", 200));

        // POUR TESTER MES ÉCRANS : enlever les // des 2 lignes suivantes
        // UtilisateurService.connecter("foulen@mail.com", "1234");
        // Parent root = FXMLLoader.load(getClass().getResource("contribution.fxml"));

        Parent root = FXMLLoader.load(getClass().getResource("connexion.fxml"));
        stage.setTitle("YedFelYed");
        stage.setScene(new Scene(root));
        stage.show();
    }

    // AJOUT : changer d'écran dans la même fenêtre
    public static void afficher(String fichier) throws IOException {
        Parent root = FXMLLoader.load(Main.class.getResource(fichier));
        fenetre.getScene().setRoot(root);
    }

    // AJOUT
    public static ArrayList<Projet> getProjets() {
        return projets;
    }

    public static void main(String[] args) {
        launch(args);
    }
}