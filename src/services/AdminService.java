package services;

import java.util.List;
import models.Administrateur;
import models.Projet;



public class AdminService { //  adminservice gere les operations de l administrateur
	private Administrateur admin;
    private ProjetService projetService;
    private NotificationService notificationService;
	
    
    //constructeur 
    public AdminService(Administrateur admin, ProjetService projetService, NotificationService notificationService) {
		super();
		this.admin = admin;
		this.projetService = projetService;
		this.notificationService = notificationService;
	}
    
    
    
    public List<Projet> getProjetsEnAttente() {
        return admin.getProjetsEnAttente(projetService.getTousLesProjets());
    }
    
    
    //valide le projet choisi par l administrateur et notifie le porteur de la validation
    public void valider(Projet p) {
        admin.traiter(p, true);
        notificationService.notifier(p.getPorteur(),
                "Votre projet ' " + p.getTitre() + " ' a été validé.");
    }
    
    //refuse le projet
    public void refuser(Projet p, String raison ) { 
        admin.traiter(p, false);
        String message = "Votre projet ' " + p.getTitre() + " ' a été refusé.";
        if (raison != null && !raison.isBlank()) {  // ajoute le motif du refus si il existe
            message += " Motif : " + raison;
        }
        notificationService.notifier(p.getPorteur(), message); // notifie le porteur
    }
    

	

}
