package ems.evenement;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TypeBilletTest {

    @Test
    void retirerDesPlaces() {
        TypeBillet t = new TypeBillet("VIP", 50, 20);
        t.retirerPlaces(3);
        assertEquals(17, t.getPlaces());
    }

    @Test
    void onNePeutPasRetirerPlusQueLesPlacesRestantes() {
        TypeBillet t = new TypeBillet("VIP", 50, 2);
        assertThrows(IllegalStateException.class, () -> t.retirerPlaces(5));
        assertEquals(2, t.getPlaces());   // rien n'a été retiré
    }

    @Test
    void prixNegatifRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new TypeBillet("X", -10, 5));
    }
}