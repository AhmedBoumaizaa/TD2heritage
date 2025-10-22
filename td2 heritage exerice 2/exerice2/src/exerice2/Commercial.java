package exerice2;


public class Commercial extends Employe {
    private double fixe;
    private double chiffreAffaires;

    public Commercial(String nom) {
        super(nom);
    }

    public Commercial(String nom, double fixe, double chiffreAffaires) {
        super(nom);
        this.fixe = fixe;
        this.chiffreAffaires = chiffreAffaires;
    }

    @Override
    public void setInfosSalaire(double... infos) {
        if (infos.length >= 2) {
            this.fixe = infos[0];
            this.chiffreAffaires = infos[1];
        }
    }

    @Override
    public double getSalaireHebdo() {
        return fixe + 0.01 * chiffreAffaires;
    }
}
