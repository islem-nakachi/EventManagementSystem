package ems.utilisateur;

import ems.reservation.Billet;

/** Personne qui vérifie les billets à l'entrée. */
public class AgentControle extends Utilisateur {

    public AgentControle(String nom, String email) {
        super(nom, email);
    }

    /** Vérifie un billet à l'entrée : true = entrée autorisée. */
    public boolean verifierBillet(Billet billet) {
        if (billet.isUtilise()) {
            System.out.println("REFUSÉ : " + billet.getCode() + " a déjà servi");
            return false;
        }
        billet.utiliser();
        System.out.println("OK : " + billet.getCode() + " - bienvenue !");
        return true;
    }
}