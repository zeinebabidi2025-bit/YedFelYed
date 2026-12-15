package services;
import models.*;
import java.util.ArrayList;

public class NotificationService {
	private ArrayList<Notification> notifications;
	
	public NotificationService() {
		this.notifications = new ArrayList<>();
	}
	
	public Notification envoyer(Utilisateur destinataire, String message) {
		Notification n = new Notification(message, destinataire);
		notifications.add(n);
		return n;
	}
	
	 public ArrayList<Notification> getNotifications(Utilisateur u) {
	        ArrayList<Notification> resultat = new ArrayList<>();
	        for (Notification n : notifications) {
	            if (n.getDestinataire().getEmail().equals(u.getEmail())) {
	                resultat.add(n);
	            }
	        }
	        return resultat;
	    }

	    
	    public int nbNonLues(Utilisateur u) {
	        int compteur = 0;
	        for (Notification n : getNotifications(u)) {
	            if (!n.isLue()) {
	                compteur++;
	            }
	        }
	        return compteur;
	    }
	    
	    public void marquerToutesCommeLues(Utilisateur u) {
	        for (Notification n : getNotifications(u)) {  
	            n.marquerCommeLue();                       
	        }
	    }
	    
	    public void notifierValidation(Utilisateur porteur, Projet projet) {
	        envoyer(porteur, "Votre projet \"" + projet.getNom() + "\" a été validé.");
	    }

	    
	    public void notifierRefus(Utilisateur porteur, Projet projet) {
	        envoyer(porteur, "Votre projet \"" + projet.getNom() + "\" a été refusé.");
	    }

	    
	    public void notifierContribution(Utilisateur porteur, Projet projet, double montant) {
	        envoyer(porteur, "Nouvelle contribution de " + montant + " DT pour votre projet \""
	                + projet.getNom() + "\".");
	    }

	    
	    public void notifierObjectifAtteint(Utilisateur porteur, Projet projet) {
	        envoyer(porteur, "Félicitations : l'objectif de votre projet \""
	                + projet.getNom() + "\" est atteint !");
	    }
	    

}
