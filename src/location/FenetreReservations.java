package location;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

// Fenetre "Gestion des reservations" :
// affiche toutes les reservations enregistrees dans un tableau (JTable)
public class FenetreReservations extends JFrame implements ActionListener {

    private GestionReservations gestionReservations;

    private JTable tableau;
    private DefaultTableModel modele;   // le "contenu" du tableau (les lignes)
    private JLabel lblNombre;           // nombre de reservations

    private JButton btnActualiser;
    private JButton btnFermer;

    public FenetreReservations(GestionReservations gestionReservations) {
        this.gestionReservations = gestionReservations;

        setTitle("Gestion des réservations");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ferme seulement cette fenetre
        setLayout(new BorderLayout(10, 10));

        // Titre en haut
        JLabel titre = new JLabel("Liste des réservations", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        add(titre, BorderLayout.NORTH);

        // Tableau au centre
        String[] colonnes = {"N°", "Client", "Téléphone", "Voiture", "Durée (jours)", "Montant à payer (DT)"};
        modele = new DefaultTableModel(colonnes, 0);   // 0 = aucune ligne au debut
        tableau = new JTable(modele);
        tableau.setDefaultEditor(Object.class, null);  // on ne peut pas modifier les cases directement
        add(new JScrollPane(tableau), BorderLayout.CENTER);

        // En bas : le nombre de reservations et les boutons
        lblNombre = new JLabel();
        btnActualiser = new JButton("Actualiser");
        btnFermer = new JButton("Fermer");

        JPanel panelBas = new JPanel();   // FlowLayout par defaut : composants cote a cote
        panelBas.add(lblNombre);
        panelBas.add(btnActualiser);
        panelBas.add(btnFermer);
        add(panelBas, BorderLayout.SOUTH);

        btnActualiser.addActionListener(this);
        btnFermer.addActionListener(this);

        remplirTableau();
        setVisible(true);
    }

    // Vide le tableau puis le remplit avec la liste des reservations
    private void remplirTableau() {
        modele.setRowCount(0);   // supprimer toutes les lignes
        ArrayList<Reservation> reservations = gestionReservations.getReservations();
        for (int i = 0; i < reservations.size(); i++) {
            Reservation r = reservations.get(i);
            String client = r.getClient().getNom() + " " + r.getClient().getPrenom();
            double montant = Math.round(r.calculerMontantAPayer() * 100) / 100.0;   // arrondi a 2 chiffres
            Object[] ligne = {r.getNumero(), client, r.getClient().getTelephone(),
                    r.getVoiture().getMarque(), r.getDuree(), montant};
            modele.addRow(ligne);
        }
        lblNombre.setText("Nombre de réservations : " + reservations.size() + "    ");
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnActualiser) {
            // utile si une nouvelle reservation a ete ajoutee pendant que cette fenetre etait ouverte
            remplirTableau();
        } else if (e.getSource() == btnFermer) {
            dispose();   // fermer cette fenetre
        }
    }
}
