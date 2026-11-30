package location;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

// Fenetre "Nouvelle reservation" :
// saisie du client, choix de la categorie puis de la voiture, duree, services,
// calcul du montant, controles, puis enregistrement de la reservation
public class FenetreNouvelleReservation extends JFrame implements ActionListener {

    private GestionVoitures gestionVoitures;
    private GestionReservations gestionReservations;

    // Client
    private JTextField txtNom;
    private JTextField txtPrenom;
    private JTextField txtTelephone;

    // Voiture et duree
    private JComboBox<String> comboCategorie;
    private JComboBox<Voiture> comboVoiture;   // contient des objets Voiture (affiches avec toString())
    private JTextField txtDuree;

    // Services supplementaires (cases a cocher)
    private JCheckBox chkAssurance;
    private JCheckBox chkGps;
    private JCheckBox chkConducteur;
    private JCheckBox chkSiegeBebe;

    // Resultats du calcul
    private JLabel lblMontantBase;
    private JLabel lblCoutServices;
    private JLabel lblTotal;
    private JLabel lblPourcentage;
    private JLabel lblMontantReduction;
    private JLabel lblMontantAPayer;

    // Boutons
    private JButton btnCalculer;
    private JButton btnConfirmer;
    private JButton btnAnnuler;

    public FenetreNouvelleReservation(GestionVoitures gestionVoitures, GestionReservations gestionReservations) {
        this.gestionVoitures = gestionVoitures;
        this.gestionReservations = gestionReservations;

        setTitle("Nouvelle réservation");
        setSize(520, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ferme seulement cette fenetre
        setLayout(new BorderLayout());

        // ----- Creation des composants -----
        txtNom = new JTextField();
        txtPrenom = new JTextField();
        txtTelephone = new JTextField();

        // Liste des categories : un premier choix vide, puis les 3 categories
        comboCategorie = new JComboBox<String>();
        comboCategorie.addItem("-- Choisir une catégorie --");
        for (int i = 0; i < Voiture.CATEGORIES.length; i++) {
            comboCategorie.addItem(Voiture.CATEGORIES[i]);
        }

        comboVoiture = new JComboBox<Voiture>();   // vide tant qu'aucune categorie n'est choisie
        txtDuree = new JTextField();

        chkAssurance = new JCheckBox("Assurance (20 DT/jour)");
        chkGps = new JCheckBox("GPS (10 DT/jour)");
        chkConducteur = new JCheckBox("Conducteur supp. (15 DT/jour)");
        chkSiegeBebe = new JCheckBox("Siège bébé (8 DT/jour)");

        lblMontantBase = new JLabel("-");
        lblCoutServices = new JLabel("-");
        lblTotal = new JLabel("-");
        lblPourcentage = new JLabel("-");
        lblMontantReduction = new JLabel("-");
        lblMontantAPayer = new JLabel("-");
        lblMontantAPayer.setFont(new Font("Arial", Font.BOLD, 16));

        btnCalculer = new JButton("Calculer le montant");
        btnConfirmer = new JButton("Confirmer la réservation");
        btnAnnuler = new JButton("Annuler");

        // ----- Formulaire au centre : grille de 2 colonnes -----
        // GridLayout(0, 2) : 2 colonnes, autant de lignes que necessaire
        JPanel formulaire = new JPanel(new GridLayout(0, 2, 10, 8));
        formulaire.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        formulaire.add(new JLabel("Nom :"));
        formulaire.add(txtNom);
        formulaire.add(new JLabel("Prénom :"));
        formulaire.add(txtPrenom);
        formulaire.add(new JLabel("Téléphone (8 chiffres) :"));
        formulaire.add(txtTelephone);

        formulaire.add(new JLabel("Catégorie :"));
        formulaire.add(comboCategorie);
        formulaire.add(new JLabel("Voiture :"));
        formulaire.add(comboVoiture);
        formulaire.add(new JLabel("Durée (jours) :"));
        formulaire.add(txtDuree);

        formulaire.add(new JLabel("Services supplémentaires :"));
        formulaire.add(new JLabel(""));   // case vide pour garder 2 colonnes
        formulaire.add(chkAssurance);
        formulaire.add(chkGps);
        formulaire.add(chkConducteur);
        formulaire.add(chkSiegeBebe);

        formulaire.add(new JLabel("Montant de base :"));
        formulaire.add(lblMontantBase);
        formulaire.add(new JLabel("Coût des services :"));
        formulaire.add(lblCoutServices);
        formulaire.add(new JLabel("Total :"));
        formulaire.add(lblTotal);
        formulaire.add(new JLabel("Réduction :"));
        formulaire.add(lblPourcentage);
        formulaire.add(new JLabel("Montant de la réduction :"));
        formulaire.add(lblMontantReduction);
        formulaire.add(new JLabel("Montant à payer :"));
        formulaire.add(lblMontantAPayer);

        add(formulaire, BorderLayout.CENTER);

        // ----- Boutons en bas -----
        JPanel panelBoutons = new JPanel();
        panelBoutons.add(btnCalculer);
        panelBoutons.add(btnConfirmer);
        panelBoutons.add(btnAnnuler);
        add(panelBoutons, BorderLayout.SOUTH);

        // ----- Evenements -----
        comboCategorie.addActionListener(this);   // une liste deroulante declenche aussi un ActionEvent
        btnCalculer.addActionListener(this);
        btnConfirmer.addActionListener(this);
        btnAnnuler.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == comboCategorie) {
            remplirListeVoitures();
        } else if (e.getSource() == btnCalculer) {
            calculer();
        } else if (e.getSource() == btnConfirmer) {
            confirmer();
        } else if (e.getSource() == btnAnnuler) {
            dispose();
        }
    }

