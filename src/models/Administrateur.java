package models;
import java.util.ArrayList;
import java.util.List;

public class Administrateur extends Utilisateur {

	
	// constructeur
	public Administrateur(String nom, String prenom, String email, String motDePasse) {
		super(nom, prenom, email, motDePasse);
	}
	
	public String getRole()
	{
		return "admin";
	}
	
	//  les projets qui attendent une decision
	public List<Projet> getProjetsEnAttente(List<Projet> tous) {
        List<Projet> attente = new ArrayList<>();
        for (Projet p : tous) {
            if (p.getStatut() == StatutProjet.EN_ATTENTE) {
                attente.add(p);
            }
        }
        return attente;
    }
	
	// accepte ou refuse sauf que 
	public void traiter(Validable v, boolean accepte) {  // v  objet qui doit implémenter l’interface Validable
        if (accepte) {
            v.valider();
        } else {
            v.refuser();
        }
    }
	
	
}
	
	


