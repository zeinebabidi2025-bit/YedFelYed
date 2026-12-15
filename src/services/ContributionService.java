package services;

import java.util.ArrayList;

import models.Contribution;
import models.Donateur;
import models.Projet;
import models.StatutProjet;

public class ContributionService {

    private static ArrayList<Contribution> contributions = new ArrayList<>();

    public static String contribuer(Donateur donateur, Projet projet, double montant) {
        if (donateur == null || projet == null) {
            return "Donateur ou projet manquant.";
        }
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
        if (!projet.enregistrerContribution(c)) {
            return "La contribution n'a pas pu être enregistrée.";
        }
        contributions.add(c);

        NotificationService notif = NotificationService.getInstance();
        notif.notifierContribution(projet.getPorteur(), projet, montant);
        if (projet.getStatut() == StatutProjet.FINANCE) {
            notif.notifierObjectifAtteint(projet.getPorteur(), projet);
        }
        return "OK";
    }

    public static ArrayList<Contribution> historique(Donateur donateur) {
        ArrayList<Contribution> resultat = new ArrayList<>();
        for (Contribution c : contributions) {
            if (c.getDonateur() == donateur) {
                resultat.add(c);
            }
        }
        return resultat;
    }

    public static double totalDonne(Donateur donateur) {
        double total = 0;
        for (Contribution c : historique(donateur)) {
            total = total + c.getMontant();
        }
        return total;
    }

    public static boolean objectifAtteint(Projet projet) {
        return projet.getStatut() == StatutProjet.FINANCE
                || projet.getMontantCollecte() >= projet.getMontantSouhaite();
    }

    public static double montantRestant(Projet projet) {
        return projet.getMontantRestant();
    }

    public static double tauxFinancement(Projet projet) {
        return projet.getTauxFinancement();
    }
}