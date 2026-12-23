package ems.evenement;

import java.time.LocalDate;

/** Pattern 5 - Builder : construire les détails d'un événement pas à pas. */
public class DetailsEvenement {

    // final = ne peut plus changer une fois construit
    private final String titre;
    private final String categorie;
    private final LocalDate date;
    private final String description;

    // Constructeur PRIVÉ : on est obligé de passer par le Builder
    private DetailsEvenement(Builder b) {
        this.titre = b.titre;
        this.categorie = b.categorie;
        this.date = b.date;
        this.description = b.description;
    }

    public String getTitre() { return titre; }
    public String getCategorie() { return categorie; }
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return titre + " (" + categorie + ") le " + date;
    }

    // ===== Le Builder : classe interne qui construit l'objet étape par étape =====
    public static class Builder {
        private String titre;
        private String categorie;
        private LocalDate date;
        private String description = "";   // facultatif : vide par défaut

        // Chaque méthode renvoie "this" pour pouvoir enchaîner les appels
        public Builder titre(String t)       { this.titre = t; return this; }
        public Builder categorie(String c)   { this.categorie = c; return this; }
        public Builder date(LocalDate d)     { this.date = d; return this; }
        public Builder description(String d) { this.description = d; return this; }

        // Dernière étape : vérifier puis créer l'objet
        public DetailsEvenement build() {
            if (titre == null || titre.isBlank())
                throw new IllegalStateException("Le titre est obligatoire");
            if (date == null)
                throw new IllegalStateException("La date est obligatoire");
            return new DetailsEvenement(this);
        }
    }
}