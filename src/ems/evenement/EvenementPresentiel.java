package ems.evenement;

/** Un événement qui a lieu sur place, dans une salle. */
public class EvenementPresentiel extends Evenement {

    private String lieu;
    private int capacite;

    public EvenementPresentiel(DetailsEvenement details, String lieu, int capacite) {
        super(details);   // appelle le constructeur d'Evenement
        if (capacite <= 0)
            throw new IllegalArgumentException("La capacité doit être positive");
        this.lieu = lieu;
        this.capacite = capacite;
    }

    public String getLieu() { return lieu; }
    public int getCapacite() { return capacite; }

    @Override
    public String toString() {
        return super.toString() + " - Lieu : " + lieu + " (" + capacite + " places)";
    }
}