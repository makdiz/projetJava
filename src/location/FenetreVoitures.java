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

public class FenetreVoitures extends JFrame implements ActionListener {
    private GestionVoitures gestionVoitures;

    private JTable tableau;
    private DefaultTableModel modele;

    private JButton btnAjouter;
    private JButton btnModifier;
    private JButton btnSupprimer;
    private JButton btnFermer;

    public FenetreVoitures(GestionVoitures gestionVoitures) {
        this.gestionVoitures = gestionVoitures;

        setTitle("Gestion des voitures");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titre = new JLabel("Liste des voitures", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        add(titre, BorderLayout.NORTH);

        String[] colonnes = {"Matricule", "Marque", "Catégorie", "Nombre de places", "Prix par jour (DT)"};
        modele = new DefaultTableModel(colonnes, 0);
        tableau = new JTable(modele);
        tableau.setDefaultEditor(Object.class, null);
        add(new JScrollPane(tableau), BorderLayout.CENTER);

        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");
        btnFermer = new JButton("Fermer");

        JPanel panelBoutons = new JPanel();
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

    public void remplirTableau() {
        modele.setRowCount(0);
        ArrayList<Voiture> voitures = gestionVoitures.getVoitures();
        for (int i = 0; i < voitures.size(); i++) {
            Voiture v = voitures.get(i);
            Object[] ligne = {v.getMatricule(), v.getMarque(), v.getCategorie(), v.getNbPlaces(), v.getPrixJour()};
            modele.addRow(ligne);
        }
    }

    private Voiture getVoitureSelectionnee() {
        int ligne = tableau.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une voiture dans le tableau.",
                    "Aucune sélection", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String matricule = (String) modele.getValueAt(ligne, 0);
        return gestionVoitures.rechercherVoiture(matricule);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAjouter) {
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
            dispose();
        }
    }
}
