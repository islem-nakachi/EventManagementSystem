package ems.paiement;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ems.evenement.TypeBillet;
import ems.reservation.Reservation;
import ems.utilisateur.Participant;

class PaiementStrategyTest {

    private Reservation r;

    @BeforeEach
    void setUp() {
        r = new Reservation(new Participant("Ali", "ali@mail.com"),
                            new TypeBillet("VIP", 50, 20), 2);   // total = 100
    }

    @Test
    void payerParCarteValide() {
        r.setStrategie(new PaiementCarte("1234567812345678"));
        r.payer();
        assertTrue(r.estPayee());
        assertEquals(2, r.getBillets().size());
    }

    @Test
    void carteInvalideRefusee() {
        r.setStrategie(new PaiementCarte("1234"));
        r.payer();
        assertFalse(r.estPayee());
        assertTrue(r.getBillets().isEmpty());
    }

    @Test
    void payerParPaypal() {
        r.setStrategie(new PaiementPaypal("ali@paypal.com"));
        r.payer();
        assertTrue(r.estPayee());
    }

    @Test
    void especesInsuffisantesRefusees() {
        r.setStrategie(new PaiementEspeces(80));   // 80 < 100
        r.payer();
        assertFalse(r.estPayee());
    }

    @Test
    void payerSansStrategieLanceUneErreur() {
        assertThrows(IllegalStateException.class, () -> r.payer());
    }
}