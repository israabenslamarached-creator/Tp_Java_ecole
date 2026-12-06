package ecole;

public class Cours {

    private String intitule;
    private Enseignant enseignantResponsable;
    private Etudiant[] listeEtudiants;
    private int nbEtudiants;


    public Cours(String intitule, Enseignant enseignantResponsable) {

        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        this.listeEtudiants = new Etudiant[10];
        this.nbEtudiants = 0;
    }

    public void ajouterEtudiant(Etudiant e) {
        if (nbEtudiants < listeEtudiants.length) {
            listeEtudiants[nbEtudiants] = e;
            nbEtudiants++;
        } 
        else {
            System.out.println("Le tableau est plein !");
        }
    }

    public void afficherMeilleurEtudiant() {
        if (nbEtudiants == 0) {
            System.out.println("Aucun etudiant inscrit.");
        }
        Etudiant meilleur = listeEtudiants[0];
        for (int i = 1; i < nbEtudiants; i++) {
            if (listeEtudiants[i].calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = listeEtudiants[i];
            }
        }
        System.out.println("Meilleur etudiant :");
        meilleur.afficherInfos();
    }
}
