public abstract class Compte {
    private String code;
    private double solde;
    private Agence agence;
    private Client proprietaire;

    /**
     * Constructeur de la classe Compte.
     * Le code est auto-incrémenté. Le compte est associé au client et à l'agence.
     */
    public Compte(double soldeInitial, Agence agence, Client proprietaire) {
        // Auto-incrémentation du code Compte:1, Compte:2...
        // On utilise getSuperclass().getSimpleName() pour forcer le nom "Compte"
        this.code = IdentifiantGenerator.generateId(this.getClass().getSuperclass().getSimpleName());
        this.solde = soldeInitial;
        this.agence = agence;
        this.proprietaire = proprietaire;

        // Association bidirectionnelle
        this.agence.addCompte(this);
        this.proprietaire.addCompte(this);
    }

    // Méthodes abstraites à implémenter par les sous-classes (CompteEpargne, ComptePayant)
    public abstract void deposer(double montant);
    public abstract boolean retirer(double montant);

    // Getters
    public String getCode() { return code; }
    public double getSolde() { return solde; }
    public Agence getAgence() { return agence; }
    public Client getProprietaire() { return proprietaire; }

    // Setter (protégé pour n'être utilisé que par les sous-classes)
    protected void setSolde(double nouveauSolde) {
        this.solde = nouveauSolde;
    }

    /**
     * Redéfinition de toString() pour décrire le compte.
     */
    @Override
    public String toString() {
        return "Compte [Code=" + code + ", Solde=" + String.format("%.2f", solde) + " DH, Propriétaire=" + proprietaire.getCode() + "]";
    }
}