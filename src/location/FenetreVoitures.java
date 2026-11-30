package location;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

// Fenetre "Gestion des voitures" :
// affiche toutes les voitures dans un tableau (JTable)
// et permet d'ajouter, modifier et supprimer une voiture
public class FenetreVoitures extends JFrame implements ActionListener {

    private GestionVoitures gestionVoitures;

    private JTable tableau;
    private DefaultTableModel modele;   // le "contenu" du tableau (les lignes)

    private JButton btnAjouter;
    private JButton btnModifier;
    private JButton btnSupprimer;
    private JButton btnFermer;

    public FenetreVoitures(GestionVoitures gestionVoitures) {
        this.gestionVoitures = gestionVoitures;

        setTitle("Gestion des voitures");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ferme seulement cette fenetre
        setLayout(new BorderLayout(10, 10));

        // Titre en haut
        JLabel titre = new JLabel("Liste des voitures", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        add(titre, BorderLayout.NORTH);

        // Tableau au centre
        String[] colonnes = {"Matricule", "Marque", "Catégorie", "Nombre de places", "Prix par jour (DT)"};
        modele = new DefaultTableModel(colonnes, 0);   // 0 = aucune ligne au debut
        tableau = new JTable(modele);
        tableau.setDefaultEditor(Object.class, null);  // on ne peut pas modifier les cases directement
        add(new JScrollPane(tableau), BorderLayout.CENTER); // JScrollPane : barre de defilement + entetes

        // Boutons en bas
        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");
        btnFermer = new JButton("Fermer");

        JPanel panelBoutons = new JPanel();   // FlowLayout par defaut : boutons cote a cote
        panelBoutons.add(btnAjouter);
        panelBoutons.add(btnModifier);
        panelBoutons.add(btnSupprimer);
        panelBoutons.add(btnFermer);
        add(panelBoutons, BorderLayout.SOUTH);

        btnAjouter.addActionListener(this);
        btnModifier.addActionListener(this);
        btnSupprimer.addActionListener(this);
        btnFermer.addActionListener(this);

        remplirTableau();
        setVisible(true);
    }

    // Vide le tableau puis le remplit avec la liste des voitures
    // public : la fenetre du formulaire l'appelle apres un ajout ou une modification
    public void remplirTableau() {
        modele.setRowCount(0);   // supprimer toutes les lignes
        ArrayList<Voiture> voitures = gestionVoitures.getVoitures();
        for (int i = 0; i < voitures.size(); i++) {
            Voiture v = voitures.get(i);
            Object[] ligne = {v.getMatricule(), v.getMarque(), v.getCategorie(), v.getNbPlaces(), v.getPrixJour()};
            modele.addRow(ligne);
        }
    }

    // Retourne la voiture de la ligne selectionnee (ou null si aucune ligne n'est selectionnee)
    private Voiture getVoitureSelectionnee() {
        int ligne = tableau.getSelectedRow();   // -1 si rien n'est selectionne
        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une voiture dans le tableau.",
                    "Aucune sélection", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String matricule = (String) modele.getValueAt(ligne, 0);   // colonne 0 = matricule
        return gestionVoitures.rechercherVoiture(matricule);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAjouter) {
            // null = pas de voiture a modifier, donc mode "ajout"
            new FenetreFormulaireVoiture(gestionVoitures, this, null);

        } else if (e.getSource() == btnModifier) {
            Voiture v = getVoitureSelectionnee();
            if (v != null) {
                new FenetreFormulaireVoiture(gestionVoitures, this, v);
            }

        } else if (e.getSource() == btnSupprimer) {
            Voiture v = getVoitureSelectionnee();
            if (v != null) {
                int choix = JOptionPane.showConfirmDialog(this,
                        "Supprimer la voiture " + v.getMarque() + " (" + v.getMatricule() + ") ?",
                        "Confirmation", JOptionPane.YES_NO_OPTION);
                if (choix == JOptionPane.YES_OPTION) {
                    gestionVoitures.supprimerVoiture(v.getMatricule());
                    remplirTableau();
                }
            }

        } else if (e.getSource() == btnFermer) {
            dispose();   // fermer cette fenetre
        }
    }
}
