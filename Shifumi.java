import java.util.Random;
import java.util.Scanner;

public class Shifumi {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Choix possibles
        String[] choix = {"pierre", "feuille", "ciseaux"};

        // Choix de l'ordinateur
        String choixOrdi = choix[random.nextInt(3)];

        // Choix du joueur
        System.out.print("Choisis pierre, feuille ou ciseaux : ");
        String choixJoueur = scanner.nextLine().toLowerCase();

        System.out.println("L'ordinateur a choisi : " + choixOrdi);

        // Comparaison
        if (choixJoueur.equals(choixOrdi)) {
            System.out.println("Égalité !");
        } 
        else if (
            (choixJoueur.equals("pierre") && choixOrdi.equals("ciseaux")) ||
            (choixJoueur.equals("feuille") && choixOrdi.equals("pierre")) ||
            (choixJoueur.equals("ciseaux") && choixOrdi.equals("feuille"))
        ) {
            System.out.println("Tu gagnes 🎉");
        } 
        else if (
            choixJoueur.equals("pierre") ||
            choixJoueur.equals("feuille") ||
            choixJoueur.equals("ciseaux")
        ) {
            System.out.println("Tu perds 😭");
        } 
        else {
            System.out.println("Choix invalide ❌");
        }

        scanner.close();
    }
}
