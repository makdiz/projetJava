package location;

public class Voiture {
    public static final String[] CATEGORIES = {"Économique", "Classique", "Luxe"};

    private String matricule;
    private String marque;
    private String categorie;
    private int nbPlaces;
    private double prixJour;

    public Voiture(String matricule, String marque, String categorie, int nbPlaces, double prixJour) {
        this.matricule = matricule;
        this.marque = marque;
        this.categorie = categorie;
        this.nbPlaces = nbPlaces;
        this.prixJour = prixJour;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getMarque() {
        return marque;
    }

    public String getCategorie() {
        return categorie;
    }

    public int getNbPlaces() {
        return nbPlaces;
    }

    public double getPrixJour() {
        return prixJour;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setNbPlaces(int nbPlaces) {
        this.nbPlaces = nbPlaces;
    }

    public void setPrixJour(double prixJour) {
        this.prixJour = prixJour;
    }

    public String toString() {
        return marque + " (" + matricule + ") - " + prixJour + " DT/jour";
    }
}
