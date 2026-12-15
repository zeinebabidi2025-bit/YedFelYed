package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Projet implements Validable, Contributable {

    private static int compteur = 0;

    private int id;
    private String titre;
    private String description;
    private double montantSouhaite;
    private double montantCollecte;
    private PorteurProjet porteur;
    private StatutProjet statut;
    private List<Contribution> contributions;

    public Projet(String titre, String description,
                  double montantSouhaite, PorteurProjet porteur) {
        this.id = ++compteur;
        setTitre(titre);
        setDescription(description);
        setMontantSouhaite(montantSouhaite);
        this.porteur = porteur;
        this.statut = StatutProjet.EN_ATTENTE;
        this.montantCollecte = 0;
        this.contributions = new ArrayList<>();
    }

    @Override
    public void valider() {
        if (statut == StatutProjet.EN_ATTENTE) {
            statut = StatutProjet.VALIDE;
        }
    }

    @Override
    public void refuser() {
        if (statut == StatutProjet.EN_ATTENTE) {
            statut = StatutProjet.REFUSE;
        }
    }

    @Override
    public void ajouterContribution(double montant) {
        if (montant <= 0 || statut != StatutProjet.VALIDE) {
            return;
        }
        montantCollecte += montant;
        if (montantCollecte >= montantSouhaite) {
            statut = StatutProjet.FINANCE;
        }
    }

    // Seule façon d'ajouter une contribution à la liste (encapsulation BNF-01)
    public boolean enregistrerContribution(Contribution c) {
        if (c == null || c.getProjet() != this || !estOuvertAuxContributions()) {
            return false;
        }
        contributions.add(c);
        ajouterContribution(c.getMontant());
        return true;
    }

    public boolean estOuvertAuxContributions() {
        return statut == StatutProjet.VALIDE;
    }

    // Règle unique BF-06 : en attente ou refusé, et aucune contribution
    public boolean estModifiable() {
        return (statut == StatutProjet.EN_ATTENTE || statut == StatutProjet.REFUSE)
                && contributions.isEmpty();
    }

    public void remettreEnAttente() {
        if (statut == StatutProjet.REFUSE) {
            statut = StatutProjet.EN_ATTENTE;
        }
    }

    public double getMontantRestant() {
        return Math.max(0, montantSouhaite - montantCollecte);
    }

    public double getTauxFinancement() {
        return Math.min(1, montantCollecte / montantSouhaite);
    }

    public abstract String getCategorie();

    public abstract String getImpact();

    public int getId() { return id; }

    public String getTitre() { return titre; }

    public void setTitre(String titre) {
        if (titre == null || titre.isBlank()) {
            throw new IllegalArgumentException("Le titre est obligatoire.");
        }
        this.titre = titre;
    }

    public String getDescription() { return description; }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("La description est obligatoire.");
        }
        this.description = description;
    }

    public double getMontantSouhaite() { return montantSouhaite; }

    public void setMontantSouhaite(double montantSouhaite) {
        if (montantSouhaite <= 0) {
            throw new IllegalArgumentException("Le montant doit être supérieur à 0.");
        }
        this.montantSouhaite = montantSouhaite;
    }

    public double getMontantCollecte() { return montantCollecte; }

    public PorteurProjet getPorteur() { return porteur; }

    public StatutProjet getStatut() { return statut; }

    public List<Contribution> getContributions() {
        return Collections.unmodifiableList(contributions);
    }

    @Override
    public String toString() {
        return titre + " (" + getCategorie() + ")";
    }
}