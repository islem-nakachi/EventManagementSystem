package ems.reservation;

/** Le résultat d'un paiement : le montant payé et s'il a été accepté. */
public class Paiement {

    private final double montant;
    private final boolean accepte;

    public Paiement(double montant, boolean accepte) {
        if (montant < 0)
            throw new IllegalArgumentException("Montant négatif");
        this.montant = montant;
        this.accepte = accepte;
    }

    public double getMontant() { return montant; }
    public boolean isAccepte() { return accepte; }

    @Override
    public String toString() {
        return "Paiement de " + montant + (accepte ? " accepté" : " refusé");
    }
}