import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant une liste de tous les documents de la bibliothèque.
 */
public class ListeDeDocuments {
    // La liste de documents utilise le type Document pour le polymorphisme.
    private List<Document> documents;

    /**
     * Constructeur : crée une liste vide de documents.
     */
    public ListeDeDocuments() {
        this.documents = new ArrayList<>();
    }

    // Fonction pour ajouter un document.
    public void ajouterDocument(Document doc) {
        this.documents.add(doc);
    }

    // --- Question 4 : Méthode tousLesAuteurs() ---

    /**
     * Affiche la liste des numéros des documents avec leur éventuel auteur.
     */
    public void tousLesAuteurs() {
        System.out.println("--- Numéros et Auteurs ---");
        for (Document doc : documents) {
            String auteur = doc.getAuteur(); // Polymorphisme: appelle la méthode du bon type (Livre/Dictionnaire)
            String afficheAuteur = (auteur != null && !auteur.isEmpty()) ? auteur : "N/A";

            System.out.println(
                    "N° " + doc.getNumeroEnregistrement() +
                            " (" + doc.getClass().getSimpleName() +
                            ") | Auteur: " + afficheAuteur
            );
        }
    }

    // --- Question 5 : Méthode tousLesDocuments() ---

    /**
     * Affiche la description complète de tous les documents en utilisant toString().
     */
    public void tousLesDocuments() {
        System.out.println("--- Description Complète des Documents ---");
        for (Document doc : documents) {
            // Utilisation implicite de la méthode toString() redéfinie.
            System.out.println(doc);
        }
    }
}