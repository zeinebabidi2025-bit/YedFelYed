package models;

import java.util.ArrayList;
import java.util.List;

public class PorteurProjet extends Utilisateur {
	private static final String NON_PRECISE = "Non précisé";

	 private String telephone;
	 private List<Projet> projets;
	
	 //constructeur
	
	 public PorteurProjet(String nom, String prenom, String email, String motDePasse, String telephone) {
	  super(nom, prenom, email, motDePasse);
	  this.telephone = telephone;
	  this.projets = new ArrayList<>();
	 }
	
	
	 public String getRole() {
	  return "Porteur de projet";
	 }
	 
	 
	// creer un nv projet
	 public Projet creerProjet(String titre, String description, double montant, String categorie) {
	  if (titre == null || titre.isBlank()) {
	   throw new IllegalArgumentException("Le titre est obligatoire.");
	  }
	  if (description == null || description.isBlank()) {
	   throw new IllegalArgumentException("La description est obligatoire.");
	  }
	  if (montant <= 0) {
	   throw new IllegalArgumentException("Le montant doit être supérieur à 0.");
	  }
	  if (categorie == null) {
	   throw new IllegalArgumentException("La catégorie est obligatoire.");
	  }
	
	  Projet p;
	  switch (categorie.toLowerCase()) {
	   case "social":
	   case "sociale":
	    p = new ProjetSocial(titre, description, montant, this, NON_PRECISE, 0);
	    break;
	   case "environnemental":
	   case "environnementale":
	    p = new ProjetEnvironnemental(titre, description, montant, this,
	      NON_PRECISE, 0, NON_PRECISE, 0);
	    break;
	   case "economique":
	   case "économique":
	    p = new ProjetEconomique(titre, description, montant, this,
	      NON_PRECISE, 0, NON_PRECISE, 0);
	    break;
	   default:
	    throw new IllegalArgumentException("Catégorie inconnue : " + categorie);
	  }
	  projets.add(p);
	  return p;
	 }
	 
	//projet modifiable ssi il ets non valide et sans contribution
	 public boolean peutEtreModifie(Projet p) {
	  return projets.contains(p) && p.estModifiable();
	 }
	
	 public void modifierProjet(Projet p, String titre, String description, double montant) {
	  if (!peutEtreModifie(p)) {
	   throw new IllegalStateException("Ce projet ne peut plus être modifié.");
	  }
	  p.setTitre(titre);
	  p.setDescription(description);
	  p.setMontantSouhaite(montant);
	  p.remettreEnAttente();
	 }
	
	 public void supprimerProjet(Projet p) {
	  if (!peutEtreModifie(p)) {
	   throw new IllegalStateException("Ce projet ne peut plus être supprimé.");
	  }
	  projets.remove(p);
	 }
	 
	
	 public String getTelephone() { return telephone; }
	
	 public void setTelephone(String telephone) { this.telephone = telephone; }
	
	 public List<Projet> getProjets() {
	  return new ArrayList<>(projets);
	 }
	
	
		public void setTelephone(String telephone) {
			this.telephone = telephone;
		}
	
	
		public List<Projet> getProjets() {
			return new ArrayList<>(projets); // return une copier la liste des projets du porteur 
											//pour securiser la liste originale
	}
	
	
	



   
    
    
    

	
	
	

}
