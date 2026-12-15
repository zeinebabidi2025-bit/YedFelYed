package view;

import java.io.IOException;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import models.Administrateur;
import models.Projet;
import models.Utilisateur;
import services.AdminService;
import services.NotificationService;
import services.ProjetService;
import services.UtilisateurService;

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
	  colTitre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitre()));
	  colCategorie.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategorie()));
	  colPorteur.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPorteur().toString()));
	  colMontant.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMontantSouhaite() + " DT"));
	
	  Utilisateur u = UtilisateurService.getUtilisateurConnecte();
	  if (!(u instanceof Administrateur)) {
	   afficher("Accès réservé à l'administrateur.", false);
	   return;
	  }
	  adminservice = new AdminService((Administrateur) u, new ProjetService(),
	    NotificationService.getInstance());
	  actualiser();
	 }
	
	 private void actualiser() {
	  projets.setItems(FXCollections.observableArrayList(adminservice.getProjetsEnAttente()));
	 }
	
	 @FXML
	 private void accepter() {
	  Projet p = projetChoisi();
	  if (p == null) { //// si aucun projet n a ete selectionne
	   return;
	  }
	  if (adminservice.valider(p)) { // valider le projet
	   afficher("Projet « " + p.getTitre() + " » validé. Le porteur est notifié.", true);
	  } else {
	   afficher("Ce projet n'est plus en attente.", false);
	  }
	  actualiser();
	 }
	
	 @FXML
	 private void refuser() {
	  Projet p = projetChoisi();
	  if (p == null) {
	   return;
	  }
	  if (adminservice.refuser(p, raison.getText())) {
	   afficher("Projet « " + p.getTitre() + " » refusé. Le porteur est notifié.", true);
	  } else {
	   afficher("Ce projet n'est plus en attente.", false);
	  }
	  raison.clear();
	  actualiser();
	 }
	
	 private Projet projetChoisi() {
	  if (adminservice == null) {
	   afficher("Accès réservé à l'administrateur.", false);
	   return null;
	  }
	  Projet p = projets.getSelectionModel().getSelectedItem();
	  if (p == null) {
	   afficher("Veuillez sélectionner un projet.", false);
	  }
	  return p;
	 }
	
	 @FXML
	 private void retourAccueil() throws IOException {
	  Main.afficher("accueil.fxml");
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