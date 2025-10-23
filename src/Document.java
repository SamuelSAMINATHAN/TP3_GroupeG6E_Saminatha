/**
 * Classe mère abstraite représentant un Document général.
 */
public abstract class Document {
    private int numeroEnregistrement;
    private String titre;

    /**
     * Constructeur de la classe Document.
     * @param numeroEnregistrement Le numéro d'enregistrement unique du document.
     * @param titre Le titre du document.
     */
    public Document(int numeroEnregistrement, String titre) {
        this.numeroEnregistrement = numeroEnregistrement;
        this.titre = titre;
    }

    // Getters
    public int getNumeroEnregistrement() {
        return numeroEnregistrement;
    }

    public String getTitre() {
        return titre;
    }

    // Pour la Question 4, nous ajoutons une méthode abstraite pour obtenir l'auteur.
    // Les classes concrètes devront l'implémenter.
    public abstract String getAuteur();

    // Pour la Question 5, nous redéfinissons toString().
    @Override
    public String toString() {
        return "N°: " + numeroEnregistrement + ", Titre: '" + titre + "'";
    }
}