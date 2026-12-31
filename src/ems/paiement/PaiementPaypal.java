package ems.paiement;

import ems.reservation.Paiement;

/** Paiement PayPal : accepté si l'email du compte est valide. */
public class PaiementPaypal implements PaiementStrategy {

    private final String emailPaypal;

    public PaiementPaypal(String emailPaypal) {
        this.emailPaypal = emailPaypal;
    }

    @Override
    public Paiement payer(double montant) {
        boolean ok = emailPaypal != null && emailPaypal.contains("@");
        System.out.println("PayPal " + emailPaypal + " : " + montant + (ok ? " payé" : " REFUSÉ"));
        return new Paiement(montant, ok);
    }
}