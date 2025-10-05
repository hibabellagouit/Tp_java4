package exercice1;


public class Compte_courant extends Compte {
    private double decouvertAutorise; // limite du découvert autorisé

    // Constructeur
    public Compte_courant(double soldeInitial, double decouvertAutorise) {
        super(soldeInitial);           // appel du constructeur de la classe parente
        this.decouvertAutorise = decouvertAutorise;
    }

    /** Retrait autorisé jusqu'à la limite de découvert */
    @Override
    public void retirer(double montant) {
        if (montant > 0 && solde + decouvertAutorise >= montant) {
            solde -= montant;
            System.out.println("CompteCourant #" + getNumero()
                + " : retrait de " + montant);
        } else {
            System.out.println("CompteCourant #" + getNumero()
                + " : retrait impossible (découvert max dépassé)");
        }
    }

    @Override
    public void afficherDetails() {
        System.out.println("CompteCourant #" + getNumero()
            + " — solde = " + solde
            + ", découvert autorisé = " + decouvertAutorise);
    }
}
