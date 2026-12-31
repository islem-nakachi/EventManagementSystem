package ems.observateur;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ems.evenement.*;
import ems.utilisateur.Organisateur;
import ems.utilisateur.Participant;

class ObservateurTest {

    private Evenement ev;
    private Participant ali;
    private Organisateur sara;

    @BeforeEach
    void setUp() {
        DetailsEvenement d = new DetailsEvenement.Builder()
                .titre("Concert").date(LocalDate.of(2027, 5, 1)).build();
        ev = new EvenementPresentiel(d, "Théâtre", 300);
        ev.ajouterTypeBillet(new TypeBillet("Standard", 30, 300));
        ali = new Participant("Ali", "ali@mail.com");
        sara = new Organisateur("Sara", "sara@mail.com");
    }

    @Test
    void lesAbonnesSontPrevenusDeLAnnulation() {
        ev.abonner(ali);
        ev.abonner(sara);
        ev.annuler();
        assertEquals(1, ali.getNotifications().size());
        assertTrue(ali.getNotifications().get(0).contains("ANNULÉ"));
        assertEquals(1, sara.getNotifications().size());
    }

    @Test
    void unNonAbonneNEstPasPrevenu() {
        ev.abonner(sara);
        ev.publier();
        assertTrue(ali.getNotifications().isEmpty());
        assertEquals(1, sara.getNotifications().size());
    }

    @Test
    void apresDesabonnementPlusDeNotification() {
        ev.abonner(ali);
        ev.desabonner(ali);
        ev.annuler();
        assertTrue(ali.getNotifications().isEmpty());
    }

    @Test
    void onNePeutPasSAbonnerDeuxFois() {
        ev.abonner(ali);
        ev.abonner(ali);
        assertEquals(1, ev.getNombreObservateurs());
    }
}