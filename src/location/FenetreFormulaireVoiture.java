package location;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FenetreFormulaireVoiture extends JFrame implements ActionListener {
    private GestionVoitures gestionVoitures;
    private FenetreVoitures fenetreVoitures;
    private Voiture voiture;

    private JTextField txtMatricule;
    private JTextField txtMarque;
    private JComboBox<String> comboCategorie;
    private JTextField txtPlaces;
    private JTextField txtPrix;

    private JButton btnEnregistrer;
    private JButton btnAnnuler;

    public FenetreFormulaireVoiture(GestionVoitures gestionVoitures, FenetreVoitures fenetreVoitures, Voiture voiture) {
        this.gestionVoitures = gestionVoitures;
        this.fenetreVoitures = fenetreVoitures;
        this.voiture = voiture;

        if (voiture == null) {
            setTitle("Ajouter une voiture");
        } else {
            setTitle("Modifier une voiture");
        }
        setSize(400, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        txtMatricule = new JTextField();
        txtMarque = new JTextField();
        comboCategorie = new JComboBox<String>(Voiture.CATEGORIES);
        txtPlaces = new JTextField();
        txtPrix = new JTextField();

        btnEnregistrer = new JButton("Enregistrer");
        btnAnnuler = new JButton("Annuler");

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.add(new JLabel("Matricule :"));
        panel.add(txtMatricule);
        panel.add(new JLabel("Marque :"));
        panel.add(txtMarque);
        panel.add(new JLabel("Catégorie :"));
        panel.add(comboCategorie);
        panel.add(new JLabel("Nombre de places :"));
        panel.add(txtPlaces);
        panel.add(new JLabel("Prix par jour (DT) :"));
        panel.add(txtPrix);
        panel.add(btnEnregistrer);
        panel.add(btnAnnuler);
        add(panel);

        if (voiture != null) {
            txtMatricule.setText(voiture.getMatricule());
            txtMatricule.setEditable(false);
            txtMarque.setText(voiture.getMarque());
            comboCategorie.setSelectedItem(voiture.getCategorie());
            txtPlaces.setText("" + voiture.getNbPlaces());
            txtPrix.setText("" + voiture.getPrixJour());
        }

        btnEnregistrer.addActionListener(this);
        btnAnnuler.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAnnuler) {
            dispose();
        } else if (e.getSource() == btnEnregistrer) {
            enregistrer();
        }
    }

    private void enregistrer() {
        String matricule = txtMatricule.getText().trim();
        String marque = txtMarque.getText().trim();
        String categorie = (String) comboCategorie.getSelectedItem();

        if (matricule.isEmpty() || marque.isEmpty()
                || txtPlaces.getText().trim().isEmpty() || txtPrix.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int nbPlaces;
        double prix;
        try {
            nbPlaces = Integer.parseInt(txtPlaces.getText().trim());
            prix = Double.parseDouble(txtPrix.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Le nombre de places et le prix doivent être des nombres.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (nbPlaces <= 0 || prix <= 0) {
            JOptionPane.showMessageDialog(this, "Le nombre de places et le prix doivent être supérieurs à 0.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (voiture == null) {
            Voiture nouvelle = new Voiture(matricule, marque, categorie, nbPlaces, prix);
            if (!gestionVoitures.ajouterVoiture(nouvelle)) {
                JOptionPane.showMessageDialog(this, "Une voiture avec cette matricule existe déjà.",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "Voiture ajoutée avec succès.");
        } else {
            gestionVoitures.modifierVoiture(matricule, marque, categorie, nbPlaces, prix);
            JOptionPane.showMessageDialog(this, "Voiture modifiée avec succès.");
        }

        fenetreVoitures.remplirTableau();
        dispose();
    }
}
