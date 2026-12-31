package ems.utilisateur;

import java.util.ArrayList;
import java.util.List;

import ems.observateur.ObservateurEvenement;

/** Personne qui réserve des places. Elle est prévenue des changements (Observer). */
public class Participant extends Utilisateur implements ObservateurEvenement {

    private final List<String> notifications = new ArrayList<>();

    public Participant(String nom, String email) {
        super(nom, email);
    }

    @Override
    public void mettreAJour(String message) {
        notifications.add(message);
        System.out.println("[Notification à " + nom + "] " + message);
    }

    public List<String> getNotifications() {
        return List.copyOf(notifications);
    }
}