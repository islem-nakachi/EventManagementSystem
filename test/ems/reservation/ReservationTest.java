package ems.reservation;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ems.evenement.TypeBillet;
import ems.utilisateur.Participant;

class ReservationTest {

    private Participant ali;
    private TypeBillet vip;

    @BeforeEach
    void setUp() {
        ali = new Participant("Ali", "ali@mail.com");
        vip = new TypeBillet("VIP", 50, 20);
    }

    @Test
    void montantTotalEgalPrixFoisQuantite() {
        Reservation r = new Reservation(ali, vip, 3);
        assertEquals(150.0, r.getMontantTotal());
    }

    @Test
    void paiementAccepteCreeUnBilletParPlace() {
        Reservation r = new Reservation(ali, vip, 3);
        r.enregistrerPaiement(new Paiement(150, true));
        assertTrue(r.estPayee());
        assertEquals(3, r.getBillets().size());
    }

    @Test
    void paiementRefusePasDeBillets() {
        Reservation r = new Reservation(ali, vip, 3);
        r.enregistrerPaiement(new Paiement(150, false));
        assertFalse(r.estPayee());
        assertTrue(r.getBillets().isEmpty());
    }

    @Test
    void onNePeutPasPayerDeuxFois() {
        Reservation r = new Reservation(ali, vip, 1);
        r.enregistrerPaiement(new Paiement(50, true));
        assertThrows(IllegalStateException.class,
                () -> r.enregistrerPaiement(new Paiement(50, true)));
    }

    @Test
    void quantiteZeroRefusee() {
        assertThrows(IllegalArgumentException.class, () -> new Reservation(ali, vip, 0));
    }

    @Test
    void emailInvalideRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Participant("Bob", "pas-un-email"));
    }
}