package models;

public abstract class ProjetDurable extends Projet {

 private String region;
 private int dureeMois;

 public ProjetDurable(String titre, String description, double montantSouhaite,
   PorteurProjet porteur, String region, int dureeMois) {
  super(titre, description, montantSouhaite, porteur);
  setRegion(region);
  setDureeMois(dureeMois);
 }

 public String getRegion() { return region; }

 public void setRegion(String region) {
  this.region = (region == null) ? "" : region;
 }

 public int getDureeMois() { return dureeMois; }

 public void setDureeMois(int dureeMois) {
  if (dureeMois < 0) {
   throw new IllegalArgumentException("La durée ne peut pas être négative.");
  }
  this.dureeMois = dureeMois;
 }
}
