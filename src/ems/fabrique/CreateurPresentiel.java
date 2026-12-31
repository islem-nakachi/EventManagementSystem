package ems.fabrique;

import ems.evenement.DetailsEvenement;
import ems.evenement.Evenement;
import ems.evenement.EvenementPresentiel;

/** Créateur concret : fabrique des événements SUR PLACE. */
public class CreateurPresentiel extends CreateurEvenement {

    private final String lieu;
    private final int capacite;

    public CreateurPresentiel(String lieu, int capacite) {
        this.lieu = lieu;
        this.capacite = capacite;
    }

    @Override
    protected Evenement creerEvenement(DetailsEvenement details) {
        return new EvenementPresentiel(details, lieu, capacite);
    }
}