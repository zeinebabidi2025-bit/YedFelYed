package models;

public class ProjetSocial extends Projet {

    private String publicCible;
    private int beneficiaires;

    public ProjetSocial(String titre, String description,
                        double montant, PorteurProjet porteur,
                        String publicCible, int nbBeneficiaires) {
        super(titre, description, montant, porteur);
        setPublicCible(publicCible);
        setBeneficiaires(nbBeneficiaires);
    }

    public String getPublicCible() { return publicCible; }

    public void setPublicCible(String publicCible) {
        this.publicCible = (publicCible == null) ? "" : publicCible;
    }

    public int getBeneficiaires() { return beneficiaires; }

    public void setBeneficiaires(int beneficiaires) {
        if (beneficiaires < 0) {
            throw new IllegalArgumentException("Le nombre de bénéficiaires ne peut pas être négatif.");
        }
        this.beneficiaires = beneficiaires;
    }

    @Override
    public String getCategorie() { return "Social"; }

    @Override
    public String getImpact() {
        return beneficiaires + " bénéficiaires"
                + (publicCible.isBlank() ? "" : " (" + publicCible + ")");
    }
}