package ems.reservation;

import java.util.ArrayList;
import java.util.List;

import ems.evenement.TypeBillet;
import ems.utilisateur.Participant;

/** Une réservation : un participant réserve N places d'un type de billet. */
public class Reservation {

    private final Participant participant;          // association * -> 1
    private final TypeBillet typeBillet;            // association * -> 1
    private final int quantite;
    private final List<Billet> billets = new ArrayList<>();   // composition 1..*
    private Paiement paiement;                       // 0..1 : null tant que pas payé

    public Reservation(Participant participant, TypeBillet typeBillet, int quantite) {
        if (participant == null || typeBillet == null)
            throw new IllegalArgumentException("Participant et type de billet obligatoires");
        if (quantite <= 0)
            throw new IllegalArgumentException("La quantité doit être positive");
        this.participant = participant;
        this.typeBillet = typeBillet;
        this.quantite = quantite;
    }

    /** Prix total = prix du billet x quantité. */
    public double getMontantTotal() {
        return typeBillet.getPrix() * quantite;
    }

    /** Enregistre le paiement ; si accepté, crée un billet par place. */
    public void enregistrerPaiement(Paiement p) {
        if (paiement != null && paiement.isAccepte())
            throw new IllegalStateException("Réservation déjà payée");
        this.paiement = p;
        if (p.isAccepte()) {
            for (int i = 0; i < quantite; i++) {
                billets.add(new Billet());
            }
        }
    }

    public boolean estPayee() {
        return paiement != null && paiement.isAccepte();
    }

    public Participant getParticipant() { return participant; }
    public TypeBillet getTypeBillet() { return typeBillet; }
    public int getQuantite() { return quantite; }
    public Paiement getPaiement() { return paiement; }
    public List<Billet> getBillets() { return List.copyOf(billets); }

    @Override
    public String toString() {
        return "Réservation de " + participant.getNom() + " : " + quantite + " x "
                + typeBillet.getLibelle() + " = " + getMontantTotal()
                + (estPayee() ? " (payée)" : " (non payée)");
    }
}