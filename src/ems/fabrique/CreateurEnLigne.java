package ems.fabrique;

import ems.evenement.DetailsEvenement;
import ems.evenement.Evenement;
import ems.evenement.EvenementEnLigne;

/** Créateur concret : fabrique des événements EN LIGNE. */
public class CreateurEnLigne extends CreateurEvenement {

    private final String lienConnexion;

    public CreateurEnLigne(String lienConnexion) {
        this.lienConnexion = lienConnexion;
    }

    @Override
    protected Evenement creerEvenement(DetailsEvenement details) {
        return new EvenementEnLigne(details, lienConnexion);
    }
}