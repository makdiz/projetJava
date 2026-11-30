package location;

import javax.swing.JFrame;

// Fenetre "Gestion des voitures" (sera completee a l'etape 4)
public class FenetreVoitures extends JFrame {

    private GestionVoitures gestionVoitures;

    public FenetreVoitures(GestionVoitures gestionVoitures) {
        this.gestionVoitures = gestionVoitures;

        setTitle("Gestion des voitures");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ferme seulement cette fenetre

        setVisible(true);
    }
}
