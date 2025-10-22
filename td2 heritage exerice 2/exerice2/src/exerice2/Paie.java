package exerice2;


public class Paie {
    public static void main(String[] args) {
        Employe[] employes = new Employe[5];

        employes[0] = new EmployeOrdinaire("Mohamed");
        employes[0].setInfosSalaire(20, 45);

        employes[1] = new EmployeResponsable("Fatima", 25, 50);

        employes[2] = new Commercial("Ali", 500, 30000);

        employes[3] = new Commercial("Sofia", 400, 25000);

        employes[4] = new Commercial("Youssef", 450, 40000);

        for (Employe e : employes) {
            System.out.println(e.getNom() + " gagne " + e.getSalaireHebdo() + " D");
        }
    }
}
