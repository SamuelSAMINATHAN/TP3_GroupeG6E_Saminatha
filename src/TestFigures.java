import java.util.Vector;

public class TestFigures {

    public static void main(String[] args) {
        // Création des instances
        Carre c1 = new Carre(1, 1, 0xFF0000, 5.0);
        Rectangle r1 = new Rectangle(5, 2, 0x00FF00, 8.0, 3.0);
        Carre c2 = new Carre(10, 15, 0x0000FF, 2.5);
        Rectangle r2 = new Rectangle(0, 0, 0xFFFF00, 10.0, 1.0);

        System.out.println("--- Test des méthodes statiques getInstances() ---");

        // 1. Test de Figure.getInstances() (Point 4)
        Vector<Figure> toutesFigures = Figure.getInstances();
        System.out.println("\n1. Figure.getInstances() (Toutes les instances):");
        System.out.println("Nombre total d'instances créées : " + toutesFigures.size());
        toutesFigures.forEach(System.out::println);

// 2. CORRECTION : Utiliser Vector<Figure> comme type de la variable.
        // Puisque Carre.getInstances() retourne Vector<Figure>, nous devons l'utiliser.
        Vector<Figure> seulsCarres = Carre.getInstances();
        System.out.println("\n2. Carre.getInstances() (Seuls les Carrés):");
        System.out.println("Nombre de Carrés : " + seulsCarres.size());

        // Pour utiliser les propriétés spécifiques d'un Carre, vous devez caster lors de l'itération.
        for (Figure f : seulsCarres) {
            Carre c = (Carre) f;
            System.out.println(c);
        }

        // 3. CORRECTION : Utiliser Vector<Figure> comme type de la variable.
        Vector<Figure> seulsRectangles = Rectangle.getInstances();
        System.out.println("\n3. Rectangle.getInstances() (Seuls les Rectangles):");
        System.out.println("Nombre de Rectangles : " + seulsRectangles.size());

        // Pour utiliser les propriétés spécifiques d'un Rectangle, vous devez caster lors de l'itération.
        for (Figure f : seulsRectangles) {
            Rectangle r = (Rectangle) f;
            System.out.println(r);
        }
    }
}