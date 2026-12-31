package ems.facade;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ems.evenement.*;
import ems.paiement.*;
import ems.reservation.Reservation;
import ems.utilisateur.Participant;

class ReservationFacadeTest {

    private ReservationFacade facade;
    private Evenement conf;
    private TypeBillet vip;
    private Participant ali;

    @BeforeEach
    void setUp() {
        facade = new ReservationFacade();
        DetailsEvenement d = new DetailsEvenement.Builder()
                .titre("Conférence Java").date(LocalDate.of(2027, 1, 15)).build();
        conf = new EvenementPresentiel(d, "Salle A", 100);
        vip = new TypeBillet("VIP", 50, 5);
        conf.ajouterTypeBillet(vip);
        conf.publier();
        ali = new Participant("Ali", "ali@mail.com");
    }

    @Test
    void reservationCompleteEnUnSeulAppel() {
        Reservation r = facade.reserver(conf, ali, vip, 2, new PaiementCarte("1234567812345678"));
        assertTrue(r.estPayee());
        assertEquals(2, r.getBillets().size());   // billets reçus
        assertEquals(3, vip.getPlaces());         // 5 - 2 places
    }

    @Test
    void leParticipantEstAbonneApresSaReservation() {
        facade.reserver(conf, ali, vip, 1, new PaiementPaypal("ali@paypal.com"));
        conf.annuler();
        assertEquals(1, ali.getNotifications().size());   // il est prévenu de l'annulation
    }

    @Test
    void paiementRefuseNeRetirePasDePlaces() {
        Reservation r = facade.reserver(conf, ali, vip, 2, new PaiementEspeces(10));
        assertFalse(r.estPayee());
        assertEquals(5, vip.getPlaces());   // rien n'a changé
    }

    @Test
    void impossibleDeReserverPlusQueLesPlacesRestantes() {
        assertThrows(IllegalStateException.class,
                () -> facade.reserver(conf, ali, vip, 10, new PaiementCarte("1234567812345678")));
    }

    @Test
    void impossibleDeReserverUnEvenementAnnule() {
        conf.annuler();
        assertThrows(IllegalStateException.class,
                () -> facade.reserver(conf, ali, vip, 1, new PaiementCarte("1234567812345678")));
    }

    @Test
    void impossibleDeReserverUnBilletDUnAutreEvenement() {
        TypeBillet autre = new TypeBillet("Autre", 5, 10);
        assertThrows(IllegalArgumentException.class,
                () -> facade.reserver(conf, ali, autre, 1, new PaiementCarte("1234567812345678")));
    }
}