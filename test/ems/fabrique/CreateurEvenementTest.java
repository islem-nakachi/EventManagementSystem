package ems.fabrique;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import ems.evenement.*;

class CreateurEvenementTest {

    private DetailsEvenement details() {
        return new DetailsEvenement.Builder()
                .titre("Conférence").date(LocalDate.of(2027, 3, 1)).build();
    }

    @Test
    void createurPresentielFabriqueUnEvenementPresentiel() {
        CreateurEvenement c = new CreateurPresentiel("Salle A", 100);
        Evenement ev = c.nouvelEvenement(details());
        assertInstanceOf(EvenementPresentiel.class, ev);
        assertEquals("Salle A", ((EvenementPresentiel) ev).getLieu());
    }

    @Test
    void createurEnLigneFabriqueUnEvenementEnLigne() {
        CreateurEvenement c = new CreateurEnLigne("https://meet.ems/conf");
        Evenement ev = c.nouvelEvenement(details());
        assertInstanceOf(EvenementEnLigne.class, ev);
    }

    @Test
    void unNouvelEvenementEstUnBrouillon() {
        Evenement ev = new CreateurEnLigne("https://meet.ems/x").nouvelEvenement(details());
        assertEquals(StatutEvenement.BROUILLON, ev.getStatut());
    }
}