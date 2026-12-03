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

public class FenetreReservations extends JFrame implements ActionListener {
    private GestionReservations gestionReservations;

    private JTable tableau;
    private DefaultTableModel modele;
    private JLabel lblNombre;

    private JButton btnActualiser;
    private JButton btnFermer;

    public FenetreReservations(GestionReservations gestionReservations) {
        this.gestionReservations = gestionReservations;

        setTitle("Gestion des réservations");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titre = new JLabel("Liste des réservations", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        add(titre, BorderLayout.NORTH);

        String[] colonnes = {"N°", "Client", "Téléphone", "Voiture", "Durée (jours)", "Montant à payer (DT)"};
        modele = new DefaultTableModel(colonnes, 0);
        tableau = new JTable(modele);
        tableau.setDefaultEditor(Object.class, null);
        add(new JScrollPane(tableau), BorderLayout.CENTER);

        lblNombre = new JLabel();
        btnActualiser = new JButton("Actualiser");
        btnFermer = new JButton("Fermer");

        JPanel panelBas = new JPanel();
        panelBas.add(lblNombre);
        panelBas.add(btnActualiser);
        panelBas.add(btnFermer);
        add(panelBas, BorderLayout.SOUTH);

        btnActualiser.addActionListener(this);
        btnFermer.addActionListener(this);

        remplirTableau();
        setVisible(true);
    }

    private void remplirTableau() {
        modele.setRowCount(0);
        ArrayList<Reservation> reservations = gestionReservations.getReservations();
        for (int i = 0; i < reservations.size(); i++) {
            Reservation r = reservations.get(i);
            String client = r.getClient().getNom() + " " + r.getClient().getPrenom();
            double montant = Math.round(r.calculerMontantAPayer() * 100) / 100.0;
            Object[] ligne = {r.getNumero(), client, r.getClient().getTelephone(),
                    r.getVoiture().getMarque(), r.getDuree(), montant};
            modele.addRow(ligne);
        }
        lblNombre.setText("Nombre de réservations : " + reservations.size() + "    ");
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnActualiser) {
            remplirTableau();
        } else if (e.getSource() == btnFermer) {
            dispose();
        }
    }
}
