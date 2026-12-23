package ems;

import java.time.LocalDate;
import ems.evenement.*;

public class Main {
    public static void main(String[] args) {
        DetailsEvenement d = new DetailsEvenement.Builder()
                .titre("Conférence Java").categorie("Tech")
                .date(LocalDate.of(2027, 1, 15)).build();

        Evenement ev = new EvenementPresentiel(d, "Salle A", 100);
        System.out.println(ev);

        ev.ajouterTypeBillet(new TypeBillet("Standard", 20, 80));
        ev.ajouterTypeBillet(new TypeBillet("VIP", 50, 20));

        ev.publier();
        System.out.println(ev);
        System.out.println("Billets : " + ev.getTypesBillets());
    }
}