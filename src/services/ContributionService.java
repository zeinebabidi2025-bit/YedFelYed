package services;

import java.util.ArrayList;
import models.Contribution;
import models.Donateur;
import models.Projet;
import models.StatutProjet;

public class ContributionService {

    private static ArrayList<Contribution> contributions = new ArrayList<>();

    // Enregistre une contribution.
    // Renvoie "OK" si tout s'est bien passé, sinon le message d'erreur.
    public static String contribuer(Donateur donateur, Projet projet, double montant) {
        if (objectifAtteint(projet)) {
            return "L'objectif de ce projet est déjà atteint.";
        }
        if (projet.getStatut() != StatutProjet.VALIDE) {
            return "Projet non disponible : il n'est pas validé.";
        }
        if (montant <= 0) {
            return "Le montant doit être supérieur à 0.";
        }

        Contribution c = new Contribution(montant, donateur, projet);
        contributions.add(c);
        projet.getContributions().add(c);
        projet.ajouterContribution(montant);
        return "OK";
    }

    // Contributions d'un donateur
    public static ArrayList<Contribution> historique(Donateur donateur) {
        ArrayList<Contribution> resultat = new ArrayList<>();
        for (Contribution c : contributions) {
            if (c.getDonateur() == donateur) {
                resultat.add(c);
            }
        }
        return resultat;
    }

    // Total donné par un donateur
    public static double totalDonne(Donateur donateur) {
        double total = 0;
        for (Contribution c : historique(donateur)) {
            total = total + c.getMontant();
        }
        return total;
    }

    // L'objectif est-il atteint ?
    public static boolean objectifAtteint(Projet projet) {
        return projet.getStatut() == StatutProjet.FINANCE
                || projet.getMontantCollecte() >= projet.getMontantSouhaite();
    }

    // Montant qui reste à collecter
    public static double montantRestant(Projet projet) {
        if (objectifAtteint(projet)) {
            return 0;
        }
        return projet.getMontantSouhaite() - projet.getMontantCollecte();
    }

    // Taux de financement entre 0 et 1 (pour la barre de progression)
    public static double tauxFinancement(Projet projet) {
        if (objectifAtteint(projet)) {
            return 1;
        }
        return projet.getMontantCollecte() / projet.getMontantSouhaite();
    }
}