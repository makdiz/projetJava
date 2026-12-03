package location;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestionReservations {
    private ArrayList<Reservation> reservations;
    private String nomFichier = "reservations.txt";

    public GestionReservations() {
        reservations = new ArrayList<Reservation>();
        charger();
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }

    public void ajouterReservation(Reservation r) {
        reservations.add(r);
        sauvegarder();
    }

    public int getProchainNumero() {
        int max = 0;
        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).getNumero() > max) {
                max = reservations.get(i).getNumero();
            }
        }
        return max + 1;
    }

    private void sauvegarder() {
        try {
            FileWriter fw = new FileWriter(nomFichier);
            for (int i = 0; i < reservations.size(); i++) {
                Reservation r = reservations.get(i);
                Client c = r.getClient();
                Voiture v = r.getVoiture();
                fw.write(r.getNumero() + ";"
                        + c.getNom() + ";" + c.getPrenom() + ";" + c.getTelephone() + ";"
                        + v.getMatricule() + ";" + v.getMarque() + ";" + v.getCategorie() + ";"
                        + v.getNbPlaces() + ";" + v.getPrixJour() + ";"
                        + r.getDuree() + ";"
                        + r.isAssurance() + ";" + r.isGps() + ";" + r.isConducteur() + ";" + r.isSiegeBebe()
                        + "\n");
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
                if (t.length == 14) {
                    Client c = new Client(t[1], t[2], t[3]);
                    Voiture v = new Voiture(t[4], t[5], t[6],
                            Integer.parseInt(t[7]), Double.parseDouble(t[8]));
                    Reservation r = new Reservation(
                            Integer.parseInt(t[0]), c, v, Integer.parseInt(t[9]),
                            Boolean.parseBoolean(t[10]), Boolean.parseBoolean(t[11]),
                            Boolean.parseBoolean(t[12]), Boolean.parseBoolean(t[13]));
                    reservations.add(r);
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
