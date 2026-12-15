package view;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import models.PorteurProjet;
import models.Projet;
import models.Utilisateur;
import services.ProjetService;
import services.UtilisateurService;

public class CreationProjetController {

	 @FXML private TextField titre;
	 @FXML private TextArea description;
	 @FXML private ComboBox<String> categorie;
	 @FXML private TextField montant;
	 @FXML private Label porteurlabel;
	 @FXML private Label message;
	 @FXML private ListView<Projet> mesProjets;
	
	 private PorteurProjet porteur;  //l utilisateur connecte
	 private ProjetService projetservice = new ProjetService(); //service qui permet de gerer les projets

	
	 @FXML
	 private void initialize() {
	  categorie.getItems().addAll("Social", "Environnemental", "Economique");
	  categorie.setValue("Social"); //sociale catego par default
	
	  mesProjets.setCellFactory(param -> new ListCell<Projet>() {
	   @Override
	   protected void updateItem(Projet p, boolean empty) {
	    super.updateItem(p, empty);
	    setText(empty || p == null ? null
	      : p.getTitre() + " | " + p.getStatut() + " | "
	        + p.getMontantCollecte() + " / " + p.getMontantSouhaite() + " DT");
	   }
	  });
	  mesProjets.getSelectionModel().selectedItemProperty().addListener((obs, ancien, p) -> {
	   if (p != null) {
	    titre.setText(p.getTitre());
	    description.setText(p.getDescription());
	    montant.setText(String.valueOf(p.getMontantSouhaite()));
	    categorie.setValue(p.getCategorie());
	   }
	  });
	
	  Utilisateur u = UtilisateurService.getUtilisateurConnecte();
	  if (!(u instanceof PorteurProjet)) {
	   erreur("Accès réservé aux porteurs de projet.");
	   return;
	  }
	  porteur = (PorteurProjet) u;
	  porteurlabel.setText(porteur.getPrenom() + " " + porteur.getNom());
	  actualiserMesProjets();
	 }
	
	 @FXML
	 private void submit() {
	  if (porteur == null) {
	   erreur("Accès réservé aux porteurs de projet.");
	   return;
	  }
	  Double m = lireMontant();
	  if (m == null) {
	   return;
	  }
	  try {
	   Projet p = porteur.creerProjet(titre.getText(), description.getText(), m, categorie.getValue());
	   projetservice.ajouterProjet(p);
	   succes("Projet soumis : en attente de validation.");
	   viderFormulaire();
	   actualiserMesProjets();
	  } catch (IllegalArgumentException e) {
	   erreur(e.getMessage());
	  }
	 }
	
	 @FXML
	 private void modifier() {
	  Projet p = mesProjets.getSelectionModel().getSelectedItem();
	  if (p == null) {
	   erreur("Sélectionnez un de vos projets à modifier.");
	   return;
	  }
	  Double m = lireMontant();
	  if (m == null) {
	   return;
	  }
	  try {
	   porteur.modifierProjet(p, titre.getText(), description.getText(), m);
	   succes("Projet modifié : il est en attente de validation.");
	   viderFormulaire();
	   actualiserMesProjets();
	  } catch (IllegalArgumentException | IllegalStateException e) {
	   erreur(e.getMessage());
	  }
	 }
	
	 @FXML
	 private void supprimer() {
	  Projet p = mesProjets.getSelectionModel().getSelectedItem();
	  if (p == null) {
	   erreur("Sélectionnez un de vos projets à supprimer.");
	   return;
	  }
	  try {
	   porteur.supprimerProjet(p);
	   projetservice.supprimerProjet(p);
	   succes("Projet supprimé.");
	   viderFormulaire();
	   actualiserMesProjets();
	  } catch (IllegalStateException e) {
	   erreur(e.getMessage());
	  }
	 }
	
	 @FXML
	 private void retourAccueil() throws IOException {
	  Main.afficher("accueil.fxml");
	 }
	
	 private Double lireMontant() {
	  try {
	   return Double.parseDouble(montant.getText().trim().replace(',', '.'));
	  } catch (NumberFormatException e) {
	   erreur("Le montant doit être un nombre valide.");
	   return null;
	  }
	 }
	
	 private void actualiserMesProjets() {
	  mesProjets.setItems(FXCollections.observableArrayList(porteur.getProjets()));
	 }
	
	 private void viderFormulaire() {
	  titre.clear();
	  description.clear();
	  montant.clear();
	  categorie.setValue("Social");
	  mesProjets.getSelectionModel().clearSelection();
	 }
	
	 private void erreur(String texte) {
	  message.setStyle("-fx-text-fill: #c0392b;");
	  message.setText(texte);
	 }
	
	 private void succes(String texte) {
	  message.setStyle("-fx-text-fill: #27ae60;");
	  message.setText(texte);
	 }
}