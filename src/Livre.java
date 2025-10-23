/**
 * Classe représentant un Livre. Hérite de Document.
 */
public class Livre extends Document {
    private String auteur;
    private int nombrePages;

    /**
     * Constructeur de la classe Livre.
     * @param numeroEnregistrement Le numéro d'enregistrement unique du livre.
     * @param titre Le titre du livre.
     * @param auteur L'auteur du livre.
     * @param nombrePages Le nombre de pages du livre.
     */
    public Livre(int numeroEnregistrement, String titre, String auteur, int nombrePages) {
        super(numeroEnregistrement, titre);
        this.auteur = auteur;
        this.nombrePages = nombrePages;
    }

    // Getter spécifique à l'auteur (implémente la méthode abstraite de Document)
    @Override
    public String getAuteur() {
        return auteur;
    }

    // Getters spécifiques
    public int getNombrePages() {
        return nombrePages;
    }

    // Pour la Question 5, nous redéfinissons toString().
    @Override
    public String toString() {
        // On réutilise la description de Document
        return "Livre: " + super.toString() +
                ", Auteur: '" + auteur +
                "', Pages: " + nombrePages;
    }
}