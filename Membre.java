package fr.voxi.administration;

public class Membre extends Utilisateur{

	private boolean bloque = false ;
	
	public void visuNotif(String message){
		System.out.println(message);
	}

	public Membre(String nom, String prenom, String email, String mdp, int etat, boolean bloque) {
		super(nom, prenom, email, mdp, etat);
		this.bloque = bloque;
	}

	
	
	@Override
	public String toString() {
		return "Membre [bloquee=" + bloque + ", getNom()=" + getNom() + ", getPrenom()=" + getPrenom() + "]";
	}

	
	
	@Override
	public boolean seConnecter(String email, String mdp) {
		if(email == this.getEmail() && mdp == this.getMdp() && this.bloque == false) {
			this.setEtat(CONNECTER);
			return true;
		}
		else {
			return false;
		}
	}

	
	public boolean isBloque() {
		return bloque;
	}

	public void setBloque(boolean bloque) {
		this.bloque = bloque;
	}

	
	
}
