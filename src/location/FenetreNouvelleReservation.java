package location;

import javax.swing.JFrame;

// Fenetre "Nouvelle reservation" (sera completee a l'etape 5)
public class FenetreNouvelleReservation extends JFrame {

    private GestionVoitures gestionVoitures;
    private GestionReservations gestionReservations;

    public FenetreNouvelleReservation(GestionVoitures gestionVoitures, GestionReservations gestionReservations) {
        this.gestionVoitures = gestionVoitures;
        this.gestionReservations = gestionReservations;

        setTitle("Nouvelle réservation");
        setSize(550, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ferme seulement cette fenetre

        setVisible(true);
    }
}
