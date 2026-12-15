package services;

import java.util.List;

import models.Administrateur;
import models.Projet;
import models.StatutProjet;

public class AdminService { //adminservice gere les operations de l administrateur

	 private Administrateur admin;
	 private ProjetService projetService;
	 private NotificationService notificationService;
	 
	//constructeur
	 public AdminService(Administrateur admin, ProjetService projetService,
	   NotificationService notificationService) {
	  this.admin = admin;
	  this.projetService = projetService;
	  this.notificationService = notificationService;
	 }
	
	 public List<Projet> getProjetsEnAttente() {
	  return admin.getProjetsEnAttente(projetService.getTousLesProjets());
	 }
	
	//valide le projet choisi par l administrateur et notifie le porteur de la validation
	 public boolean valider(Projet p) {
	  if (p == null || p.getStatut() != StatutProjet.EN_ATTENTE) {
	   return false;
	  }
	  admin.traiter(p, true);
	  notificationService.notifierValidation(p.getPorteur(), p);
	  return true;
	 }
	
	//refuse le projet
	 public boolean refuser(Projet p, String raison) {
	  if (p == null || p.getStatut() != StatutProjet.EN_ATTENTE) {
	   return false;
	  }
	  admin.traiter(p, false);
	  notificationService.notifierRefus(p.getPorteur(), p, raison); // notifie le porteur
	  return true;
 }
    

	

}
