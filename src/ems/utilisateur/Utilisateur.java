package ems.utilisateur;

/** Classe abstraite : ce qui est commun à tous les utilisateurs. */
public abstract class Utilisateur {

    // protected (#) : accessibles dans les sous-classes
    protected String nom;
    protected String email;

    protected Utilisateur(String nom, String email) {
        if (nom == null || nom.isBlank())
            throw new IllegalArgumentException("Le nom est obligatoire");
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Email invalide");
        this.nom = nom;
        this.email = email;
    }

    public String getNom() { return nom; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + nom + " <" + email + ">";
    }
}