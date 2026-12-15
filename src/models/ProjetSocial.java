
package models;

public class ProjetSocial extends Projet {

    private String publicCible;
    private int beneficiaires;

    public ProjetSocial(String titre, String description,
                        double montant, PorteurProjet porteur,
                        String publicCible, int nbBeneficiaires) {

        super(titre, description, montant, porteur);

        this.publicCible = publicCible;
        this.beneficiaires = nbBeneficiaires;
    }

    public String getPublicCible() {
        return publicCible;
    }

    public void setPublicCible(String publicCible) {
        this.publicCible = publicCible;
    }

    public int getBeneficiaires() {
        return beneficiaires;
    }

    public void setBeneficiaires(int beneficiaires) {
        this.beneficiaires = beneficiaires;
    }

    @Override
    public String getCategorie() {
        return "Social";
    }
}
