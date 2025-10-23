import java.util.HashMap;
import java.util.Map;

/**
 * Utilité pour l'incrémentation automatique des identifiants (ID).
 * Utilise un Map pour stocker le compteur pour chaque classe.
 */
class IdentifiantGenerator {
    private static final Map<String, Integer> compteurs = new HashMap<>();

    /**
     * Génère l'identifiant unique pour une classe donnée.
     * @param className Le nom de la classe (ex: "Client", "Compte").
     * @return L'identifiant formaté (ex: "Client:1").
     */
    public static String generateId(String className) {
        int nextNumber = compteurs.getOrDefault(className, 0) + 1;
        compteurs.put(className, nextNumber);
        return className + ":" + nextNumber;
    }
}