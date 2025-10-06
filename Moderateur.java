package fr.voxi.administration;

public class Moderateur extends Utilisateur implements Administrateur{

	private String login;
	private int nbAlertesEnvoyees = 0;
	
	
	
public Moderateur(String nom, String prenom, String email, String mdp, int etat, String login, int nbAlertesEnvoyees) {
	super(nom, prenom, email, mdp, etat);
	this.login = login;
	this.nbAlertesEnvoyees = nbAlertesEnvoyees;
}


public String alerter(Membre membre,String message) {
	membre.visuNotif(message);
	this.nbAlertesEnvoyees++;
	return "Signalement fait à : " + membre + " Message : " + message ;
	}


	
@Override
public boolean seConnecter(String email, String mdp) {
	if(email == this.getEmail() && mdp == this.getMdp()) {
		this.setEtat(CONNECTER);
		return true;
	}
	else {
		return false;
	}
}



	@Override
	public String toString() {
		return "Moderateur [login=" + login + ", nbAlertesEnvoyees=" + nbAlertesEnvoyees + ", getLogin()=" + getLogin()
				+ ", getNbAlertesEnvoyees()=" + getNbAlertesEnvoyees() + "]";
	}
	
	

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public int getNbAlertesEnvoyees() {
		return nbAlertesEnvoyees;
	}

	public void setNbAlertesEnvoyees(int nbAlertesEnvoyees) {
		this.nbAlertesEnvoyees = nbAlertesEnvoyees;
	}

	
	
	public void bloquer(Membre membre) {
		membre.setBloque(true);
	}

	
	public void debloquer(Membre membre) {
		membre.setBloque(false);
	}
}