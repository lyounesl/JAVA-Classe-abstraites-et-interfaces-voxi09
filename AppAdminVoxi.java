package fr.voxi.administration;

import java.util.ArrayList;

public class AppAdminVoxi {

	public static void main(String[] args) {
		
		System.out.println(" Exercice 3, Question 1 : \nCreation des utilisateurs\n");
		
		ArrayList<Utilisateur> utilisateurs = new ArrayList<>();
		
		Utilisateur user1 = new Membre("ZAKI","Selma","s.zaki@gns.fr","azerty",2,false);
		Utilisateur user2 = new Membre("CAMOIT", "Alexis", "a.camoit@gns.fr", "azerty" , 2, true) ;
		Utilisateur user3 = new Membre("KARIM", "Lamia", "l.karim@gns.fr", "azerty" , 1, false) ;
		
		Utilisateur admin1 = new Moderateur("LEBRETON" , "Jules", "j.lebreton@gmail.com", "azerty", 2, "jbreton", 33) ;
		Utilisateur admin2 = new Moderateur("BA" , "Béchir", "bechir.ba@gmail.com", "azerty", 1, "bba", 103) ;
		Utilisateur admin3 = new Moderateur("ESSAMAMI" , "Hamza", "hamza.mami@free.fr", "azerty", 2, "hessa", 8) ;
		
		utilisateurs.add(user1) ;
		utilisateurs.add(admin1) ;
		utilisateurs.add(admin2) ;
		utilisateurs.add(user2) ;
		utilisateurs.add(user3) ;
		utilisateurs.add(admin3) ;
		
		System.out.println("Question 2 : \nAfficher le nom et le prenom de chaque utilisateur\n");
		
		for(Utilisateur user : utilisateurs){
			System.out.println("Nom : " + user.getNom() + " Prénom : " + user.getPrenom());
		}
		
		System.out.println("Question 3 : \nCompter puis afficher le nombre d'utilisateurs connectés\n");
		
		int utilisateursConnecter = 0;
		for(Utilisateur user : utilisateurs){
			utilisateursConnecter ++;
		}
		System.out.println("nombre d'utilisateur connectés : " + utilisateursConnecter + "\n");

		System.out.println("Question 4 : \nEcrire le code qui a pour role de deconnecter tous les utilisateurs puis affiche le nom et l'état de chaque utilisateur\n");

		for(Utilisateur user : utilisateurs){
			user.seDeconnecter();
			System.out.println("Nom : " + user.getNom() + " Etat : " + user.getEtat());
		}
		
		System.out.println("Question 5 : \nAuthentifier le premier utilisateur qui a pour nom de connexion jberto et mdp azerty puis affiché\n");
		
		for(Utilisateur user : utilisateurs){
			if(user instanceof Moderateur && ((Moderateur)user).getLogin() == "jbreton") {
				user.seConnecter("jberto", "azerty");
				System.out.println(user.etatToString());
			}
		}
		
		System.out.println("Question 6 : \nAuthentifier l'auditrice Selma ZAKI et affiché\n");

		for(Utilisateur user : utilisateurs){
			if(user instanceof Membre && ((Membre)user).getEmail() == "s.zaki@gns.fr") {
				user.seConnecter("s.zaki@gns.fr", "azerty");
				System.out.println(user.etatToString());
			}
		}
		
		System.out.println("Question 7 : \nAuthentifier tous les utilisateurs et affiché chaque utilisateurs\n");
		
		for(Utilisateur user : utilisateurs){
			if(user instanceof Membre) {
				user.seConnecter(user.getEmail(), user.getMdp());
				System.out.println( "Nom : " + user.getNom() + ", Etat : " + user.etatToString());
			}
			else {
				user.seConnecter(((Moderateur)user).getLogin(), user.getMdp());
				System.out.println( "Nom : " + user.getNom() + ", Etat : " + user.etatToString() + "\n");
			}

		}
		
		System.out.println("Question 8 : \nEcrire les instructions au scénario suivant :\n"
				+ "- Le moderateur Jules LEBRETON reactive le compte de l'auditeur Alexis CAMOIT \n"
				+ "- L'auditeur Alexis CAMOIT tente de se connecter \n");
		
		((Moderateur)admin1).debloquer((Membre)user2);
		System.out.println("Le modérateur Jules LEBRETON vient de débloquer le compte de l'auditeur Alexis CAMOIT");
		System.out.println(user2.seConnecter("a.camoit@gns.fr", "azerty"));
		System.out.println("L'auditeur Alexis CAMOIT a réussi a se connecter \n");

		
		System.out.println("Question 9 : \nEcrire les instructions au scénario suivant :\n"
			+ "- Le moderateur Hamza ESSAMAMI bloque le compte de l'auditrice Selma ZAKI\n"
			+ "- L'auditrice Selma ZAKI tente de se connecter \n");
		
		((Moderateur)admin3).bloquer((Membre)user1);
		System.out.println("Le modérateur Hamza ESSAMAMI vient de bloquer le compte de l'auditrice Selma ZAKI");
		System.out.println(user1.seConnecter("s.zaki@gns.fr", "azerty"));
		System.out.println("L'auditrice Selma ZAKI n'as pas réussi a se connecter \n");

		System.out.println("Question 10 : \nEcrire les instructions relatives au traitement suivant :\n");
		
		System.out.println("Nombre d'alerte envoyé par le Moderateur 2 : " + ((Moderateur)admin2).getNbAlertesEnvoyees());
		System.out.println(((Moderateur)admin2).alerter((Membre)user3, "commentaire limite injurieux"));
		System.out.println("Nombre d'alerte envoyé par le Moderateur 2 : " + ((Moderateur)admin2).getNbAlertesEnvoyees());

		System.out.println("Exercice 4 : \nEcrire les instructions relatives au traitement suivant :\n");
		
		
		
		
		
		
		
	}
}
