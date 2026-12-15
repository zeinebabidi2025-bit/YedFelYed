package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;


import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import models.Projet;
import services.AdminService;

public class AdministrationController {
	
	@FXML private TableView<Projet> projets; //tableau contient les projets.
    @FXML private TableColumn<Projet, String> colTitre;
    @FXML private TableColumn<Projet, String> colCategorie;
    @FXML private TableColumn<Projet, String> colPorteur;
    @FXML private TableColumn<Projet, String> colMontant;

    @FXML private TextField raison; //raison de refus
    
    @FXML private Label message; 
    
    private AdminService adminservice;
    
    @FXML
    private void initialize() { //quelle information afficher dans chaque colonne.
    	
        colTitre.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getTitre()));
        colCategorie.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getCategorie()));   
        colPorteur.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getPorteur().toString()));
        colMontant.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getMontantSouhaite() + " DT"));
    }
    
    public void initialiser(AdminService adminService) {
    	
        this.adminservice = adminService;
        actualiser(); //afficher les projets on attente
    }
    
    private void actualiser() {

        projets.setItems(FXCollections.observableArrayList(adminservice.getProjetsEnAttente()) );
    }
    
    
    @FXML
    private void accepter() {
        Projet p = projets.getSelectionModel().getSelectedItem();
        
        if (p == null) { // si aucun projet n a ete selectionne
        	
            afficher("Veuillez sélectionner un projet.", false);
            return;
        }
        adminservice.valider(p); // valider le projet 
        
        afficher("Projet « " + p.getTitre() + " » validé. Le porteur est notifié.", true);
        actualiser();
    }
    
    @FXML
    private void refuser() {
        Projet p = projets.getSelectionModel().getSelectedItem();
        if (p == null) {
            afficher("Veuillez sélectionner un projet.", false);
            return;
        }
        adminservice.refuser(p, raison.getText()); // refuser le projet
        afficher("Projet « " + p.getTitre() + " » refusé. Le porteur est notifié.", true);
        raison.clear();
        actualiser();
    }

    //afficher un message en vert ou en rouge
    private void afficher(String texte, boolean succes) {
    	 if (succes) {
    	        message.setStyle("-fx-text-fill: green;");
    	    } else {
    	        message.setStyle("-fx-text-fill: red;");
    	    }        
    	 message.setText(texte);
    }

}
