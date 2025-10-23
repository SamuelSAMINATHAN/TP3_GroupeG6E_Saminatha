public class ComptePayant extends Compte {
    // Variable finale pour les frais d'opération, comme demandé dans l'énoncé (5dh)
    private static final double FRAIS_OPERATION = 5.0;

    /**
     * Constructeur. Appelle le constructeur de la classe parente (Compte).
     */
    public ComptePayant(double soldeInitial, Agence agence, Client proprietaire) {
        super(soldeInitial, agence, proprietaire);
    }

    /**
     * Dépose un montant et déduit les frais d'opération.
     */
    @Override
    public void deposer(double montant) {
        if (montant > 0) {
            double net = montant - FRAIS_OPERATION;
            setSolde(getSolde() + net);
            System.out.println("DEPOT effectué sur Cpt Payant " + getCode() +
                    " (Montant: " + montant + " DH, Frais: " + FRAIS_OPERATION + " DH). Solde: " + String.format("%.2f", getSolde()));
        }
    }

    /**
     * Retire un montant plus les frais d'opération.
     * Le découvert est autorisé par la logique d'implémentation (le solde peut devenir négatif).
     * @return true si l'opération est effectuée.
     */
    @Override
    public boolean retirer(double montant) {
        if (montant > 0) {
            double montantTotal = montant + FRAIS_OPERATION;
            setSolde(getSolde() - montantTotal);
            System.out.println("RETRAIT effectué sur Cpt Payant " + getCode() +
                    " (Retrait: " + montant + " DH, Frais: " + FRAIS_OPERATION + " DH). Nouveau Solde: " + String.format("%.2f", getSolde()));
            return true;
        }
        return false;
    }

    /**
     * Redéfinition de toString() pour inclure le montant des frais.
     */
    @Override
    public String toString() {
        return "ComptePayant [Code=" + getCode() +
                ", Solde=" + String.format("%.2f", getSolde()) +
                " DH, Frais Opération=" + FRAIS_OPERATION + " DH]";
    }
}