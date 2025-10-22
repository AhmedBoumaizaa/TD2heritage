package heritage;

public class Application {
    public static void main(String[] args) {
        Fichier f1 = new Fichier("examen", "doc", "C:\\word", 2);
        Fichier f2 = new Fichier("bulletin", "xls", "C:\\excel", 1);
        Fichier f3 = new Fichier("nature", "gif", "C:", 25);

        DisqueDur disque = new DisqueDur("C:", 0.9375, 16, 1024, 520);

        disque.ajouterFichier(f1);
        disque.ajouterFichier(f2);
        disque.ajouterFichier(f3);

        disque.explorerExtension("doc");
    }
}
