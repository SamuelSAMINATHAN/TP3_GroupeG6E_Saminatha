/**
 * Classe principale pour tester l'application d'inventaire de la bibliothèque.
 */
public class Bibliotheque {

    public static void main(String[] args) {
        System.out.println("--- Démarrage de l'application Bibliothèque ---");

        // Création de quelques documents pour le test
        Livre livre1 = new Livre(101, "Le Seigneur des Anneaux", "J.R.R. Tolkien", 1200);
        Dictionnaire dico1 = new Dictionnaire(201, "Le Robert Illustré", "Français", 1);
        Livre livre2 = new Livre(102, "Fondation", "Isaac Asimov", 250);

        System.out.println("Documents créés:");
        // On affiche les documents créés (utilisation implicite de toString() de Q5)
        System.out.println(livre1);
        System.out.println(dico1);
        System.out.println(livre2);

        // Test des classes créées.
        System.out.println("\nTest unitaire (Livre): " + livre1.getTitre() + " par " + livre1.getAuteur());
        System.out.println("Test unitaire (Dictionnaire): " + dico1.getTitre() + " en " + dico1.getLangue());

        // --- Question 6 : Ajout des tests de ListeDeDocuments ---
        testerListeDeDocuments(livre1, dico1, livre2);
    }

    // La méthode de test pour la Question 6
    private static void testerListeDeDocuments(Livre l1, Dictionnaire d1, Livre l2) {
        System.out.println("\n--- Exécution des tests de ListeDeDocuments (Q6) ---");

        // 1. Création et ajout de documents
        ListeDeDocuments inventaire = new ListeDeDocuments();
        System.out.println("Inventaire vide créé.");

        inventaire.ajouterDocument(l1);
        inventaire.ajouterDocument(d1);
        inventaire.ajouterDocument(l2);

        // Ajout d'un document qui n'a pas d'auteur (pour tester getAuteur())
        Dictionnaire d2 = new Dictionnaire(202, "Oxford English Dictionary", "Anglais", 20);
        inventaire.ajouterDocument(d2);

        System.out.println("4 documents ajoutés à la liste.");

        // 2. Test de tousLesAuteurs() (Q4)
        System.out.println("\n--- Liste des documents et auteurs (Q4) ---");
        inventaire.tousLesAuteurs();

        // 3. Test de tousLesDocuments() (Q5)
        System.out.println("\n--- Liste complète des documents (Q5) ---");
        inventaire.tousLesDocuments();
    }
}