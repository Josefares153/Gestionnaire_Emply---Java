
import java.util.ArrayList;
import java.util.Scanner;

public class TestEmploye {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Employe> listeEmployes = new ArrayList<>();

        System.out.print("Combien d'employés voulez-vous créer ? ");
        int n = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < n; i++) {
            System.out.print("Cet employé est-il un manager ? oui/non : ");
            String reponse = scanner.nextLine().trim().toLowerCase();

            if (reponse.equals("oui")) {
                Manager m = new Manager();

                System.out.print("Nom du manager : ");
                m.setNom(scanner.nextLine());

                System.out.print("Salaire : ");
                m.setSalaire(scanner.nextDouble());

                System.out.print("Prime : ");
                m.setPrime(scanner.nextDouble());
                scanner.nextLine(); 

                listeEmployes.add(m);
            } else {
                Employe e = new Employe();

                System.out.print("Nom de l'employé : ");
                e.setNom(scanner.nextLine());

                System.out.print("Salaire : ");
                e.setSalaire(scanner.nextDouble());
                scanner.nextLine(); 

                listeEmployes.add(e);
            }

            System.out.println("----------------------------SUIVANT----------------------------------");
        }

        System.out.println("\n Liste des employés et managers :");
        for (Employe employe : listeEmployes) {
            employe.afficherInfos();
        }

        scanner.close();
    }
}

