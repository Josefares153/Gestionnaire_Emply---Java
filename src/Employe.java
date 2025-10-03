public class Employe {
    String nom;
    double salaire;


    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    public void afficherInfos() {
        System.out.println("Employé : " + nom + " | Salaire : " + salaire + "€");
    }
}
class Manager extends Employe {
    double prime;


    public void setPrime(double prime) {
        this.prime = prime;
    }

    public double getSalaireTotal() {
        return salaire + prime;
    }

    @Override
    public void afficherInfos() {
        System.out.println("Manager : " + nom + " | Salaire : " + salaire + "€ + Prime : " + prime + "€ = Total : " + getSalaireTotal() + "€");
    }
}
