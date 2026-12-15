package view;

import java.util.ArrayList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import models.Projet;

public class CategoriesController {

    private VBox vue;                              
    private ComboBox<String> filtre;               
    private ListView<String> liste;                
    private Label detail;                          
    private ArrayList<Projet> projets;             
    private ArrayList<Projet> affiches;            

    public CategoriesController() {
        projets = new ArrayList<>();
        affiches = new ArrayList<>();

        filtre = new ComboBox<>();
        filtre.getItems().add("Toutes");           
        filtre.setValue("Toutes");                 

        liste = new ListView<>();
        detail = new Label("Sélectionnez un projet");

        
        vue = new VBox(10, new Label("Projets par catégorie"), filtre, liste, detail);

        
        filtre.setOnAction(e -> actualiser());

       
        liste.getSelectionModel().selectedIndexProperty().addListener((obs, ancien, nouveau) -> {
            int i = nouveau.intValue();
            if (i >= 0 && i < affiches.size()) {
                Projet p = affiches.get(i);
                detail.setText(p.getTitre()
                        + "\nCatégorie : " + p.getCategorie()
                        + "\nImpact : " + p.getImpact()
                        + "\nObjectif : " + p.getMontantSouhaite() + " DT");
            }
        });
    }

    public VBox getVue() { return vue; }           // Main place ce VBox dans sa fenêtre

    // Reçoit les projets à afficher et prépare le menu de catégories
    public void setProjets(ArrayList<Projet> projets) {
        this.projets = projets;
        filtre.getItems().clear();
        filtre.getItems().add("Toutes");
        for (Projet p : projets) {
            if (!filtre.getItems().contains(p.getCategorie())) {   // une seule fois chaque catégorie
                filtre.getItems().add(p.getCategorie());
            }
        }
        filtre.setValue("Toutes");
        actualiser();
    }

    // Reconstruit la liste selon la catégorie choisie
    private void actualiser() {
        String choix = filtre.getValue();
        if (choix == null) {                       // pendant la mise à jour du menu
            return;
        }
        affiches.clear();
        liste.getItems().clear();
        for (Projet p : projets) {
            if (choix.equals("Toutes") || p.getCategorie().equals(choix)) {
                affiches.add(p);
                liste.getItems().add(p.getTitre() + " (" + p.getCategorie() + ")");
            }
        }
        detail.setText("Sélectionnez un projet");
    }
}
