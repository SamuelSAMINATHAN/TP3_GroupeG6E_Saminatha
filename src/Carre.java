import java.util.Vector;
import java.util.stream.Collectors;

public class Carre extends Figure {
    // Attribut spécifique
    private double cote;

    // Point 2 : Constructeur de Carre
    public Carre(int abscisse, int ordonnee, int couleur, double cote) {
        super(abscisse, ordonnee, couleur); // Appel au constructeur de Figure
        this.cote = cote;
    }

    // Point 5 : Redéfinition statique pour ne récupérer que les Carres
    // Note : Cacher (Hiding) la méthode statique est souvent fait, mais
    // pour que le filtrage soit correct, on l'implémente ainsi.
    public static Vector<Figure> getInstances() {
        return Figure.getInstances().stream()
                // Le filtrage par classe reste la clé de la logique
                .filter(f -> f.getClass() == Carre.class)
                // On retire le .map(f -> (Carre) f) car on doit retourner Vector<Figure>
                .collect(Collectors.toCollection(Vector::new));
    }

    @Override
    public String toString() {
        return "Carre [Côté=" + cote + ", " + super.toString() + "]";
    }
}