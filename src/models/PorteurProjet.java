package models;
import java.util.ArrayList;
import java.util.List;

public class PorteurProjet extends Utilisateur   {
	
	private String telephone;
    private List <Projet> projets;
	
    //constructeur
    public PorteurProjet(String nom, String prenom, String email, String motDePasse, String telephone) {
		super(nom, prenom, email, motDePasse);
		this.telephone = telephone;
		this.projets = new ArrayList<>();
	}
    
    
    public String getRole()
    {
    	return "porteur";
    }
    
    // creer un nv projet
    public Project creerProjet(String titre , String description, double montant , String categorie )
    {
    	if (titre == null || titre.isBlank() )
    	{
    		throw new IllegalArgumentException("Le titre est obligatoire");
    	}
    	if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("La description est obligatoire");
        }
    	
    	if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être supérieur à 0");
        }
    	Projet p;
    	switch (categorie.toLowerCase()){
	    	case "sociale":
	            p = new ProjetSocial(titre, description, montant, this, "", 0);
	            break;
	        case "environnementale":
	            p = new ProjetEnvironnemental(titre, description, montant, this,
	                    "", 0, "", 0);
	            break;
	        case "economique":
	            p = new ProjetEconomique(titre, description, montant, this,
	                    "", 0, "", 0);
	            break;
	        default:
	            throw new IllegalArgumentException("Catégorie inconnue : " + categorie);
    	}
    	projets.add(p);
        return p;
    		
    }
    
    //projet modifiable ssi il ets non valide et sans contribution
    public boolean peutEtreModifie(Projet p) {
        return projets.contains(p)
                && (p.getStatut() == StatutProjet.EN_ATTENTE
                    || p.getStatut() == StatutProjet.REFUSE)
                && p.getContributions().isEmpty();
    }
    
    public void modifierProjet(Projet p, String titre, String description, double montant) {
        if (!peutEtreModifie(p)) {
            throw new IllegalStateException("Ce projet ne peut plus être modifié.");
        }
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être supérieur à 0.");
        }
        p.setTitre(titre);
        p.setDescription(description);
        p.setMontantSouhaite(montant);
    }
    
    public void supprimerProjet(Projet p) {
        if (!peutEtreModifie(p)) {
            throw new IllegalStateException("Ce projet ne peut plus être supprimé.");
        }
        projets.remove(p);
    }
    
    //getters
	public String getTelephone() {
		return telephone;
	}


	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}


	public List<Projet> getProjets() {
		return new ArrayList<>(projets); // return une copier la liste des projets du porteur 
										//pour securiser la liste originale
	}
	
	
	



   
    
    
    

	
	
	

}
