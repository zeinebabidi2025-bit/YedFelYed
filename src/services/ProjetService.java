package services;

import java.util.ArrayList;
import java.util.List;

import models.PorteurProjet;
import models.Projet;
import models.StatutProjet;

// Source UNIQUE de tous les projets
public class ProjetService {

    private static List<Projet> projets = new ArrayList<>();

    public void ajouterProjet(Projet projet) {
        if (projet != null && !projets.contains(projet)) {
            projets.add(projet);
        }
    }

    public List<Projet> getTousLesProjets() {
        return new ArrayList<>(projets);
    }

    public List<Projet> getProjetsValides() {
        List<Projet> resultat = new ArrayList<>();
        for (Projet p : projets) {
            if (p.getStatut() == StatutProjet.VALIDE || p.getStatut() == StatutProjet.FINANCE) {
                resultat.add(p);
            }
        }
        return resultat;
    }

    public List<Projet> getProjetsValidesParCategorie(String categorie) {
        if (categorie == null || categorie.equals("Toutes")) {
            return getProjetsValides();
        }
        List<Projet> resultat = new ArrayList<>();
        for (Projet p : getProjetsValides()) {
            if (p.getCategorie().equals(categorie)) {
                resultat.add(p);
            }
        }
        return resultat;
    }

    public List<Projet> getProjetsEnAttente() {
        List<Projet> resultat = new ArrayList<>();
        for (Projet p : projets) {
            if (p.getStatut() == StatutProjet.EN_ATTENTE) {
                resultat.add(p);
            }
        }
        return resultat;
    }

    public List<Projet> getProjetsDuPorteur(PorteurProjet porteur) {
        List<Projet> resultat = new ArrayList<>();
        for (Projet p : projets) {
            if (p.getPorteur() == porteur) {
                resultat.add(p);
            }
        }
        return resultat;
    }

    public boolean supprimerProjet(Projet projet) {
        if (projet != null && projet.estModifiable()) {
            return projets.remove(projet);
        }
        return false;
    }

    public boolean modifierProjet(Projet projet, String titre, String description, double montant) {
        if (projet == null || !projet.estModifiable()) {
            return false;
        }
        projet.setTitre(titre);
        projet.setDescription(description);
        projet.setMontantSouhaite(montant);
        projet.remettreEnAttente();
        return true;
    }
}