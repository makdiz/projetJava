package location;

import java.util.ArrayList;

// Test console de l'etape 2 : lecture / ecriture des fichiers
// Lancez-le 2 fois : la 2eme fois, la reservation de la 1ere fois est toujours la
// (preuve que le fichier est bien relu au demarrage).
public class TestGestion {

    public static void main(String[] args) {

        // 1) Les voitures (voitures.txt est cree au premier lancement)
        GestionVoitures gv = new GestionVoitures();
        System.out.println("=== Voitures enregistrees ===");
        ArrayList<Voiture> liste = gv.getVoitures();
        for (int i = 0; i < liste.size(); i++) {
            System.out.println(liste.get(i));
        }

        System.out.println("=== Voitures de la categorie Luxe ===");
        ArrayList<Voiture> luxe = gv.getVoituresParCategorie("Luxe");
        for (int i = 0; i < luxe.size(); i++) {
            System.out.println(luxe.get(i));
        }

        // 2) Les reservations
        GestionReservations gr = new GestionReservations();
        System.out.println("=== Reservations deja dans le fichier : " + gr.getReservations().size() + " ===");

        // On ajoute une reservation de test
        Voiture peugeot = gv.rechercherVoiture("103TU3333");
        Client c = new Client("Ben Ali", "Ahmed", "22123456");
        Reservation r = new Reservation(gr.getProchainNumero(), c, peugeot, 6, true, true, false, false);
        gr.ajouterReservation(r);

        System.out.println("=== Reservations apres ajout ===");
        ArrayList<Reservation> res = gr.getReservations();
        for (int i = 0; i < res.size(); i++) {
            Reservation x = res.get(i);
            System.out.println("N° " + x.getNumero() + " - " + x.getClient().getNom() + " "
                    + x.getClient().getPrenom() + " - " + x.getVoiture().getMarque()
                    + " - " + x.getDuree() + " jours - " + x.calculerMontantAPayer() + " DT");
        }
    }
}
