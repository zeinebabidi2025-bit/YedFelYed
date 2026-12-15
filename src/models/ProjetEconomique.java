package models;

public class ProjetEconomique extends ProjetDurable {
	private String secteur;
	private int emploisCrees;

	
	public ProjetEconomique(String titre, String description, double montantSouhaite, PorteurProjet porteur,
			String region, int dureeMois, String secteur, int emploisCrees) {
		super(titre, description, montantSouhaite, porteur, region, dureeMois);
		
		// TODO Auto-generated constructor stub
		setSecteur(secteur);
		setEmploisCrees(emploisCrees);
		
	}

	public String getSecteur() {
		return secteur;
	}

	public void setSecteur(String secteur) {
		if (secteur == null || secteur.isBlank()) {
            throw new IllegalArgumentException("Le secteur est obligatoire.");
        }
        this.secteur = secteur;
	}

	public int getEmploisCrees() {
		return emploisCrees;
	}

	public void setEmploisCrees(int emploisCrees) {
		if (emploisCrees < 0) {
            throw new IllegalArgumentException("Le nombre d'emplois créés ne peut pas être négatif.");
        }
        this.emploisCrees = emploisCrees;
	}
	
	public String getCategorie() {
	    return "Economique";
	}

	public String getImpact() {
	    return "Crée " + emploisCrees + " emplois";
	}
	

}
