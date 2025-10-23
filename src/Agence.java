import java.util.ArrayList;
import java.util.List;

public class Agence {
    private String numero;
    private String adresse;
    private List<Client> lesClients;
    private List<Compte> lesComptes;

    /**
     * Constructeur de la classe Agence.
     * Le numéro est auto-incrémenté via IdentifiantGenerator.
     * @param adresse L'adresse physique de l'agence.
     */
    public Agence(String adresse) {
        // Utilisation de getSimpleName() pour obtenir "Agence"
        this.numero = IdentifiantGenerator.generateId(this.getClass().getSimpleName());
        this.adresse = adresse;
        this.lesClients = new ArrayList<>();
        this.lesComptes = new ArrayList<>();
    }

    // Fonctions d'ajout (pour l'association bidirectionnelle)
    public void addClient(Client client) {
        this.lesClients.add(client);
    }

    public void addCompte(Compte compte) {
        this.lesComptes.add(compte);
    }

    // Getters
    public String getNumero() { return numero; }
    public String getAdresse() { return adresse; }
    public int getNbClients() { return lesClients.size(); }
    public int getNbComptes() { return lesComptes.size(); }
    public List<Client> getLesClients() { return lesClients; }
    public List<Compte> getLesComptes() { return lesComptes; }

    /**
     * Redéfinition de toString() pour une description complète.
     */
    @Override
    public String toString() {
        return "Agence [N°=" + numero +
                ", Adresse='" + adresse +
                "', Clients=" + lesClients.size() +
                ", Comptes=" + lesComptes.size() + "]";
    }
}