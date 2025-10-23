import java.util.ArrayList;
import java.util.List;

public class Client {
    private String code;
    private String nom;
    private String prenom;
    private String adresse;
    private Agence agence;
    private List<Compte> comptes;

    /**
     * Constructeur de la classe Client.
     * Le code est auto-incrémenté et le client est associé à son agence.
     */
    public Client(String nom, String prenom, String adresse, Agence agence) {
        // Auto-incrémentation du code Client:1, Client:2, etc.
        this.code = IdentifiantGenerator.generateId(this.getClass().getSimpleName());
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.agence = agence;
        this.comptes = new ArrayList<>();

        // Association bidirectionnelle: ajout du client à la liste de l'agence
        this.agence.addClient(this);
    }

    // Fonction pour ajouter un compte (utilisée par le constructeur de Compte)
    public void addCompte(Compte compte) {
        this.comptes.add(compte);
    }

    // Getters
    public String getCode() { return code; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public Agence getAgence() { return agence; }
    public List<Compte> getComptes() { return comptes; }
    public int getNbComptes() { return comptes.size(); }

    /**
     * Redéfinition de toString() pour décrire le client.
     */
    @Override
    public String toString() {
        return "Client [Code=" + code + ", Nom='" + nom + " " + prenom +
                "', Adresse='" + adresse + "', Agence=" + agence.getNumero() +
                ", Nb Comptes=" + comptes.size() + "]";
    }
}