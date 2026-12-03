package location;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestionVoitures {
    private ArrayList<Voiture> voitures;
    private String nomFichier = "voitures.txt";

    public GestionVoitures() {
        voitures = new ArrayList<Voiture>();
        charger();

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

    public ArrayList<Voiture> getVoitures() {
        return voitures;
    }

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

    public Voiture rechercherVoiture(String matricule) {
        for (int i = 0; i < voitures.size(); i++) {
            Voiture v = voitures.get(i);
            if (v.getMatricule().equals(matricule)) {
                return v;
            }
        }
        return null;
    }

    public boolean ajouterVoiture(Voiture v) {
        if (rechercherVoiture(v.getMatricule()) != null) {
            return false;
        }
        voitures.add(v);
        sauvegarder();
        return true;
    }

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

    public void supprimerVoiture(String matricule) {
        Voiture v = rechercherVoiture(matricule);
        if (v != null) {
            voitures.remove(v);
            sauvegarder();
        }
    }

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

    private void charger() {
        File f = new File(nomFichier);
        if (!f.exists()) {
            return;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(f));
            String ligne;
            while ((ligne = br.readLine()) != null) {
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
