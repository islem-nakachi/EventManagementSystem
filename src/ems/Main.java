package ems;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ems.catalogue.CatalogueEvenements;
import ems.config.Configuration;
import ems.evenement.*;
import ems.facade.ReservationFacade;
import ems.fabrique.*;
import ems.paiement.*;
import ems.reservation.*;
import ems.utilisateur.*;

/** Le menu de l'application (console). */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final CatalogueEvenements catalogue = new CatalogueEvenements();
    private static final List<Evenement> tousLesEvenements = new ArrayList<>();
    private static final List<Reservation> reservations = new ArrayList<>();
    private static final ReservationFacade facade = new ReservationFacade();
    private static final Organisateur organisateur = new Organisateur("Sara", "sara@ems.tn");
    private static final AgentControle agent = new AgentControle("Sami", "sami@ems.tn");
    private static Participant participant;

    public static void main(String[] args) {
        Configuration cfg = Configuration.getInstance();
        System.out.println("===== " + cfg.getNomApplication() + " =====");
        chargerDonneesDemo();
        participant = creerParticipant();

        int choix;
        do {
            System.out.println("\n----------- MENU -----------");
            System.out.println("1. Voir le catalogue");
            System.out.println("2. Créer un événement (organisateur)");
            System.out.println("3. Réserver des places");
            System.out.println("4. Mes réservations et billets");
            System.out.println("5. Contrôler un billet (agent)");
            System.out.println("6. Annuler un événement (organisateur)");
            System.out.println("0. Quitter");
            choix = lireEntier("Votre choix : ");

            try {
                switch (choix) {
                    case 1 -> afficherCatalogue();
                    case 2 -> creerEvenement();
                    case 3 -> reserver();
                    case 4 -> afficherMesReservations();
                    case 5 -> controlerBillet();
                    case 6 -> annulerEvenement();
                    case 0 -> System.out.println("Au revoir !");
                    default -> System.out.println("Choix invalide");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        } while (choix != 0);
    }

    // ================= Les actions du menu =================

    /** 1. Affiche les événements publiés (Iterator) et les renvoie numérotés. */
    private static List<Evenement> afficherCatalogue() {
        List<Evenement> publies = new ArrayList<>();
        System.out.println("\n--- Catalogue ---");
        for (Evenement ev : catalogue) {
            publies.add(ev);
            System.out.println(publies.size() + ". " + ev);
            for (TypeBillet t : ev.getTypesBillets()) {
                System.out.println("      - " + t);
            }
        }
        if (publies.isEmpty()) System.out.println("Aucun événement publié.");
        return publies;
    }

    /** 2. Builder + Factory Method + Observer. */
    private static void creerEvenement() {
        System.out.println("\n--- Nouvel événement ---");
        String titre = lireTexte("Titre : ");
        String categorie = lireTexte("Catégorie : ");
        LocalDate date = lireDate("Date (AAAA-MM-JJ) : ");

        DetailsEvenement details = new DetailsEvenement.Builder()
                .titre(titre).categorie(categorie).date(date).build();

        int type = lireEntier("Type : 1 = sur place, 2 = en ligne : ");
        CreateurEvenement createur;
        if (type == 1) {
            String lieu = lireTexte("Lieu : ");
            int capacite = lireEntier("Capacité : ");
            createur = new CreateurPresentiel(lieu, capacite);
        } else {
            createur = new CreateurEnLigne(lireTexte("Lien de connexion : "));
        }
        Evenement ev = createur.nouvelEvenement(details);

        String libelle = lireTexte("Nom du type de billet (ex. Standard) : ");
        double prix = lireDouble("Prix : ");
        int places = lireEntier("Nombre de places : ");
        ev.ajouterTypeBillet(new TypeBillet(libelle, prix, places));

        ev.abonner(organisateur);
        ev.publier();
        catalogue.ajouter(ev);
        tousLesEvenements.add(ev);
    }

    /** 3. Facade : réserver en un seul appel. */
    private static void reserver() {
        List<Evenement> publies = afficherCatalogue();
        if (publies.isEmpty()) return;

        Evenement ev = publies.get(lireChoix("Numéro de l'événement : ", publies.size()) - 1);

        List<TypeBillet> types = ev.getTypesBillets();
        for (int i = 0; i < types.size(); i++) {
            System.out.println((i + 1) + ". " + types.get(i));
        }
        TypeBillet t = types.get(lireChoix("Type de billet : ", types.size()) - 1);
        int quantite = lireEntier("Nombre de places : ");

        PaiementStrategy paiement = choisirPaiement();
        Reservation r = facade.reserver(ev, participant, t, quantite, paiement);
        if (r.estPayee()) {
            reservations.add(r);
            for (Billet b : r.getBillets()) {
                System.out.println("   Votre billet : " + b.getCode());
            }
        }
    }

    /** 4. Liste des réservations du participant. */
    private static void afficherMesReservations() {
        System.out.println("\n--- Mes réservations ---");
        if (reservations.isEmpty()) System.out.println("Aucune réservation.");
        for (Reservation r : reservations) {
            System.out.println(r);
            for (Billet b : r.getBillets()) {
                System.out.println("   " + b);
            }
        }
        System.out.println("Notifications reçues : " + participant.getNotifications());
    }

    /** 5. L'agent tape le code d'un billet. */
    private static void controlerBillet() {
        String code = lireTexte("Code du billet : ").trim();
        for (Reservation r : reservations) {
            for (Billet b : r.getBillets()) {
                if (b.getCode().equalsIgnoreCase(code)) {
                    agent.verifierBillet(b);
                    return;
                }
            }
        }
        System.out.println("REFUSÉ : billet inconnu");
    }

    /** 6. Annuler : les abonnés sont prévenus (Observer). */
    private static void annulerEvenement() {
        System.out.println("\n--- Tous les événements ---");
        for (int i = 0; i < tousLesEvenements.size(); i++) {
            System.out.println((i + 1) + ". " + tousLesEvenements.get(i));
        }
        int n = lireChoix("Numéro à annuler : ", tousLesEvenements.size());
        tousLesEvenements.get(n - 1).annuler();
    }

    // ================= Aides =================

    private static PaiementStrategy choisirPaiement() {
        int m = lireEntier("Paiement : 1 = carte, 2 = PayPal, 3 = espèces : ");
        return switch (m) {
            case 1 -> new PaiementCarte(lireTexte("Numéro de carte (16 chiffres) : "));
            case 2 -> new PaiementPaypal(lireTexte("Email PayPal : "));
            default -> new PaiementEspeces(lireDouble("Somme donnée : "));
        };
    }

    private static Participant creerParticipant() {
        while (true) {
            try {
                String nom = lireTexte("\nVotre nom : ");
                String email = lireTexte("Votre email : ");
                return new Participant(nom, email);
            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private static void chargerDonneesDemo() {
        DetailsEvenement d1 = new DetailsEvenement.Builder()
                .titre("Conférence Java").categorie("Tech")
                .date(LocalDate.of(2027, 1, 15)).build();
        Evenement conf = new CreateurPresentiel("Salle A", 100).nouvelEvenement(d1);
        conf.ajouterTypeBillet(new TypeBillet("Standard", 20, 80));
        conf.ajouterTypeBillet(new TypeBillet("VIP", 50, 20));

        DetailsEvenement d2 = new DetailsEvenement.Builder()
                .titre("Webinaire Design Patterns").categorie("Formation")
                .date(LocalDate.of(2027, 2, 10)).build();
        Evenement web = new CreateurEnLigne("https://meet.ems/dp").nouvelEvenement(d2);
        web.ajouterTypeBillet(new TypeBillet("Standard", 10, 200));

        for (Evenement ev : List.of(conf, web)) {
            ev.abonner(organisateur);
            ev.publier();
            catalogue.ajouter(ev);
            tousLesEvenements.add(ev);
        }
    }

    private static String lireTexte(String message) {
        String s;
        do {
            System.out.print(message);
            s = sc.nextLine();
        } while (s.isBlank());
        return s;
    }

    private static int lireEntier(String message) {
        while (true) {
            try {
                return Integer.parseInt(lireTexte(message).trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrez un nombre entier.");
            }
        }
    }

    private static double lireDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(lireTexte(message).trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Entrez un nombre.");
            }
        }
    }

    private static int lireChoix(String message, int max) {
        while (true) {
            int n = lireEntier(message);
            if (n >= 1 && n <= max) return n;
            System.out.println("Choisissez entre 1 et " + max + ".");
        }
    }

    private static LocalDate lireDate(String message) {
        while (true) {
            try {
                return LocalDate.parse(lireTexte(message).trim());
            } catch (DateTimeParseException e) {
                System.out.println("Format attendu : 2027-03-25");
            }
        }
    }
}