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

// Fenetre principale de l'application
// extends JFrame          : c'est une fenetre (heritage)
// implements ActionListener : elle sait reagir aux clics sur les boutons (interface)
public class FenetrePrincipale extends JFrame implements ActionListener {

    // Les donnees de l'application : UN SEUL objet de chaque, partage par toutes les fenetres
    private GestionVoitures gestionVoitures;
    private GestionReservations gestionReservations;

    // Les boutons (attributs, pour pouvoir les reconnaitre dans actionPerformed)
    private JButton btnNouvelleReservation;
    private JButton btnGestionVoitures;
    private JButton btnGestionReservations;
    private JButton btnQuitter;

    public FenetrePrincipale() {
        // 1) Charger les donnees depuis les fichiers
        gestionVoitures = new GestionVoitures();
        gestionReservations = new GestionReservations();

        // 2) Reglages de la fenetre
        setTitle("Location de voitures");
        setSize(450, 400);
        setLocationRelativeTo(null);                    // centrer la fenetre sur l'ecran
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fermer la fenetre = quitter le programme
        setLayout(new BorderLayout());

        // 3) Titre en haut (NORTH)
        JLabel titre = new JLabel("Gestion de location de voitures", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 20));
        titre.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10)); // marges
        add(titre, BorderLayout.NORTH);

        // 4) Les 4 boutons au centre (CENTER), les uns sous les autres
        btnNouvelleReservation = new JButton("Nouvelle réservation");
        btnGestionVoitures = new JButton("Gestion des voitures");
        btnGestionReservations = new JButton("Gestion des réservations");
        btnQuitter = new JButton("Quitter");

        JPanel panelBoutons = new JPanel(new GridLayout(4, 1, 10, 10)); // 4 lignes, 1 colonne
        panelBoutons.setBorder(BorderFactory.createEmptyBorder(20, 80, 30, 80));
        panelBoutons.add(btnNouvelleReservation);
        panelBoutons.add(btnGestionVoitures);
        panelBoutons.add(btnGestionReservations);
        panelBoutons.add(btnQuitter);
        add(panelBoutons, BorderLayout.CENTER);

        // 5) Brancher les boutons : "this" (cette fenetre) ecoute les clics
        btnNouvelleReservation.addActionListener(this);
        btnGestionVoitures.addActionListener(this);
        btnGestionReservations.addActionListener(this);
        btnQuitter.addActionListener(this);

        setVisible(true);
    }

    // Methode de l'interface ActionListener : appelee a chaque clic sur un bouton
    public void actionPerformed(ActionEvent e) {
        // getSource() donne le bouton qui a ete clique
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

    // Point de depart du programme
    public static void main(String[] args) {
        new FenetrePrincipale();
    }
}
