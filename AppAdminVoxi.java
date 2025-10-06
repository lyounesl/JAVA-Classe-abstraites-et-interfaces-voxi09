package fr.voxi.administration;

import java.util.ArrayList;

public class AppAdminVoxi {

	public static void main(String[] args) {
		
		System.out.println("Exercice 1 : \nCreation des utilisateurs\n");
		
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
		
		System.out.println("Exercice 2 : \nAfficher le nom et le prenom de chaque utilisateur\n");
		
		for(Utilisateur user : utilisateurs){
			System.out.println("Nom : " + user.getNom() + " Prénom : " + user.getPrenom());
		}
		
		System.out.println("Exercice 3 : \nCompter puis afficher le nombre d'utilisateurs connectés\n");
		
		for(Utilisateur user : utilisateurs){
			System.out.println("nombre d'utilisateur connectés : " + user.getConnecter());
		}
	}
	
}
