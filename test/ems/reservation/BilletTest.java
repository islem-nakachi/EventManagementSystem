package ems.reservation;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import ems.utilisateur.AgentControle;

class BilletTest {

    @Test
    void unNouveauBilletEstValide() {
        Billet b = new Billet();
        assertFalse(b.isUtilise());
        assertEquals(8, b.getCode().length());
    }

    @Test
    void deuxBilletsOntDesCodesDifferents() {
        assertNotEquals(new Billet().getCode(), new Billet().getCode());
    }

    @Test
    void unBilletNeSertQuUneSeuleFois() {
        Billet b = new Billet();
        b.utiliser();
        assertTrue(b.isUtilise());
        assertThrows(IllegalStateException.class, () -> b.utiliser());
    }

    @Test
    void lAgentRefuseUnBilletDejaUtilise() {
        AgentControle agent = new AgentControle("Sami", "sami@mail.com");
        Billet b = new Billet();
        assertTrue(agent.verifierBillet(b));    // 1er passage : OK
        assertFalse(agent.verifierBillet(b));   // 2e passage : refusé
    }
}