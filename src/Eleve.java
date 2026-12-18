import java.util.ArrayList;
import java.util.List;

/**
 * Un eleve : son nom et la liste de ses notes sur 20.
 */
public class Eleve {

    private final String nom;
    private final List<Double> notes;

    public Eleve(String nom) {
        this.nom = nom;
        this.notes = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public List<Double> getNotes() {
        return notes;
    }

    /**
     * Ajoute une note si elle est comprise entre 0 et 20.
     * @return true si la note a ete ajoutee, false sinon
     */
    public boolean ajouterNote(double note) {
        if (note < 0 || note > 20) {
            return false;
        }
        notes.add(note);
        return true;
    }

    /** Moyenne des notes de l'eleve, ou 0 s'il n'a pas encore de note. */
    public double moyenne() {
        if (notes.isEmpty()) {
            return 0;
        }
        double somme = 0;
        for (double n : notes) {
            somme += n;
        }
        return somme / notes.size();
    }
}
