package view;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import models.PorteurProjet;
import models.Projet;
import services.ProjetService;

public class CreationProjetController {
	
	
	@FXML private TextField titre;
	@FXML private TextArea description;
	@FXML private ComboBox<String> categorie;
	@FXML private TextField montant;
	@FXML private Label porteurlabel;
	@FXML private Label message;
	
	private PorteurProjet porteur; //l utilisateur connecte
	private ProjetService projetservice; //service qui permet de gerer les projets
	
	
	
	 @FXML
	    private void initialize() {
		    categorie.getItems().addAll("sociale","environnementale","economique"); //choisir les categories dans combobox
		    categorie.setValue("sociale"); //sociale catego par default
	    }
	 public void initialiserPorteur(PorteurProjet porteur, ProjetService projetService) {
	        this.porteur = porteur; 
	        this.projetservice = projetService;
	        porteurlabel.setText(porteur.getPrenom()+ " " +porteur.getNom());
	        // afficher nom et prenom du porteur
	    }
	 
	 
	 @FXML
	 private void submit() {
		 
		   

	        double m;
	        message.setStyle("-fx-text-fill: #c0392b;");   // couleur rouge par defaut (erreur)
	        
	        try {
	            m = Double.parseDouble(montant.getText().trim().replace(',','.')); // transformer le text en un nombre decimal
	        } 
	        catch (NumberFormatException e) {
	        	message.setText("Le montant doit être un nombre valide");
	            return;
	        }

	        
	        
	        try {
	        	// creer un projet 
	        	
	            Projet p = porteur.creerProjet(titre.getText(),description.getText(),
	                    m,categorie.getValue());
	            
	            projetservice.ajouterProjet(p); //// ajouter a la liste des projets

	            message.setStyle("-fx-text-fill: #27ae60;");   // color vert (succes)
	            message.setText("Projet soumis : en attente de validation.");
	            viderFormulaire();
	            
	            
	        } catch (IllegalArgumentException e) {
	        	message.setText(e.getMessage());   
	        }
	    }
	 
	 private void viderFormulaire() {
	        titre.clear();
	        description.clear();
	        montant.clear();
	        categorie.setValue("sociale");
	    }
	

}
