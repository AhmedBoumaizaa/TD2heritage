package heritage;

public class Fichier {
	private String nom;
	private String extension;
	private String emplacement;
	private double taille;
	
	public Fichier (String nom, String extension, String emplacement, double taille) {
		this.nom=nom;
		this.extension=extension;
		this.emplacement=emplacement;
		this.taille=taille;
		
	}
	public String getNom() {return nom;}
	public String getExtension() {return extension;}
	public String getEmplacement() {return emplacement;}
	public double getTaille() {return taille;}
	
	public void setNom(String nom) {this.nom=nom;}
	public void setExtension(String extension) {this.extension=extension;}
	public void setEmplacement(String emplacement) {this.emplacement=emplacement;}
	public void setNom(double taille) {this.taille=taille;}

	 public void afficherInfos() {
	        System.out.println("Nom : " + nom + ", Extension : " + extension + ", Emplacement : " + emplacement + ", Taille : " + taille + " Ko");
	    }

}

