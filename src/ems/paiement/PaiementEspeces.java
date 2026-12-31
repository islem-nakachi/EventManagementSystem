package ems.paiement;

import ems.reservation.Paiement;

/** Paiement en espèces : accepté si la somme donnée suffit. */
public class PaiementEspeces implements PaiementStrategy {

    private final double sommeDonnee;

    public PaiementEspeces(double sommeDonnee) {
        this.sommeDonnee = sommeDonnee;
    }

    @Override
    public Paiement payer(double montant) {
        boolean ok = sommeDonnee >= montant;
        if (ok)
            System.out.println("Espèces : " + montant + " payé, monnaie rendue : " + (sommeDonnee - montant));
        else
            System.out.println("Espèces : somme insuffisante (" + sommeDonnee + " < " + montant + ")");
        return new Paiement(montant, ok);
    }
}