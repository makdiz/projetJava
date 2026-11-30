package location;

// Classe Voiture : represente une voiture de l'agence
public class Voiture {

    // Les 3 categories possibles (static final : constante partagee par toute l'application)
    // Utilisee par les listes deroulantes des fenetres
    public static final String[] CATEGORIES = {"Économique", "Classique", "Luxe"};

    // Attributs prives (encapsulation)
    private String matricule;
    private String marque;
    private String categorie;   // "Économique", "Classique" ou "Luxe"
    private int nbPlaces;
    private double prixJour;

    // Constructeur
    public Voiture(String matricule, String marque, String categorie, int nbPlaces, double prixJour) {
        this.matricule = matricule;
        this.marque = marque;
        this.categorie = categorie;
        this.nbPlaces = nbPlaces;
        this.prixJour = prixJour;
    }

    // Getters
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

    // Setters (utilises pour modifier une voiture)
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

    // Redefinition de toString() (polymorphisme)
    // La liste deroulante (JComboBox) affiche ce texte pour chaque voiture
    public String toString() {
        return marque + " (" + matricule + ") - " + prixJour + " DT/jour";
    }
}
