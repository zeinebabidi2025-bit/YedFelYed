
package models;

import java.util.ArrayList;
import java.util.List;

public abstract class Projet implements Validable, Contributable {

    private String titre;
    private String description;
    private double montantSouhaite;
    private double montantCollecte;
    private PorteurProjet porteur;
    private StatutProjet statut;
    private List<Contribution> contributions;

    public Projet(String titre, String description,
                  double montantSouhaite, PorteurProjet porteur) {

        this.titre = titre;
        this.description = description;
        this.montantSouhaite = montantSouhaite;
        this.porteur = porteur;
        this.statut = StatutProjet.EN_ATTENTE;
        this.montantCollecte = 0;
        this.contributions = new ArrayList<>();
    }

    @Override
    public void valider() {
        statut = StatutProjet.VALIDE;
    }

    @Override
    public void refuser() {
        statut = StatutProjet.REFUSE;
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

    public abstract String getCategorie();

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getMontantSouhaite() {
        return montantSouhaite;
    }

    public void setMontantSouhaite(double montantSouhaite) {
        this.montantSouhaite = montantSouhaite;
    }

    public double getMontantCollecte() {
        return montantCollecte;
    }

    public PorteurProjet getPorteur() {
        return porteur;
    }

    public StatutProjet getStatut() {
        return statut;
    }

    public List<Contribution> getContributions() {
        return contributions;
    }
}
