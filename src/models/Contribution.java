package models;

import java.time.LocalDateTime;

public class Contribution {
    private static int compteur = 0;

    private int id;
    private double montant;
    private LocalDateTime date;
    private Donateur donateur;
    private Projet projet;

    public Contribution(double montant, Donateur donateur, Projet projet) {
        compteur++;
        this.id = compteur;
        this.montant = montant;
        this.date = LocalDateTime.now();
        this.donateur = donateur;
        this.projet = projet;
    }

    public int getId() {
        return id;
    }

    public double getMontant() {
        return montant;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Donateur getDonateur() {
        return donateur;
    }

    public Projet getProjet() {
        return projet;
    }
}