package location;

import javax.swing.JFrame;

// Fenetre "Gestion des reservations" (sera completee a l'etape 6)
public class FenetreReservations extends JFrame {

    private GestionReservations gestionReservations;

    public FenetreReservations(GestionReservations gestionReservations) {
        this.gestionReservations = gestionReservations;

        setTitle("Gestion des réservations");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ferme seulement cette fenetre

        setVisible(true);
    }
}
