package models;

public abstract class ProjetDurable extends Projet {
	
	private String region;
	private int dureeMois;

	public ProjetDurable(String nom, double objectif, double montantCollecte, StatutProjet statut, String region, int dureeMois) {
		// TODO Auto-generated constructor stub
		super(nom, objectif, montantCollecte, statut);
		this.region = region;
		this.dureeMois = dureeMois;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public int getDureeMois() {
		return dureeMois;
	}

	public void setDureeMois(int dureeMois) {
		this.dureeMois = dureeMois;
	}
	
	
	


}
