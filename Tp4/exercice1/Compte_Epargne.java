package exercice1;

public class Compte_Epargne extends Compte {
    private double tauxInteret; // en pourcentage

    // Constructeur
    public Compte_Epargne(double soldeInitial, double tauxInteret) {
        super(soldeInitial);      // appel du constructeur de la classe parente
        this.tauxInteret = tauxInteret;
    }

    public void appliquerInterets() {
        double interets = solde * tauxInteret / 100.0;
        solde += interets;
        System.out.println("CompteEpargne #" + getNumero()
            + " : intérêts de " + interets);
    }

    @Override
    public void afficherDetails() {
        System.out.println("CompteEpargne #" + getNumero()
            + " — solde = " + solde
            + ", taux = " + tauxInteret + "%");
    }
}
