package ems.catalogue;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import ems.evenement.Evenement;
import ems.evenement.StatutEvenement;

/** Pattern 3 - Iterator : parcourir les événements PUBLIÉS sans exposer la liste. */
public class CatalogueEvenements implements Iterable<Evenement> {

    private final List<Evenement> evenements = new ArrayList<>();   // privée : jamais exposée

    public void ajouter(Evenement ev) {
        evenements.add(ev);
    }

    /** Renvoie NOTRE itérateur, qui saute les événements non publiés. */
    @Override
    public Iterator<Evenement> iterator() {
        return new IterateurPublies();
    }

    /** Classe interne : l'Iterator concret. */
    private class IterateurPublies implements Iterator<Evenement> {

        private int position = 0;

        @Override
        public boolean hasNext() {
            // avancer jusqu'au prochain événement publié
            while (position < evenements.size()
                    && evenements.get(position).getStatut() != StatutEvenement.PUBLIE) {
                position++;
            }
            return position < evenements.size();
        }

        @Override
        public Evenement next() {
            if (!hasNext())
                throw new NoSuchElementException("Plus d'événement publié");
            return evenements.get(position++);
        }
    }
}