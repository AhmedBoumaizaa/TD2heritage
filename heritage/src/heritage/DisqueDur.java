package heritage;

import java.util.ArrayList;

public class DisqueDur {
    private String nomLogique;
    private double tailleSecteur; 
    private int nbSecteursParPiste;
    private int nbPistesParSurface;
    private int nbSurfaces;

    private ArrayList<Fichier> fichiers; 
    private ArrayList<String> adressesPhysiques; 

    public DisqueDur(String nomLogique, double tailleSecteur, int nbSurfaces, int nbPistesParSurface, int nbSecteursParPiste) {
        this.nomLogique = nomLogique;
        this.tailleSecteur = tailleSecteur;
        this.nbSurfaces = nbSurfaces;
        this.nbPistesParSurface = nbPistesParSurface;
        this.nbSecteursParPiste = nbSecteursParPiste;
        this.fichiers = new ArrayList<>();
        this.adressesPhysiques = new ArrayList<>();
    }

    public double getEspaceDisque() {
        return tailleSecteur * nbSecteursParPiste * nbPistesParSurface * nbSurfaces;
    }

    public double getEspaceLibre() {
        double utilise = 0;
        for (Fichier f : fichiers) {
            utilise += f.getTaille();
        }
        return getEspaceDisque() - utilise;
    }

    public boolean ajouterFichier(Fichier f) {
        if (f.getTaille() <= getEspaceLibre()) {
            fichiers.add(f);
            adressesPhysiques.add("Addr_" + fichiers.size());
            return true;
        } else {
            System.out.println("Espace insuffisant pour le fichier : " + f.getNom());
            return false;
        }
    }

    public void explorerExtension(String ext) {
        System.out.println("Fichiers avec extension ." + ext + " :");
        for (Fichier f : fichiers) {
            if (f.getExtension().equalsIgnoreCase(ext)) {
                f.afficherInfos();
            }
        }
    }


}
