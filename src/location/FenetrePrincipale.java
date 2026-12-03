package location;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class FenetrePrincipale extends JFrame implements ActionListener {
    private GestionVoitures gestionVoitures;
    private GestionReservations gestionReservations;

    private JButton btnNouvelleReservation;
    private JButton btnGestionVoitures;
    private JButton btnGestionReservations;
    private JButton btnQuitter;

    public FenetrePrincipale() {
        gestionVoitures = new GestionVoitures();
        gestionReservations = new GestionReservations();

        setTitle("Location de voitures");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titre = new JLabel("Gestion de location de voitures", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 20));
        titre.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(titre, BorderLayout.NORTH);

        btnNouvelleReservation = new JButton("Nouvelle réservation");
        btnGestionVoitures = new JButton("Gestion des voitures");
        btnGestionReservations = new JButton("Gestion des réservations");
        btnQuitter = new JButton("Quitter");

        JPanel panelBoutons = new JPanel(new GridLayout(4, 1, 10, 10));
        panelBoutons.setBorder(BorderFactory.createEmptyBorder(20, 80, 30, 80));
        panelBoutons.add(btnNouvelleReservation);
        panelBoutons.add(btnGestionVoitures);
        panelBoutons.add(btnGestionReservations);
        panelBoutons.add(btnQuitter);
        add(panelBoutons, BorderLayout.CENTER);

        btnNouvelleReservation.addActionListener(this);
        btnGestionVoitures.addActionListener(this);
        btnGestionReservations.addActionListener(this);
        btnQuitter.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnNouvelleReservation) {
            new FenetreNouvelleReservation(gestionVoitures, gestionReservations);
        } else if (e.getSource() == btnGestionVoitures) {
            new FenetreVoitures(gestionVoitures);
        } else if (e.getSource() == btnGestionReservations) {
            new FenetreReservations(gestionReservations);
        } else if (e.getSource() == btnQuitter) {
            int choix = JOptionPane.showConfirmDialog(this,
                    "Voulez-vous vraiment quitter ?", "Quitter", JOptionPane.YES_NO_OPTION);
            if (choix == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        new FenetrePrincipale();
    }
}
