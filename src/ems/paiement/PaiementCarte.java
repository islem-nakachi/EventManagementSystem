package ems.paiement;

import ems.reservation.Paiement;

/** Paiement par carte bancaire : accepté si le numéro a 16 chiffres. */
public class PaiementCarte implements PaiementStrategy {

    private final String numeroCarte;

    public PaiementCarte(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }

    @Override
    public Paiement payer(double montant) {
        boolean ok = numeroCarte != null && numeroCarte.matches("\\d{16}");
        System.out.println("Carte **** " + (ok ? numeroCarte.substring(12) : "????")
                + " : " + montant + (ok ? " payé" : " REFUSÉ"));
        return new Paiement(montant, ok);
    }
}