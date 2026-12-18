import java.util.Scanner;

/**
 * Point d'entree du programme : affiche le menu et lit les choix de l'utilisateur.
 */
public class Main {

    /** Fichier utilise pour la sauvegarde et le chargement. */
    private static final String FICHIER = "notes.csv";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionnaireNotes gestionnaire = new GestionnaireNotes();
        int choix;

        do {
            afficherMenu();
            choix = lireEntier(sc, "Votre choix : ");

            switch (choix) {
                case 1:
                    System.out.print("Nom de l'eleve : ");
                    String nom = sc.nextLine();
                    if (gestionnaire.ajouterEleve(nom)) {
                        System.out.println("Eleve ajoute.");
                    } else {
                        System.out.println("Nom vide ou eleve deja existant.");
                    }
                    break;
                case 2:
                    System.out.print("Nom de l'eleve : ");
                    String nomEleve = sc.nextLine();
                    double note = lireNote(sc, "Note (0 a 20) : ");
                    if (gestionnaire.ajouterNote(nomEleve, note)) {
                        System.out.println("Note ajoutee.");
                    } else {
                        System.out.println("Eleve introuvable ou note invalide.");
                    }
                    break;
                case 3:
                    gestionnaire.afficherEleves();
                    break;
                case 4:
                    gestionnaire.afficherStatistiques();
                    break;
                case 5:
                    if (gestionnaire.sauvegarder(FICHIER)) {
                        System.out.println("Donnees sauvegardees dans " + FICHIER + ".");
                    } else {
                        System.out.println("Erreur pendant la sauvegarde.");
                    }
                    break;
                case 6:
                    if (gestionnaire.charger(FICHIER)) {
                        System.out.println("Donnees chargees depuis " + FICHIER + ".");
                    } else {
                        System.out.println("Fichier introuvable ou illisible.");
                    }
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

    /** Lit une note ; accepte la virgule ou le point (12,5 ou 12.5). */
    private static double lireNote(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String ligne = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(ligne);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre.");
            }
        }
    }
}
