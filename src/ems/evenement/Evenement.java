package ems.evenement;

import java.util.ArrayList;
import java.util.List;

import ems.observateur.ObservateurEvenement;

/** Classe abstraite : un événement sur place ou en ligne. C'est le "sujet" observé. */
public abstract class Evenement {

    private DetailsEvenement details;                                    // Builder
    private StatutEvenement statut = StatutEvenement.BROUILLON;          // état de départ
    private List<TypeBillet> typesBillets = new ArrayList<>();           // composition 1..*
    private List<ObservateurEvenement> observateurs = new ArrayList<>(); // Observer

    protected Evenement(DetailsEvenement details) {
        this.details = details;
    }

    // ===== Observer =====
    public void abonner(ObservateurEvenement o) {
        if (!observateurs.contains(o)) observateurs.add(o);
    }

    public void desabonner(ObservateurEvenement o) {
        observateurs.remove(o);
    }

    private void notifier(String message) {
        for (ObservateurEvenement o : observateurs) {
            o.mettreAJour(message);
        }
    }

    // ===== Cycle de vie =====
    public void publier() {
        if (statut != StatutEvenement.BROUILLON)
            throw new IllegalStateException("Seul un brouillon peut être publié");
        if (typesBillets.isEmpty())
            throw new IllegalStateException("Ajoutez au moins un type de billet avant de publier");
        statut = StatutEvenement.PUBLIE;
        notifier("L'événement « " + details.getTitre() + " » est publié");
    }

    public void annuler() {
        if (statut == StatutEvenement.ANNULE || statut == StatutEvenement.TERMINE)
            throw new IllegalStateException("Événement déjà " + statut);
        statut = StatutEvenement.ANNULE;
        notifier("L'événement « " + details.getTitre() + " » est ANNULÉ");
    }

    public boolean estReservable() {
        return statut == StatutEvenement.PUBLIE;
    }

    // ===== Billets =====
    public void ajouterTypeBillet(TypeBillet t) {
        typesBillets.add(t);
    }

    public List<TypeBillet> getTypesBillets() {
        return List.copyOf(typesBillets);
    }

    public DetailsEvenement getDetails() { return details; }
    public StatutEvenement getStatut() { return statut; }
    public int getNombreObservateurs() { return observateurs.size(); }

    @Override
    public String toString() {
        return details + " [" + statut + "]";
    }
}