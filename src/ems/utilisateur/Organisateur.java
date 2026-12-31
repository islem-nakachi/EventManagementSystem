package ems.utilisateur;

import java.util.ArrayList;
import java.util.List;

import ems.observateur.ObservateurEvenement;

/** Personne qui crée les événements. Elle est aussi prévenue des changements (Observer). */
public class Organisateur extends Utilisateur implements ObservateurEvenement {

    private final List<String> notifications = new ArrayList<>();

    public Organisateur(String nom, String email) {
        super(nom, email);
    }

    @Override
    public void mettreAJour(String message) {
        notifications.add(message);
        System.out.println("[Notification à l'organisateur " + nom + "] " + message);
    }

    public List<String> getNotifications() {
        return List.copyOf(notifications);
    }
}