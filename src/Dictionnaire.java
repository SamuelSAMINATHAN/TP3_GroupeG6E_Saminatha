/**
 * Classe représentant un Dictionnaire. Hérite de Document.
 */
public class Dictionnaire extends Document {
    private String langue;
    private int nombreTomes;

    /**
     * Constructeur de la classe Dictionnaire.
     * @param numeroEnregistrement Le numéro d'enregistrement unique du dictionnaire.
     * @param titre Le titre du dictionnaire.
     * @param langue La langue du dictionnaire.
     * @param nombreTomes Le nombre de tomes du dictionnaire.
     */
    public Dictionnaire(int numeroEnregistrement, String titre, String langue, int nombreTomes) {
        super(numeroEnregistrement, titre);
        this.langue = langue;
        this.nombreTomes = nombreTomes;
    }

    // Implémentation de getAuteur() pour les dictionnaires (retourne null ou une chaîne vide)
    @Override
    public String getAuteur() {
        // Un dictionnaire n'a généralement pas d'auteur au sens classique
        return null;
    }

    // Getters spécifiques
    public String getLangue() {
        return langue;
    }

    public int getNombreTomes() {
        return nombreTomes;
    }

    // Pour la Question 5, nous redéfinissons toString().
    @Override
    public String toString() {
        // On réutilise la description de Document
        return "Dictionnaire: " + super.toString() +
                ", Langue: '" + langue +
                "', Tomes: " + nombreTomes;
    }
}