public class CompteEpargne extends Compte {
    private static final double TAUX_INTERET = 0.06; // Taux de 6% (0.06)

    /**
     * Constructeur. Appelle le constructeur de la classe parente (Compte).
     */
    public CompteEpargne(double soldeInitial, Agence agence, Client proprietaire) {
        super(soldeInitial, agence, proprietaire);
    }

    /**
     * Dépose un montant sur le compte.
     */
    @Override
    public void deposer(double montant) {
        if (montant > 0) {
            setSolde(getSolde() + montant);
            System.out.println("DEPOT réussi sur Cpt Epargne " + getCode() + ". Montant: " + montant + " DH. Nouveau Solde: " + String.format("%.2f", getSolde()));
        }
    }

    /**
     * Retire un montant si le solde est suffisant (pas de découvert autorisé ici).
     * @return true si le retrait est effectué, false sinon.
     */
    @Override
    public boolean retirer(double montant) {
        if (montant > 0 && getSolde() >= montant) {
            setSolde(getSolde() - montant);
            System.out.println("RETRAIT réussi sur Cpt Epargne " + getCode() + ". Montant: " + montant + " DH. Nouveau Solde: " + String.format("%.2f", getSolde()));
            return true;
        } else {
            System.out.println("RETRAIT échoué sur Cpt Epargne " + getCode() + ". Solde insuffisant ou montant invalide.");
            return false;
        }
    }

    /**
     * Méthode spécifique pour mettre à jour le solde en tenant compte des intérêts.
     */
    public void calculerInteret() {
        double interets = getSolde() * TAUX_INTERET;
        setSolde(getSolde() + interets);
        System.out.println("Intérêts calculés et ajoutés sur Cpt Epargne " + getCode() + ". Montant: " + String.format("%.2f", interets) + " DH. Nouveau Solde: " + String.format("%.2f", getSolde()));
    }

    // Getters spécifiques demandés (même si le taux est statique)
    public double getTaux() { return TAUX_INTERET; }

    /**
     * Redéfinition de toString() pour inclure le taux.
     */
    @Override
    public String toString() {
        return "CompteEpargne [Code=" + getCode() +
                ", Solde=" + String.format("%.2f", getSolde()) + " DH, Taux=" + (TAUX_INTERET * 100) + "%]";
    }
}