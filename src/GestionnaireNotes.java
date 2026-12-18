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
