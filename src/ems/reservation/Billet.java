package ems.reservation;

import java.util.UUID;

/** Un billet = une place. Il a un code unique et ne sert qu'une fois. */
public class Billet {

    private final String code;
    private boolean utilise = false;

    public Billet() {
        this.code = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public void utiliser() {
        if (utilise)
            throw new IllegalStateException("Billet " + code + " déjà utilisé !");
        utilise = true;
    }

    public String getCode() { return code; }
    public boolean isUtilise() { return utilise; }

    @Override
    public String toString() {
        return "Billet " + code + (utilise ? " (utilisé)" : " (valide)");
    }
}