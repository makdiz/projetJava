package location;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// Classe GestionVoitures : garde la liste des voitures
// et l'enregistre dans le fichier texte "voitures.txt"
//
// Format d'une ligne du fichier (separateur ;) :
// matricule;marque;categorie;nbPlaces;prixJour
// exemple : 123TU4567;Peugeot 208;Classique;5;100.0
public class GestionVoitures {

    private ArrayList<Voiture> voitures;
    private String nomFichier = "voitures.txt";

    // Constructeur : cree la liste puis la remplit depuis le fichier
    public GestionVoitures() {
        voitures = new ArrayList<Voiture>();
        charger();

        // Premier lancement : le fichier n'existe pas encore,
        // on ajoute quelques voitures pour pouvoir tester
        if (voitures.size() == 0) {
            voitures.add(new Voiture("101TU1111", "Kia Picanto", "Économique", 4, 60));
            voitures.add(new Voiture("102TU2222", "Hyundai i10", "Économique", 4, 65));
            voitures.add(new Voiture("103TU3333", "Peugeot 208", "Classique", 5, 100));
            voitures.add(new Voiture("104TU4444", "Volkswagen Golf", "Classique", 5, 120));
            voitures.add(new Voiture("105TU5555", "Mercedes Classe E", "Luxe", 5, 300));
            voitures.add(new Voiture("106TU6666", "BMW X5", "Luxe", 7, 400));
            sauvegarder();
        }
    }

    // Retourne toutes les voitures
    public ArrayList<Voiture> getVoitures() {
        return voitures;
    }

    // Retourne seulement les voitures d'une categorie (utilise dans la fenetre de reservation)
    public ArrayList<Voiture> getVoituresParCategorie(String categorie) {
        ArrayList<Voiture> resultat = new ArrayList<Voiture>();
        for (int i = 0; i < voitures.size(); i++) {
            Voiture v = voitures.get(i);
            if (v.getCategorie().equals(categorie)) {
                resultat.add(v);
            }
        }
        return resultat;
    }

    // Cherche une voiture par sa matricule (retourne null si elle n'existe pas)
    public Voiture rechercherVoiture(String matricule) {
        for (int i = 0; i < voitures.size(); i++) {
            Voiture v = voitures.get(i);
            if (v.getMatricule().equals(matricule)) {
                return v;
            }
        }
        return null;
    }

    // Ajoute une voiture. Retourne false si la matricule existe deja.
    public boolean ajouterVoiture(Voiture v) {
        if (rechercherVoiture(v.getMatricule()) != null) {
            return false;
        }
        voitures.add(v);
        sauvegarder();
        return true;
    }

    // Modifie une voiture existante (la matricule ne change pas)
    public void modifierVoiture(String matricule, String marque, String categorie, int nbPlaces, double prixJour) {
        Voiture v = rechercherVoiture(matricule);
        if (v != null) {
            v.setMarque(marque);
            v.setCategorie(categorie);
            v.setNbPlaces(nbPlaces);
            v.setPrixJour(prixJour);
            sauvegarder();
        }
    }

    // Supprime une voiture
    public void supprimerVoiture(String matricule) {
        Voiture v = rechercherVoiture(matricule);
        if (v != null) {
            voitures.remove(v);
            sauvegarder();
        }
    }

    // ---------- Fichier ----------

    // Ecrit toute la liste dans le fichier (le fichier est re-ecrit a chaque fois)
    private void sauvegarder() {
        try {
            FileWriter fw = new FileWriter(nomFichier);
            for (int i = 0; i < voitures.size(); i++) {
                Voiture v = voitures.get(i);
                fw.write(v.getMatricule() + ";" + v.getMarque() + ";" + v.getCategorie() + ";"
                        + v.getNbPlaces() + ";" + v.getPrixJour() + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Erreur d'ecriture du fichier " + nomFichier);
        }
    }

    // Lit le fichier ligne par ligne et recree les objets Voiture
    private void charger() {
        File f = new File(nomFichier);
        if (!f.exists()) {
            return;   // pas encore de fichier : rien a charger
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(f));
            String ligne;
            while ((ligne = br.readLine()) != null) {
                // split(";") decoupe la ligne en morceaux
                // "103TU3333;Peugeot 208;Classique;5;100.0" -> ["103TU3333", "Peugeot 208", "Classique", "5", "100.0"]
                String[] t = ligne.split(";");
                if (t.length == 5) {
                    Voiture v = new Voiture(t[0], t[1], t[2],
                            Integer.parseInt(t[3]), Double.parseDouble(t[4]));
                    voitures.add(v);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier " + nomFichier);
        } catch (NumberFormatException e) {
            System.out.println("Ligne incorrecte dans " + nomFichier);
        }
    }
}
