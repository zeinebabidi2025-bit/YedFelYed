
package services;

import java.util.ArrayList;
import java.util.List;

import models.Projet;
import models.StatutProjet;

public class ProjetService {

	private static List<Projet> projets = new ArrayList<>();

    public void ajouterProjet(Projet projet) {
        if (projet != null) {
            projets.add(projet);
        }
    }

    public List<Projet> getTousLesProjets() {
        return projets;
    }

    public void supprimerProjet(Projet projet) {

        if (projet != null
                && projet.getStatut() == StatutProjet.EN_ATTENTE
                && projet.getContributions().isEmpty()) {

            projets.remove(projet);
        }
    }

    public void modifierProjet(Projet projet, Projet nouveauProjet) {

        if (projet != null && nouveauProjet != null
                && projet.getStatut() == StatutProjet.EN_ATTENTE
                && projet.getContributions().isEmpty()) {

            projet.setTitre(nouveauProjet.getTitre());
            projet.setDescription(nouveauProjet.getDescription());
            projet.setMontantSouhaite(nouveauProjet.getMontantSouhaite());
        }
    }
}
