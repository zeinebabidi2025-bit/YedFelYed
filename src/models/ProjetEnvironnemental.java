package models;

public class ProjetEnvironnemental extends ProjetDurable {
	
	private String typeAction;
	private double co2EviteTonnes;

	public ProjetEnvironnemental(String nom, double objectif, double montantCollecte, StatutProjet statut,
			String region, int dureeMois, String typeAction, double co2EviteTonnes) {
		super(nom, objectif, montantCollecte, statut, region, dureeMois);
		// TODO Auto-generated constructor stub
		setTypeAction(typeAction);
		setCo2EviteTonnes(co2EviteTonnes);

	}

	public String getTypeAction() {
		return typeAction;
	}
	
	public double getCo2EviteTonnes() {
		return co2EviteTonnes;
	}

	public void setTypeAction(String typeAction) {
		if (typeAction == null || typeAction.isBlank()) {   
            throw new IllegalArgumentException("Le type d'action est obligatoire.");
        }
        this.typeAction = typeAction;
	}

	public void setCo2EviteTonnes(double co2EviteTonnes) {
		if (co2EviteTonnes < 0) {                
            throw new IllegalArgumentException("Le CO2 évité ne peut pas être négatif.");
        }
        this.co2EviteTonnes = co2EviteTonnes;
	}
	public String getCategorie() {
        return "Environnemental";
    }

    public String getImpact() {
        return "Évite " + co2EviteTonnes + " tonnes de CO2";
    }
	

}
