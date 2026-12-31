package ems.fabrique;

import ems.evenement.DetailsEvenement;
import ems.evenement.Evenement;

/** Pattern 2 - Factory Method : le "Créateur" abstrait. */
public abstract class CreateurEvenement {

    /** LA Factory Method : chaque sous-classe décide quel événement créer. */
    protected abstract Evenement creerEvenement(DetailsEvenement details);

    /** Méthode utilisée par le reste du programme. */
    public Evenement nouvelEvenement(DetailsEvenement details) {
        Evenement ev = creerEvenement(details);   // Presentiel ou EnLigne ? on ne sait pas ici
        System.out.println("Événement créé : " + ev);
        return ev;
    }
}