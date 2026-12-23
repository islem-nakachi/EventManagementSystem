package ems.evenement;

import java.util.ArrayList;
import java.util.List;

/** Classe abstraite : un événement sur place ou en ligne. */
public abstract class Evenement {

    private DetailsEvenement details;                              // Builder
    private StatutEvenement statut = StatutEvenement.BROUILLON;    // état de départ
    private List<TypeBillet> typesBillets = new ArrayList<>();     // composition 1..*

    // protected : seules les sous-classes (Presentiel, EnLigne) l'appellent
    protected Evenement(DetailsEvenement details) {
        this.details = details;
    }

    public void publier() {
        if (statut != StatutEvenement.BROUILLON)
            throw new IllegalStateException("Seul un brouillon peut être publié");
        if (typesBillets.isEmpty())
            throw new IllegalStateException("Ajoutez au moins un type de billet avant de publier");
        statut = StatutEvenement.PUBLIE;
    }

    public void annuler() {
        if (statut == StatutEvenement.ANNULE || statut == StatutEvenement.TERMINE)
            throw new IllegalStateException("Événement déjà " + statut);
        statut = StatutEvenement.ANNULE;
    }

    public boolean estReservable() {
        return statut == StatutEvenement.PUBLIE;
    }

    public void ajouterTypeBillet(TypeBillet t) {
        typesBillets.add(t);
    }

    public List<TypeBillet> getTypesBillets() {
        return List.copyOf(typesBillets);   // copie : on ne peut pas modifier la liste de l'extérieur
    }

    public DetailsEvenement getDetails() { return details; }
    public StatutEvenement getStatut() { return statut; }

    @Override
    public String toString() {
        return details + " [" + statut + "]";
    }
}