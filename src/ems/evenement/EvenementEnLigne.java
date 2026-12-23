package ems.evenement;

/** Un événement qui a lieu en ligne (visioconférence). */
public class EvenementEnLigne extends Evenement {

    private String lienConnexion;

    public EvenementEnLigne(DetailsEvenement details, String lienConnexion) {
        super(details);
        if (lienConnexion == null || lienConnexion.isBlank())
            throw new IllegalArgumentException("Le lien de connexion est obligatoire");
        this.lienConnexion = lienConnexion;
    }

    public String getLienConnexion() { return lienConnexion; }

    @Override
    public String toString() {
        return super.toString() + " - En ligne : " + lienConnexion;
    }
}