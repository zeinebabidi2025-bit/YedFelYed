package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Notification {
	private static int compteur =0;
	private int id;
	private String message;
	private LocalDateTime date;
	private boolean lue;
	private Utilisateur destinataire;
	
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    
	public Notification(String message, Utilisateur destinataire) {
		super();
		setMessage(message);
		setDestinataire(destinataire);
		this.id = ++compteur;
		this.date = LocalDateTime.now();
		this.lue = false;
		}
	public int getId() { return id; }
    public String getMessage() { return message; }
    public LocalDateTime getDate() { return date; }
    public boolean isLue() { return lue; }          
    public Utilisateur getDestinataire() { return destinataire; }
    
    public void setMessage(String message) {
        if (message == null || message.isBlank()) {          
            throw new IllegalArgumentException("Le message est obligatoire.");
        }
        this.message = message;
    }

    public void setDestinataire(Utilisateur destinataire) {
        if (destinataire == null) {                         
            throw new IllegalArgumentException("Le destinataire est obligatoire.");
        }
        this.destinataire = destinataire;
    }
    public void marquerCommeLue() {
    	this.lue = true;
    }
    @Override
    public String toString() {
        return "[" + date.format(FORMAT) + "] " + message + (lue ? " (lue)" : " (non lue)");
    }
	
	
	

}
