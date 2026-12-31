package ems.facade;

import ems.config.Configuration;
import ems.evenement.Evenement;
import ems.evenement.TypeBillet;
import ems.paiement.PaiementStrategy;
import ems.reservation.Reservation;
import ems.utilisateur.Participant;

/** Pattern 7 - Facade : réserver en UN SEUL appel. */
public class ReservationFacade {

    private final String devise = Configuration.getInstance().getDevise();   // Singleton

    /**
     * Fait toute la réservation :
     * 1. vérifier l'événement  2. vérifier les places  3. créer la réservation
     * 4. payer (Strategy)      5. retirer les places   6. abonner le participant (Observer)
     */
    public Reservation reserver(Evenement evenement, Participant participant,
                                TypeBillet typeBillet, int quantite,
                                PaiementStrategy moyenPaiement) {

        // 1. L'événement doit être publié
        if (!evenement.estReservable())
            throw new IllegalStateException("Cet événement n'est pas ouvert à la réservation");

        // 2. Le type de billet doit appartenir à l'événement et avoir assez de places
        if (!evenement.getTypesBillets().contains(typeBillet))
            throw new IllegalArgumentException("Ce type de billet n'appartient pas à cet événement");
        if (typeBillet.getPlaces() < quantite)
            throw new IllegalStateException("Plus assez de places (reste " + typeBillet.getPlaces() + ")");

        // 3. Créer la réservation
        Reservation r = new Reservation(participant, typeBillet, quantite);

        // 4. Payer avec la stratégie choisie
        r.setStrategie(moyenPaiement);
        r.payer();

        // 5 et 6. Seulement si le paiement est accepté
        if (r.estPayee()) {
            typeBillet.retirerPlaces(quantite);
            evenement.abonner(participant);
            System.out.println("Réservation confirmée : " + r.getMontantTotal() + " " + devise
                    + ", " + r.getBillets().size() + " billet(s) envoyé(s) à " + participant.getEmail());
        } else {
            System.out.println("Paiement refusé : aucune place réservée");
        }
        return r;
    }
}