import java.util.Vector;
import java.util.stream.Collectors;

public class Rectangle extends Figure {
    // Attributs spécifiques
    private double longueur;
    private double largeur;

    // Point 2 : Constructeur de Rectangle
    public Rectangle(int abscisse, int ordonnee, int couleur, double longueur, double largeur) {
        super(abscisse, ordonnee, couleur); // Appel au constructeur de Figure
        this.longueur = longueur;
        this.largeur = largeur;
    }

    // Point 5 : Redéfinition statique pour ne récupérer que les Rectangles
    public static Vector<Figure> getInstances() {
        return Figure.getInstances().stream()
                // Le filtrage par classe reste la clé de la logique
                .filter(f -> f.getClass() == Rectangle.class)
                // On retire le .map(f -> (Rectangle) f) car on doit retourner Vector<Figure>
                .collect(Collectors.toCollection(Vector::new));
    }

    @Override
    public String toString() {
        return "Rectangle [Long=" + longueur + ", Larg=" + largeur + ", " + super.toString() + "]";
    }
}