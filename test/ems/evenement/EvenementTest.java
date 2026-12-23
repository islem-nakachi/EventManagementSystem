package ems.evenement;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EvenementTest {

    private Evenement ev;

    @BeforeEach   // exécuté AVANT chaque test : chaque test part d'un événement neuf
    void setUp() {
        DetailsEvenement d = new DetailsEvenement.Builder()
                .titre("Conférence Java").categorie("Tech")
                .date(LocalDate.of(2027, 1, 15)).build();
        ev = new EvenementPresentiel(d, "Salle A", 100);
    }

    @Test
    void unNouvelEvenementEstUnBrouillon() {
        assertEquals(StatutEvenement.BROUILLON, ev.getStatut());
        assertFalse(ev.estReservable());
    }

    @Test
    void publierAvecBilletsLeRendReservable() {
        ev.ajouterTypeBillet(new TypeBillet("Standard", 20, 80));
        ev.publier();
        assertEquals(StatutEvenement.PUBLIE, ev.getStatut());
        assertTrue(ev.estReservable());
    }

    @Test
    void onNePeutPasPublierSansBillet() {
        assertThrows(IllegalStateException.class, () -> ev.publier());
    }

    @Test
    void annulerUnEvenement() {
        ev.annuler();
        assertEquals(StatutEvenement.ANNULE, ev.getStatut());
        assertFalse(ev.estReservable());
    }

    @Test
    void onNePeutPasPublierUnEvenementAnnule() {
        ev.ajouterTypeBillet(new TypeBillet("Standard", 20, 80));
        ev.annuler();
        assertThrows(IllegalStateException.class, () -> ev.publier());
    }

    @Test
    void onNePeutPasModifierLaListeDeBilletsDeLExterieur() {
        assertThrows(UnsupportedOperationException.class,
                () -> ev.getTypesBillets().add(new TypeBillet("Pirate", 0, 1)));
    }

    @Test
    void evenementEnLigneSansLienEstRefuse() {
        DetailsEvenement d = new DetailsEvenement.Builder()
                .titre("Webinaire").date(LocalDate.of(2027, 2, 1)).build();
        assertThrows(IllegalArgumentException.class, () -> new EvenementEnLigne(d, ""));
    }
}