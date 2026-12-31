package ems.observateur;

/** Pattern 6 - Observer : tous ceux qui veulent être prévenus d'un changement. */
public interface ObservateurEvenement {
    void mettreAJour(String message);
}