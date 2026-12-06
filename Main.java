package ecole;

public class Main {

	public static void main(String[] args) {
		Etudiant e1 = new Etudiant("Ben slama", "Isra", "israbenslama5@gmail.com", "E001");
    	Etudiant e2 = new Etudiant("Bejji", "Sarra", "bejisarra8@gmail.com", "E002");
    	
    	e1.ajouterNote(12);
        e1.ajouterNote(15);
        e1.ajouterNote(17);

        e2.ajouterNote(14);
        e2.ajouterNote(16);
        e2.ajouterNote(18);
        
        Enseignant ens1 = new Enseignant("Ali", "Mohamed", "mohamed@gmail.com", "Informatique", 10);
        Enseignant ens2 = new Enseignant("Mansour", "Amira", "amiramansour7@gmail.com", "Mathematiques", 8);
        
        Cours c = new Cours("Java POO", ens1);

        c.ajouterEtudiant(e1);
        c.ajouterEtudiant(e2);

        c.afficherMeilleurEtudiant();
        Personne[] personnes = {e1, e2, ens1, ens2};
        
        for (int i = 0; i < personnes.length; i++) {
        	personnes[i].afficherInfos();
        }


	}

}
