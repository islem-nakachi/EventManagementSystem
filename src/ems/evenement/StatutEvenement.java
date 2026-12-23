package ems.evenement;

/** Les étapes de la vie d'un événement. */
public enum StatutEvenement {
    BROUILLON,   // créé, pas encore visible
    PUBLIE,      // visible, on peut réserver
    ANNULE,      // annulé par l'organisateur
    TERMINE      // la date est passée
}