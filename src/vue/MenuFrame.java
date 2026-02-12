/**
 * Ce package contient les classes liées à la vue du jeu.
 * @author Adel Mokhtari
 */
package src.vue;

import src.audio.Musique;
import src.controleur.ControleurAccueil;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe {@code MenuFrame} représentant la fenêtre du menu principal.
 * Cette classe gère : l'affichage du menu avec un fond d'écran, le tutoriel
 * et le lancement du jeu avec choix des joueurs ou la fermeture de la fenêtre.
 * @author Adel Mokhtari
 */
public class MenuFrame extends JFrame {

    // ATTRIBUTS

    /**
     * Objet {@link JPanel} représentant le panneau principal contenant les éléments
     * du menu.
     */
    private JPanel panel;

    /**
     * Objet {@link ControleurAccueil} gérant les actions du joueur sur le menu.
     */
    private ControleurAccueil controleurAccueil;

    /**
     * Objet {@link Image} représentant le fond d'écran du menu.
     */
    private Image background;

    // CONSTRUCTEUR

    /**
     * Constructeur de la classe MenuFrame.
     * Initialise la fenêtre du menu principal avec la musique, fond d'écran
     * et boutons spéciaux.
     */
    public MenuFrame() {
        super("Menu Principal");
        this.controleurAccueil = new ControleurAccueil();
        controleurAccueil.setMenu(this);

        // Lancement de la musique
        Musique.play("assets/sons/menu.wav");

        // Configuration de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 338);
        setLocationRelativeTo(null);
        setResizable(false);

        // Définition de l'icône de la fenêtre
        ImageIcon logo = new ImageIcon("assets/ressources/logo/Logo.png");
        this.setIconImage(logo.getImage());

        // Création du panneau principal avec fond d'écran
        background = new ImageIcon("assets/ressources/background/backgroundgame.png").getImage();
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Affichage du menu principal
        afficherMenuPrincipal();

        this.setContentPane(panel);
        setVisible(true);
    }

    // ATTRIBUTS

    /**
     * Affiche l'interface graphique du menu avec les boutons spéciaux,
     * (Jouer, Tutoriel et Quitter)
     */
    public void afficherMenuPrincipal(){
        panel.removeAll();

        // Titre du menu
        JLabel titre = new JLabel("Bienvenue sur L'Île Interdite");
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);
        titre.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 26));
        titre.setForeground(new Color(25, 25, 112));
        panel.add(Box.createVerticalStrut(30));
        panel.add(titre);
        panel.add(Box.createVerticalStrut(30));

        // Bouton Jouer
        JButton jouerButton = new JButton("Jouer");
        jouerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        jouerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controleurAccueil.choisirJoueur();
            }
        });
        panel.add(jouerButton);
        panel.add(Box.createVerticalStrut(20));

        // Bouton Tutoriel
        JButton tutorielButton = new JButton("Tutoriel");
        tutorielButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        tutorielButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                afficherTutoriel();
            }
        });
        panel.add(tutorielButton);
        panel.add(Box.createVerticalStrut(20));

        // Bouton Quitter
        JButton quitterButton = new JButton("Quitter");
        quitterButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        quitterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Musique.stop();
                System.exit(0);
            }
        });
        panel.add(quitterButton);

        panel.revalidate();
        panel.repaint();
    }

    /**
     * Affiche le panneau du tutoriel expliquant les règles du jeu.
     */
    private void afficherTutoriel() {
        panel.removeAll();

        // Titre du tutoriel
        JLabel titre = new JLabel("Tutoriel - L'Île Interdite");
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);
        titre.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 24));
        titre.setForeground(new Color(25, 25, 112));
        panel.add(Box.createVerticalStrut(30));
        panel.add(titre);
        panel.add(Box.createVerticalStrut(10));

        // Les règles du jeu
        JTextArea tutoText = new JTextArea();
        tutoText.setText(
            "Bienvenue sur l'Île Interdite !\n\n" +
            "Votre mission : explorer l'île, récupérer les 2 artefacts sacrés " +
            "avant que l'île ne sombre... puis vous échapper en hélicoptère !\n" +
            "Faites équipe, utilisez vos pouvoirs spéciaux, et survivez aux inondations !\n" +
            "Avant de commencer à jouer, chaque joueur doit entrer son pseudo et choisir un rôle.\n\n" +
            "Liste des rôles et leurs pouvoirs spéciaux :\n" +
            "- Pilote : Peut se déplacer une fois par tour n'importe où sur l'île, gratuitement. \n" +
            "- Plongeur : Peut traverser plusieurs tuiles innondées ou manquantes d'un seul mouvement.\n" +
            "- Navigateur : Peut déplacer un autre joueur jusqu'à 2 cases par action.\n" +
            "- Messager : Peut donner des cartes à n'importe quel joueur, peu importe la position.\n" +
            "- Ingénieur : Peut assécher deux tuiles pour le prix d'une seule action.\n"+
            "- Explorateur : Peut se déplacer et assécher en diagonale.\n\n"+
            "À chaque tour :\n" +
            "- Faites 3 actions : assecher, récupérer un artefact, s'envoler, sac de sable, supprimer une clé, donner une clé.\n" +
            "- Piochez 2 cartes trésor, puis inondez 3 tuiles.\n\n" +
            "Vous perdez si :\n" +
            "- L'héliport est englouti.\n" +
            "- Un artefact devient irrécupérable.\n" +
            "- Un aventurier est bloqué sans issue.\n\n" +
            "Bonne chance aventuriers !"
        );
        tutoText.setEditable(false);
        tutoText.setLineWrap(true);
        tutoText.setWrapStyleWord(true);
        tutoText.setForeground(Color.WHITE);
        tutoText.setBackground(new Color(60, 63, 65));
        tutoText.setFont(new Font("Serif", Font.PLAIN, 16));
        tutoText.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panneau du tutoriel
        JScrollPane scrollPane = new JScrollPane(tutoText);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setPreferredSize(new Dimension(500, 200));
        panel.add(scrollPane);
        panel.add(Box.createVerticalStrut(40));

        // Bouton Retour au menu
        JButton retourButton = new JButton("Retour au menu");
        retourButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        retourButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                afficherMenuPrincipal();
            }
        });
        panel.add(retourButton);

        panel.revalidate();
        panel.repaint();
    }
}
