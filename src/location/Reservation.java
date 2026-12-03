package location;

public class Reservation {
    public static final double PRIX_ASSURANCE = 20;
    public static final double PRIX_GPS = 10;
    public static final double PRIX_CONDUCTEUR = 15;
    public static final double PRIX_SIEGE_BEBE = 8;

    private int numero;
    private Client client;
    private Voiture voiture;
    private int duree;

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

    public double calculerMontantBase() {
        return voiture.getPrixJour() * duree;
    }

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

    public double calculerTotal() {
        return calculerMontantBase() + calculerCoutServices();
    }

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

    public double calculerMontantReduction() {
        return calculerTotal() * getPourcentageReduction() / 100;
    }

    public double calculerMontantAPayer() {
        return calculerTotal() - calculerMontantReduction();
    }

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
