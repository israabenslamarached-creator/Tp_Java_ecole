package ecole;

public abstract class Personne {
	
	 private String nom;
	 private String prenom;
	 private String email;
	 
	 public Personne(String nom, String prenom, String email) {
	     this.nom = nom;
	     this.prenom = prenom;
	     this.email = email;
	 }
	 public String getNom() {
	     return this.nom;
	 }

	 public String getPrenom() {
	     return this.prenom;
	 }

	 public String getEmail() {
	     return this.email;
	 }
	 
	 public void setNom(String nom) {
		 this.nom=nom;
	 }
	 
	 public void setPrenom(String prenom) {
		 this.prenom=prenom;
	 }
	 
	 public void setEmail(String email) {
		 this.email=email;
	 }
	        
	 public abstract String getRole();
	 
	 public void afficherInfos() {
	     System.out.println("Role : " + this.getRole() +" "+"Nom : " + this.nom + " " + "Prenom : " + this.prenom+ " " + "Email : " + email);
	    }
	 }
