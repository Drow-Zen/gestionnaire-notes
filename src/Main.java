import java.util.Scanner;

/**
 * Point d'entree du programme : affiche le menu et lit les choix de l'utilisateur.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            afficherMenu();
            choix = lireEntier(sc, "Votre choix : ");

            switch (choix) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    System.out.println("Fonctionnalite a venir.");
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
            System.out.println();
        } while (choix != 0);

        sc.close();
    }

    /** Affiche la liste des actions possibles. */
    private static void afficherMenu() {
        System.out.println("===== Gestionnaire de notes =====");
        System.out.println("1. Ajouter un eleve");
        System.out.println("2. Ajouter une note");
        System.out.println("3. Afficher les eleves");
        System.out.println("4. Statistiques de la classe");
        System.out.println("5. Sauvegarder dans un fichier");
        System.out.println("6. Charger depuis un fichier");
        System.out.println("0. Quitter");
    }

    /** Lit un nombre entier ; redemande tant que la saisie n'est pas un nombre. */
    private static int lireEntier(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String ligne = sc.nextLine().trim();
            try {
                return Integer.parseInt(ligne);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre.");
            }
        }
    }
}
