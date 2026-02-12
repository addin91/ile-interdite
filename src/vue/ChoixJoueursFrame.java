/**
 * Ce package contient les classes liées à la vue du jeu.
 * @author Adel Mokhtari
 */
package src.vue;

import src.controleur.ControleurAccueil;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe {@code ChoixJoueursFrame} représente la fenêtre de sélection des joueurs.
 * Cette classe gère : le choix des noms des joueurs, de sélectionner les rôles pour chacun
 * et de valider en démarrant la partie.
 * @author Adel Mokhtari
 */
public class ChoixJoueursFrame extends JFrame {

    // ATTRIBUTS

    /**
     * Objet {@link JPanel} représentant le panneau principal contenant tous les
     * éléments de l'interface graphique de sélection.
     */
    private JPanel panel;

    /**
     * Objet {@link ControleurAccueil} gérant l'action de lancement de la partie.
     */
    private ControleurAccueil controleurAccueil;

    /**
     * Objet {@link Image} représentant le fond d'écran de l'interface graphique
     * de sélection.
     */
    private Image background;

    /**
     * ArrayList Objet {@link JTextField} représentant la liste des champs de texte
     * pour la saisie des noms des joueurs.
     */
    private ArrayList<JTextField> nomsJoueurs;

    /**
     * ArrayList Arraylist Objet {@link JComboBox} String représentant la liste 
     * des listes déroulantes pour les rôles de joueurs.
     */
    private ArrayList<JComboBox<String>> rolesJoueurs;

    // CONSTRUCTEUR

    /**
     * Constructeur de la classe ChoixJoueursFrame.
     * Initialise la fenêtre et configure l'interface de sélection.
     */
    public ChoixJoueursFrame() {
        super("Sélection des Joueurs");
        this.controleurAccueil = new ControleurAccueil();
        this.controleurAccueil.setChoixJoueurs(this);

        // Configuration de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        // Définition de l'icône de la fenêtre
        ImageIcon logo = new ImageIcon("assets/ressources/logo/Logo.png");
        this.setIconImage(logo.getImage());

        // Création du panneau principal avec fond d'écran
        background = new ImageIcon("assets/ressources/background/menujoueurs.png").getImage();
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Titre de la fenêtre
        JLabel titre = new JLabel("Entrez les noms et les rôles des joueurs (2 à 4)");
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);
        titre.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 20));
        titre.setForeground(new Color(25, 25, 112));
        panel.add(Box.createVerticalStrut(30));
        panel.add(titre);
        panel.add(Box.createVerticalStrut(30));

        this.nomsJoueurs = new ArrayList<>();
        this.rolesJoueurs = new ArrayList<>();

        // Rôles disponibles
        String[] rolesDisponibles = {"plongeur", "messager", "explorateur", "ingenieur", "pilote", "navigateur"};

        // Création des champs pour 4 joueurs maximum
        for (int i = 1; i <= 4; i++) {
            JPanel ligneJoueur = new JPanel();
            ligneJoueur.setLayout(new BoxLayout(ligneJoueur, BoxLayout.X_AXIS));
            ligneJoueur.setOpaque(false);

            // Champ pour le nom du joueur
            JTextField champNom = new JTextField();
            champNom.setMaximumSize(new Dimension(150, 30));
            champNom.setFont(new Font("Arial", Font.BOLD, 14));
            nomsJoueurs.add(champNom);
            ligneJoueur.add(champNom);

            ligneJoueur.add(Box.createHorizontalStrut(20));

            // Liste déroulante pour choisir le rôle
            JComboBox<String> comboRole = new JComboBox<>();
            comboRole.addItem("Choisir un rôle...");
            for ( String role : rolesDisponibles) comboRole.addItem(role);
            comboRole.setMaximumSize(new Dimension(150, 30));
            rolesJoueurs.add(comboRole);
            ligneJoueur.add(comboRole);

            panel.add(ligneJoueur);
            panel.add(Box.createVerticalStrut(20));
        }

        // Bouton Démarrer la partie
        JButton startButton = new JButton("Démarrer la partie");
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ArrayList<String> noms = new ArrayList<>();
                ArrayList<String> roles = new ArrayList<>();

                // Vérification des saisies
                for (int i = 0; i < nomsJoueurs.size(); i++) {
                    // Chaque joueur est associé à un rôle
                    if (!nomsJoueurs.get(i).getText().trim().isEmpty()) {
                        String roleChoisi = (String) rolesJoueurs.get(i).getSelectedItem();
                        if (roleChoisi.equals("Choisir un rôle...")) {
                            JOptionPane.showMessageDialog(null, "Chaque joueur doit choisir un rôle !");
                            return;
                        }
                        noms.add(nomsJoueurs.get(i).getText().trim());
                        roles.add((String) rolesJoueurs.get(i).getSelectedItem());
                    }
                }

                // Au moins 2 joueurs 
                if (noms.size() >= 2) {
                    // Chaque joueur a un rôle unique
                    if (roles.size() != roles.stream().distinct().count()) {
                        JOptionPane.showMessageDialog(null, "Chaque joueur doit avoir un rôle différent !");
                    } else {
                        // Lancement de la partie
                        controleurAccueil.lancerPartie(noms, roles);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Veuillez saisir au moins 2 joueurs !");
                }
            }
        });
        panel.add(startButton);
        panel.add(Box.createVerticalStrut(20));
        
        add(panel);
        setVisible(true);
    }
}