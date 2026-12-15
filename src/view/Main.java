package view;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.Administrateur;
import models.Donateur;
import models.PorteurProjet;
import models.Projet;
import services.ContributionService;
import services.ProjetService;
import services.UtilisateurService;

public class Main extends Application {

    private static Stage fenetre;

    @Override
    public void start(Stage stage) throws Exception {
        fenetre = stage;
        chargerDonneesDeTest();

        Parent root = FXMLLoader.load(Main.class.getResource("connexion.fxml"));
        stage.setTitle("YedFelYed");
        stage.setScene(new Scene(root, 900, 600));
        stage.show();
    }

    private void chargerDonneesDeTest() {
        ProjetService projetService = new ProjetService();

        Donateur donateur = new Donateur("Ben foulen", "foulen", "foulen@mail.com", "1234");
        PorteurProjet porteur = new PorteurProjet("Ben foulen", "porteur", "porteur@mail.com", "1234", "20123456");
        Administrateur admin = new Administrateur("Admin", "admin", "admin@mail.com", "1234");

        UtilisateurService.inscrire(donateur);
        UtilisateurService.inscrire(porteur);
        UtilisateurService.inscrire(admin);

        Projet p1 = porteur.creerProjet("Jardin partagé du quartier", "Un jardin pour le quartier", 2000, "Social");
        Projet p2 = porteur.creerProjet("Atelier solidaire de couture", "Un atelier pour des femmes", 1000, "Social");
        Projet p3 = porteur.creerProjet("Cantine solidaire", "Repas pour les étudiants", 3000, "Social");
        Projet p4 = porteur.creerProjet("Collecte de plastique", "Recyclage dans le quartier", 1500, "Environnemental");

        projetService.ajouterProjet(p1);
        projetService.ajouterProjet(p2);
        projetService.ajouterProjet(p3);   // reste EN_ATTENTE
        projetService.ajouterProjet(p4);

        p1.valider();
        p2.valider();
        p4.valider();

        ContributionService.contribuer(donateur, p1, 500);
    }

    // Charge un écran et renvoie son contrôleur
    public static <T> T afficher(String fichier) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(fichier));
        Parent root = loader.load();
        fenetre.getScene().setRoot(root);
        return loader.getController();
    }

    public static void afficherVue(Parent root) {
        fenetre.getScene().setRoot(root);
    }

    public static void main(String[] args) {
        launch(args);
    }
}