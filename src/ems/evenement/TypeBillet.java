package ems.evenement;

/** Une catégorie de billet : Standard, VIP... avec son prix et ses places. */
public class TypeBillet {

    private String libelle;
    private double prix;
    private int places;   // places encore disponibles

    public TypeBillet(String libelle, double prix, int places) {
        if (prix < 0)
            throw new IllegalArgumentException("Le prix ne peut pas être négatif");
        if (places <= 0)
            throw new IllegalArgumentException("Le nombre de places doit être positif");
        this.libelle = libelle;
        this.prix = prix;
        this.places = places;
    }

    /** Retire des places quand quelqu'un réserve. */
    public void retirerPlaces(int quantite) {
        if (quantite <= 0)
            throw new IllegalArgumentException("Quantité invalide");
        if (quantite > places)
            throw new IllegalStateException("Plus assez de places (reste " + places + ")");
        places -= quantite;
    }

    public String getLibelle() { return libelle; }
    public double getPrix() { return prix; }
    public int getPlaces() { return places; }

    @Override
    public String toString() {
        return libelle + " - " + prix + " (" + places + " places)";
    }
}