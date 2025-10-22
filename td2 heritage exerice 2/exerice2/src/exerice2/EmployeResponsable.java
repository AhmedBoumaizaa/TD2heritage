package exerice2;


public class EmployeResponsable extends Employe {
    private double tarifHoraire;
    private double heures;

    public EmployeResponsable(String nom) {
        super(nom);
    }

    public EmployeResponsable(String nom, double tarifHoraire, double heures) {
        super(nom);
        this.tarifHoraire = tarifHoraire;
        this.heures = heures;
    }

    @Override
    public void setInfosSalaire(double... infos) {
        if (infos.length >= 2) {
            this.tarifHoraire = infos[0];
            this.heures = infos[1];
        }
    }

    @Override
    public double getSalaireHebdo() {
        if (heures <= 39) {
            return tarifHoraire * heures;
        } else {
            double heuresSup = heures - 39;
            return (39 * tarifHoraire) + (heuresSup * tarifHoraire * 1.5);
        }
    }
}
