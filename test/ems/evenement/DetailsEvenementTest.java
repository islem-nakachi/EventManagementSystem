package ems.evenement;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class DetailsEvenementTest {

    @Test
    void builderConstruitLesDetails() {
        DetailsEvenement d = new DetailsEvenement.Builder()
                .titre("Conférence Java")
                .categorie("Tech")
                .date(LocalDate.of(2026, 12, 20))
                .build();

        assertEquals("Conférence Java", d.getTitre());
        assertEquals("Tech", d.getCategorie());
        assertEquals(LocalDate.of(2026, 12, 20), d.getDate());
    }

    @Test
    void laDescriptionEstFacultative() {
        DetailsEvenement d = new DetailsEvenement.Builder()
                .titre("Atelier")
                .date(LocalDate.of(2027, 1, 10))
                .build();                         // pas de description

        assertEquals("", d.getDescription());     // vide par défaut
    }

    @Test
    void builderRefuseSansTitre() {
        assertThrows(IllegalStateException.class, () ->
                new DetailsEvenement.Builder()
                        .date(LocalDate.now())
                        .build());
    }

    @Test
    void builderRefuseSansDate() {
        assertThrows(IllegalStateException.class, () ->
                new DetailsEvenement.Builder()
                        .titre("Concert")
                        .build());
    }
}