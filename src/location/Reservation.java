package location;

// Classe Reservation
// Composition : une reservation CONTIENT un Client et une Voiture
public class Reservation {

    // Prix des services supplementaires (par jour)
    // static : partage par toutes les reservations
    // final  : constante, on ne peut pas la modifier
    public static final double PRIX_ASSURANCE = 20;
    public static final double PRIX_GPS = 10;
    public static final double PRIX_CONDUCTEUR = 15;
    public static final double PRIX_SIEGE_BEBE = 8;

    private int numero;
    private Client client;
    private Voiture voiture;
    private int duree;           // nombre de jours

    // Services choisis (true = coche)
    private boolean assurance;
    private boolean gps;
    private boolean conducteur;
    private boolean siegeBebe;

    public Reservation(int numero, Client client, Voiture voiture, int duree,
                       boolean assurance, boolean gps, boolean conducteur, boolean siegeBebe) {
        this.numero = numero;
        this.client = client;
        this.voiture = voiture;
        this.duree = duree;
        this.assurance = assurance;
        this.gps = gps;
        this.conducteur = conducteur;
        this.siegeBebe = siegeBebe;
    }

    // ---------- Calculs ----------

    // Montant de base = prix de la voiture par jour x nombre de jours
    public double calculerMontantBase() {
        return voiture.getPrixJour() * duree;
    }

    // Cout des services = somme des prix journaliers des services coches x nombre de jours
    public double calculerCoutServices() {
        double prixServicesParJour = 0;
        if (assurance) {
            prixServicesParJour = prixServicesParJour + PRIX_ASSURANCE;
        }
        if (gps) {
            prixServicesParJour = prixServicesParJour + PRIX_GPS;
        }
        if (conducteur) {
            prixServicesParJour = prixServicesParJour + PRIX_CONDUCTEUR;
        }
        if (siegeBebe) {
            prixServicesParJour = prixServicesParJour + PRIX_SIEGE_BEBE;
        }
        return prixServicesParJour * duree;
    }

    // Total (avant reduction) = montant de base + cout des services
    public double calculerTotal() {
        return calculerMontantBase() + calculerCoutServices();
    }

    // Pourcentage de reduction selon la duree
    public int getPourcentageReduction() {
        if (duree <= 3) {
            return 0;
        } else if (duree <= 7) {
            return 5;
        } else if (duree <= 14) {
            return 10;
        } else {
            return 15;
        }
    }

    // Montant de la reduction = total x pourcentage / 100
    public double calculerMontantReduction() {
        return calculerTotal() * getPourcentageReduction() / 100;
    }

    // Montant a payer = total - reduction
    public double calculerMontantAPayer() {
        return calculerTotal() - calculerMontantReduction();
    }

    // ---------- Getters ----------

    public int getNumero() {
        return numero;
    }

    public Client getClient() {
        return client;
    }

    public Voiture getVoiture() {
        return voiture;
    }

    public int getDuree() {
        return duree;
    }

    public boolean isAssurance() {
        return assurance;
    }

    public boolean isGps() {
        return gps;
    }

    public boolean isConducteur() {
        return conducteur;
    }

    public boolean isSiegeBebe() {
        return siegeBebe;
    }
}
