import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class ApplicationBancaire {

    public static void main(String[] args) {
        System.out.println("--- Démarrage de l'Application Bancaire ---");

        // a. Créer une seule agence bancaire.
        Agence agencePrincipale = new Agence("123 Rue de la Banque, Casablanca");
        System.out.println("\n✅ AGENCE CRÉÉE:");
        System.out.println(agencePrincipale);

        // b. Créer un tableau composé de 4 clients avec leurs comptes:
        Client[] clients = new Client[4];

        // Client 1: Compte d’épargne (solde = 1000dh)
        Client c1 = new Client("Dupont", "Alain", "Adresse C1", agencePrincipale);
        new CompteEpargne(1000.0, agencePrincipale, c1);
        clients[0] = c1;

        // Client 2: Compte payant (solde = 2500dh)
        Client c2 = new Client("Martin", "Sophie", "Adresse C2", agencePrincipale);
        new ComptePayant(2500.0, agencePrincipale, c2);
        clients[1] = c2;

        // Client 3: 2 comptes payants (soldes 0dh et 3000dh)
        Client c3 = new Client("Petit", "Marc", "Adresse C3", agencePrincipale);
        new ComptePayant(0.0, agencePrincipale, c3);
        new ComptePayant(3000.0, agencePrincipale, c3);
        clients[2] = c3;

        // Client 4: Compte d’épargne et compte payant (soldes 2300dh et 0dh)
        Client c4 = new Client("Leroy", "Julie", "Adresse C4", agencePrincipale);
        new CompteEpargne(2300.0, agencePrincipale, c4);
        new ComptePayant(0.0, agencePrincipale, c4);
        clients[3] = c4;

        System.out.println("\n✅ CLIENTS ET COMPTES CRÉÉS (Récapitulatif):");
        for(Client c : clients) {
            System.out.println("-> " + c);
            for(Compte cpt : c.getComptes()) {
                // Utilisation de la méthode toString() redéfinie pour afficher les détails du compte
                System.out.println("   " + cpt);
            }
        }

        // c. & d. Tester les opérations (déposer et retirer)
        System.out.println("\n--- 💰 TEST DES OPÉRATIONS BANCAIRES (Déposer/Retirer) ---");

        // Test Client 1 (Compte Epargne)
        System.out.println("\n--- Opérations Client " + c1.getCode() + " (Épargne) ---");
        CompteEpargne cptE1 = (CompteEpargne) c1.getComptes().get(0);
        cptE1.deposer(500.0);
        cptE1.retirer(200.0);
        cptE1.calculerInteret();

        // Test Client 3 (2 Comptes Payants)
        System.out.println("\n--- Opérations Client " + c3.getCode() + " (Payants) ---");
        ComptePayant cptP1_c3 = (ComptePayant) c3.getComptes().get(0); // Solde initial: 0 DH
        ComptePayant cptP2_c3 = (ComptePayant) c3.getComptes().get(1); // Solde initial: 3000 DH

        // Test dépôt sur Compte Payant (frais de 5dh appliqués)
        System.out.print("Cpt " + cptP1_c3.getCode() + " (Solde actuel: " + String.format("%.2f", cptP1_c3.getSolde()) + "): ");
        cptP1_c3.deposer(100.0); // Dépôt de 100 DH -> Solde devient 95.00 DH

        // Test retrait sur Compte Payant (frais de 5dh appliqués)
        System.out.print("Cpt " + cptP2_c3.getCode() + " (Solde actuel: " + String.format("%.2f", cptP2_c3.getSolde()) + "): ");
        cptP2_c3.retirer(500.0); // Retrait de 500 DH -> Solde devient 3000 - 500 - 5 = 2495.00 DH

        System.out.println("\n--- SOLDE FINAUX DE TOUS LES COMPTES ---");
        for(Compte cpt : agencePrincipale.getLesComptes()) {
            System.out.println(cpt);
        }
    }
}