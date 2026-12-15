package view;

import java.io.IOException;
import java.util.ArrayList;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.Donateur;
import models.PorteurProjet;
import models.Projet;
import models.ProjetSocial;
import services.UtilisateurService;

public class Main extends Application{

    // la fenetre, pour changer d'écran depuis les autres classes
    private static Stage fenetre;

    // projets de test
    private static ArrayList<Projet> projets = new ArrayList<>();

    @Override
    public void start(Stage stage) throws Exception {
        fenetre = stage; // AJOUT

        // Compte de test
        UtilisateurService.inscrire(new Donateur("Ben foulen", "foulen", "foulen@mail.com", "1234"));

        
        PorteurProjet porteur = new PorteurProjet("Ben foulen", "porteur", "porteur@mail.com", "1234", "20123456");

        Projet p1 = new ProjetSocial("Jardin partagé du quartier", "Un jardin pour le quartier", 2000, porteur, "Familles du quartier", 120);
        p1.valider();
        p1.ajouterContribution(500);
        projets.add(p1);

        Projet p2 = new ProjetSocial("Atelier solidaire de couture", "Un atelier pour des femmes", 1000, porteur, "Femmes au foyer", 40);
        p2.valider();
        projets.add(p2);

        // Ce projet reste EN_ATTENTE (non validé)
        Projet p3 = new ProjetSocial("Cantine solidaire", "Repas pour les étudiants", 3000, porteur, "Étudiants", 200);
        projets.add(p3);

        // POUR TESTER MES ÉCRANS : enlever les // des 2 lignes suivantes
        // UtilisateurService.connecter("foulen@mail.com", "1234");
        // Parent root = FXMLLoader.load(getClass().getResource("contribution.fxml"));

        Parent root = FXMLLoader.load(getClass().getResource("connexion.fxml"));
        stage.setTitle("YedFelYed");
        stage.setScene(new Scene(root));
        stage.show();
    }

    
    public static void afficher(String fichier) throws IOException {
        Parent root = FXMLLoader.load(Main.class.getResource(fichier));
        fenetre.getScene().setRoot(root);
    }

    
    public static ArrayList<Projet> getProjets() {
        return projets;
    }

    public static void main(String[] args) {
        launch(args);
    }
}