    // Quand on choisit une categorie : on affiche seulement les voitures de cette categorie
    private void remplirListeVoitures() {
        comboVoiture.removeAllItems();
        if (comboCategorie.getSelectedIndex() == 0) {
            return;   // "-- Choisir une categorie --" : pas de voitures
        }
        String categorie = (String) comboCategorie.getSelectedItem();
        ArrayList<Voiture> liste = gestionVoitures.getVoituresParCategorie(categorie);
        for (int i = 0; i < liste.size(); i++) {
            comboVoiture.addItem(liste.get(i));
        }
    }

    // Verifie toutes les saisies et cree l'objet Reservation
    // throws SaisieException : si une saisie est incorrecte, on "lance" l'erreur avec un message
    private Reservation creerReservation() throws SaisieException {
        String nom = txtNom.getText().trim();
        String prenom = txtPrenom.getText().trim();
        String telephone = txtTelephone.getText().trim();

        // 1) Informations du client
        if (nom.isEmpty() || prenom.isEmpty() || telephone.isEmpty()) {
            throw new SaisieException("Veuillez saisir le nom, le prénom et le téléphone du client.");
        }
        // le ; est le separateur du fichier reservations.txt : on l'interdit
        if (nom.contains(";") || prenom.contains(";")) {
            throw new SaisieException("Le nom et le prénom ne doivent pas contenir le caractère ;");
        }

        // 2) Telephone : exactement 8 chiffres
        if (telephone.length() != 8) {
            throw new SaisieException("Le numéro de téléphone doit contenir 8 chiffres.");
        }
        for (int i = 0; i < telephone.length(); i++) {
            char c = telephone.charAt(i);
            if (c < '0' || c > '9') {
                throw new SaisieException("Le numéro de téléphone ne doit contenir que des chiffres.");
            }
        }

        // 3) Categorie et voiture
        if (comboCategorie.getSelectedIndex() == 0) {
            throw new SaisieException("Veuillez choisir une catégorie de voiture.");
        }
        Voiture voiture = (Voiture) comboVoiture.getSelectedItem();
        if (voiture == null) {
            throw new SaisieException("Veuillez choisir une voiture (aucune voiture dans cette catégorie ?).");
        }

        // 4) Duree : nombre entier strictement positif
        String texteDuree = txtDuree.getText().trim();
        if (texteDuree.isEmpty()) {
            throw new SaisieException("Veuillez saisir la durée de location.");
        }
        int duree;
        try {
            duree = Integer.parseInt(texteDuree);
        } catch (NumberFormatException ex) {
            throw new SaisieException("La durée doit être un nombre entier (exemple : 6).");
        }
        if (duree <= 0) {
            throw new SaisieException("La durée doit être strictement positive.");
        }

        // Tout est correct : on cree le client et la reservation
        Client client = new Client(nom, prenom, telephone);
        return new Reservation(gestionReservations.getProchainNumero(), client, voiture, duree,
                chkAssurance.isSelected(), chkGps.isSelected(),
                chkConducteur.isSelected(), chkSiegeBebe.isSelected());
    }

    // Affiche les montants d'une reservation dans les labels
    private void afficherMontants(Reservation r) {
        lblMontantBase.setText(arrondir(r.calculerMontantBase()) + " DT");
        lblCoutServices.setText(arrondir(r.calculerCoutServices()) + " DT");
        lblTotal.setText(arrondir(r.calculerTotal()) + " DT");
        lblPourcentage.setText(r.getPourcentageReduction() + " %");
        lblMontantReduction.setText(arrondir(r.calculerMontantReduction()) + " DT");
        lblMontantAPayer.setText(arrondir(r.calculerMontantAPayer()) + " DT");
    }

    // Arrondit a 2 chiffres apres la virgule (ex : 9.750000001 -> 9.75)
    private double arrondir(double x) {
        return Math.round(x * 100) / 100.0;
    }

    // Bouton "Calculer"
    private void calculer() {
        try {
            Reservation r = creerReservation();
            afficherMontants(r);
        } catch (SaisieException ex) {
            // getMessage() : le message donne lors du throw
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Bouton "Confirmer"
    private void confirmer() {
        try {
            Reservation r = creerReservation();
            afficherMontants(r);

            int choix = JOptionPane.showConfirmDialog(this,
                    "Confirmer la réservation N° " + r.getNumero() + " ?\n"
                    + "Client : " + r.getClient().getNom() + " " + r.getClient().getPrenom() + "\n"
                    + "Voiture : " + r.getVoiture().getMarque() + "\n"
                    + "Durée : " + r.getDuree() + " jour(s)\n"
                    + "Montant à payer : " + arrondir(r.calculerMontantAPayer()) + " DT",
                    "Confirmation", JOptionPane.YES_NO_OPTION);

            if (choix == JOptionPane.YES_OPTION) {
                gestionReservations.ajouterReservation(r);   // ajout dans la liste + enregistrement dans le fichier
                JOptionPane.showMessageDialog(this, "Réservation N° " + r.getNumero() + " enregistrée avec succès.");
                dispose();
            }
        } catch (SaisieException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
        }
    }
}
