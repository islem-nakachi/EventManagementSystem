package ems.paiement;

import ems.reservation.Paiement;

/** Pattern 4 - Strategy : l'interface commune à tous les moyens de paiement. */
public interface PaiementStrategy {
    Paiement payer(double montant);
}