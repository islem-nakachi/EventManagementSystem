package ems.config;

/** Pattern 1 - Singleton : une seule configuration pour toute l'application. */
public final class Configuration {

    // L'unique objet Configuration (static = partagé par toute l'application)
    private static Configuration instance;

    private String nomApplication = "Event Management System";
    private String devise = "TND";

    // Constructeur privé : personne ne peut faire "new Configuration()"
    private Configuration() { }

    // Seule façon d'obtenir la configuration
    public static synchronized Configuration getInstance() {
        if (instance == null) {              // 1re fois : on la crée
            instance = new Configuration();
        }
        return instance;                     // ensuite : toujours la même
    }

    public String getNomApplication() { return nomApplication; }
    public String getDevise() { return devise; }
}