import java.util.Vector;
import java.util.stream.Collectors;

public class Figure {
    // Attributs
    protected int abscisse;
    protected int ordonnee;
    protected int couleur;

    // Point 3 : Attribut privé statique (partagé par toutes les instances)
    // utilisant Vector pour référencer toutes les instances.
    private static Vector<Figure> toutesLesFigures = new Vector<>();

    /**
     * Constructeur
     * Chaque fois qu'une Figure ou une sous-classe est créée, elle s'ajoute
     * automatiquement au vecteur statique.
     */
    public Figure(int abscisse, int ordonnee, int couleur) {
        this.abscisse = abscisse;
        this.ordonnee = ordonnee;
        this.couleur = couleur;
        // Enregistrement de l'instance courante
        toutesLesFigures.add(this);
    }

    // Point 4 : Méthode statique renvoyant TOUTES les instances (Figure et ses sous-classes).
    public static Vector<Figure> getInstances() {
        return toutesLesFigures;
    }

    // Méthode utilitaire pour afficher les informations de base
    @Override
    public String toString() {
        return "Figure [Pos=(" + abscisse + ", " + ordonnee + "), Couleur=" + couleur + "]";
    }
}