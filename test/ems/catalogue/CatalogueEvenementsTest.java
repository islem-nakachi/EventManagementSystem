package ems.catalogue;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

import ems.catalogue.CatalogueEvenements;
import ems.evenement.*;

class CatalogueEvenementsTest {

    private Evenement creer(String titre, boolean publier) {
        DetailsEvenement d = new DetailsEvenement.Builder()
                .titre(titre).date(LocalDate.of(2027, 4, 1)).build();
        Evenement ev = new EvenementEnLigne(d, "https://meet.ems/" + titre);
        ev.ajouterTypeBillet(new TypeBillet("Standard", 10, 50));
        if (publier) ev.publier();
        return ev;
    }

    @Test
    void leCatalogueNeMontreQueLesEvenementsPublies() {
        CatalogueEvenements cat = new CatalogueEvenements();
        cat.ajouter(creer("A", true));
        cat.ajouter(creer("B", false));   // brouillon : caché
        cat.ajouter(creer("C", true));

        List<String> titres = new ArrayList<>();
        for (Evenement ev : cat) {
            titres.add(ev.getDetails().getTitre());
        }
        assertEquals(List.of("A", "C"), titres);
    }

    @Test
    void unEvenementAnnuleDisparaitDuCatalogue() {
        CatalogueEvenements cat = new CatalogueEvenements();
        Evenement ev = creer("A", true);
        cat.ajouter(ev);
        ev.annuler();
        assertFalse(cat.iterator().hasNext());
    }

    @Test
    void nextSurCatalogueVideLanceUneErreur() {
        Iterator<Evenement> it = new CatalogueEvenements().iterator();
        assertThrows(NoSuchElementException.class, () -> it.next());
    }
}