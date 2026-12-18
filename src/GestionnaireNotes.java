import java.util.ArrayList;
import java.util.List;

/**
 * La classe : la liste de tous les eleves et les operations sur cette liste.
 */
public class GestionnaireNotes {

    private final List<Eleve> eleves = new ArrayList<>();

    /**
     * Ajoute un eleve.
     * @return false si le nom est vide ou si l'eleve existe deja
     */
    public boolean ajouterEleve(String nom) {
        if (nom == null || nom.isBlank() || trouverEleve(nom) != null) {
            return false;
        }
        eleves.add(new Eleve(nom.trim()));
        return true;
    }

    /** Cherche un eleve par son nom (sans tenir compte des majuscules). */
    public Eleve trouverEleve(String nom) {
        for (Eleve e : eleves) {
            if (e.getNom().equalsIgnoreCase(nom.trim())) {
                return e;
            }
        }
        return null;
    }

    /**
     * Ajoute une note a un eleve.
     * @return false si l'eleve n'existe pas ou si la note n'est pas entre 0 et 20
     */
    public boolean ajouterNote(String nom, double note) {
        Eleve e = trouverEleve(nom);
        return e != null && e.ajouterNote(note);
    }

    /** Moyenne de la classe : moyenne des moyennes des eleves qui ont au moins une note. */
    public double moyenneClasse() {
        double somme = 0;
        int nb = 0;
        for (Eleve e : eleves) {
            if (!e.getNotes().isEmpty()) {
                somme += e.moyenne();
                nb++;
            }
        }
        return nb == 0 ? 0 : somme / nb;
    }

    /** Eleve qui a la meilleure moyenne, ou null si personne n'a de note. */
    public Eleve meilleurEleve() {
        Eleve meilleur = null;
        for (Eleve e : eleves) {
            if (!e.getNotes().isEmpty() && (meilleur == null || e.moyenne() > meilleur.moyenne())) {
                meilleur = e;
            }
        }
        return meilleur;
    }

    /** Liste des eleves notes, triee de la meilleure a la moins bonne moyenne. */
    public List<Eleve> classement() {
        List<Eleve> liste = new ArrayList<>();
        for (Eleve e : eleves) {
            if (!e.getNotes().isEmpty()) {
                liste.add(e);
            }
        }
        liste.sort((a, b) -> Double.compare(b.moyenne(), a.moyenne()));
        return liste;
    }

    /** Affiche la moyenne de la classe, le meilleur eleve et le classement. */
    public void afficherStatistiques() {
        Eleve meilleur = meilleurEleve();
        if (meilleur == null) {
            System.out.println("Aucune note pour l'instant.");
            return;
        }
        System.out.printf("Moyenne de la classe : %.2f%n", moyenneClasse());
        System.out.printf("Meilleur eleve : %s (%.2f)%n", meilleur.getNom(), meilleur.moyenne());
        System.out.println("Classement :");
        int rang = 1;
        for (Eleve e : classement()) {
            System.out.printf("%d. %-12s %.2f%n", rang, e.getNom(), e.moyenne());
            rang++;
        }
    }

    /** Affiche chaque eleve avec ses notes et sa moyenne. */
    public void afficherEleves() {
        if (eleves.isEmpty()) {
            System.out.println("Aucun eleve pour l'instant.");
            return;
        }
        for (Eleve e : eleves) {
            System.out.printf("%-12s notes : %-20s moyenne : %.2f%n",
                    e.getNom(), e.getNotes(), e.moyenne());
        }
    }
}
