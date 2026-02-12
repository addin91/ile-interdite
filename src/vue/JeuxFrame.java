/**
 * Ce package contient les classes liées à la vue du jeu.
 * @author Adel Mokhtari
 */
package src.vue;

import src.modele.Jeu;
import src.modele.Joueur;
import src.audio.Musique;
import src.controleur.Controleur;
import src.pattern.Observer;

import java.util.List;
import javax.swing.*;
import java.awt.*;

import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;

/**
 * La classe {@code JeuxFrame} représente la fenêtre principale du jeu.
 * Cette classe gère : l'affichage de la grille, des joueurs, des pioches,
 * de l'en-tête avec les messages personnalisés et les actions possibles.
 * La gestion du fond d'écran et les mouvements clavier, et la mise à jour
 * de l'interface selon l'état du jeu (gagné, perdu ou en cours).
 * @author Adel Mokhtari
 */
public class JeuxFrame implements Observer{

    // ATTRIBUTS

    /**
     * Objet {@link JFrame} représentant la fenêtre du jeu.
     */
    private JFrame frame;

    /**
     * Objet {@link JPanel} représentant le panneau du jeu contenant tous les
     * éléments graphiques.
     */
    private JPanel panel;

    /**
     * Objet {@link Jeu} représentant le modèle du jeu.
     */
    private Jeu jeu;

    /**
     * Objet {@link Controleur} gérant les actions du joueur.
     */
    private Controleur controleur;

    /**
     * Objet {@link Image} représentant le fond d'écran de la fenêtre.
     */
    private Image background;

    // CONSTRUCTEUR

    /**
     * Constructeur de la classe JeuxFrame.
     * Initialise la fenêtre, charge la musique et configure l'interface et
     * les actions clavier.
     * @param jeu, le modele du jeu.
     */
    public JeuxFrame(final Jeu jeu){
        this.frame = new JFrame("l'île interdite");
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setSize(1500,900);

        // Musique de fond
        Musique.stop();
        Musique.play("assets/sons/jeu.wav");

        // Définition de l'icône de le fenêtre
        ImageIcon logo = new ImageIcon("assets/ressources/logo/Logo.png");
        this.frame.setIconImage(logo.getImage());

        this.jeu = jeu;
        this.controleur = new Controleur(jeu);
        jeu.addObserver(this);

        // Création du panneau principal avec fond d'écran
        this.background = new ImageIcon("assets/ressources/background/backgroundgame.png").getImage();
        this.panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
                }
            };
        this.panel.setLayout(new BoxLayout(this.panel, BoxLayout.Y_AXIS));

        // Création des composants graphiques de l'interface graphique
        creation();

        // Configuration de la fenêtre principale
        this.frame.setContentPane(this.panel);
        this.frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.frame.setResizable(false);
        this.frame.setVisible(true);
        this.frame.setFocusable(true);
        this.frame.requestFocusInWindow();
        this.frame.revalidate();
        this.frame.repaint();

        // Gestion des déplacements du joueur via le clavier
        this.frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();

                switch (keyCode) {
                    case KeyEvent.VK_UP:
                        controleur.deplacerJoueur("haut");
                        break;
                    case KeyEvent.VK_DOWN:
                        controleur.deplacerJoueur("bas");
                        break;
                    case KeyEvent.VK_LEFT:
                        controleur.deplacerJoueur("gauche");
                        break;
                    case KeyEvent.VK_RIGHT:
                        controleur.deplacerJoueur("droite");
                        break;
                }
            }
        });
    }

    // METHODES

    /**
     * Crée tous les composants graphiques de l'interface graphique
     * du jeu ("en-tête, grille, joueurs, pioches")
     */
    public void creation() {
        this.panel.setLayout(new BoxLayout(this.panel, BoxLayout.Y_AXIS));

        // Panneau d'en-tête affichant le message et les actions
        String message = "Il reste " + jeu.getActionsRestantes() + " action(s) : " + jeu.getMessage();
        JPanel entete = new EntetePanel(controleur, message);
        entete.setOpaque(false);

        // Panneau contenant la grille et les joueurs
        JPanel contenu = new JPanel();
        contenu.setLayout(new BoxLayout(contenu, BoxLayout.X_AXIS));
        contenu.setOpaque(false);

        // Panneau de la grille du jeu
        JPanel grille = new GrillePanel(jeu.getGrille(), jeu.getJoueurs(), jeu.getArtefactRecupere(), jeu.getJoueurActif(), controleur);
        grille.setAlignmentY(Component.TOP_ALIGNMENT);
        grille.setOpaque(false);

        // Panneau des joueurs
        JPanel joueurs = new JPanel();
        joueurs.setLayout(new BoxLayout(joueurs, BoxLayout.Y_AXIS));
        joueurs.setAlignmentX(Component.CENTER_ALIGNMENT);
        joueurs.setPreferredSize(new Dimension(600, 800));
        joueurs.setOpaque(false);
        int maxJoueurs = 4;
        List<Joueur> listeJoueurs = jeu.getJoueurs();
        for (int i = 0; i < maxJoueurs; i++) {
            if (i < listeJoueurs.size()) {
                Joueur joueur = listeJoueurs.get(i);
                JPanel j = new JoueurPanel(joueur, (jeu.getJoueurActif() == joueur),
                    (jeu.getJoueurActif() == joueur && (jeu.getModeSupprimerCle() || jeu.getModeDonnerCle())),
                    jeu.getModeSelectionnerJoueurs(),
                    controleur);
                joueurs.setOpaque(false);
                joueurs.add(j);
            } else {
                // Panneau vide entre les joueurs
                JPanel vide = new JPanel();
                vide.setMaximumSize(new Dimension(500, 50));
                vide.setOpaque(false);
                vide.setOpaque(false);
                joueurs.add(vide);
            }
        }

        // Panneau des pioches
        JPanel pioches = new ZonePiochesPanel(jeu.getPiocheCle(), jeu.getPiocheCarteInondation());
        pioches.setAlignmentX(Component.CENTER_ALIGNMENT);
        pioches.setOpaque(false);

        // Panneau central pour les pioches
        JPanel centre = new JPanel();
        centre.setLayout(new BoxLayout(centre, BoxLayout.Y_AXIS));
        centre.setAlignmentY(Component.TOP_ALIGNMENT);
        centre.setPreferredSize(new Dimension(200, 800));
        centre.setOpaque(false);
        centre.add(Box.createVerticalGlue());
        centre.add(pioches);
        centre.add(Box.createVerticalGlue());

        // Panneau de la colonne pour les joueurs
        JPanel colonneJoueurs = new JPanel();
        colonneJoueurs.setLayout(new BoxLayout(colonneJoueurs, BoxLayout.Y_AXIS));
        colonneJoueurs.setAlignmentY(Component.TOP_ALIGNMENT);
        colonneJoueurs.setOpaque(false);
        colonneJoueurs.add(joueurs);

        // Assemblage final
        contenu.add(Box.createHorizontalStrut(30)); // marge gauche
        contenu.add(grille);                        // grille à gauche
        contenu.add(Box.createHorizontalStrut(10)); // petit espace
        contenu.add(centre);                        // zone pioches centrée
        contenu.add(Box.createHorizontalStrut(10)); // petit espace
        contenu.add(colonneJoueurs);
        contenu.add(Box.createHorizontalStrut(30));

        this.panel.add(entete);
        this.panel.add(Box.createVerticalStrut(20));
        this.panel.add(contenu);
    }

    /**
     * Met à jour l'interface graphique selon l'état actuel du jeu.
     * (jeu en cours, gagné ou perdu)
     */
    @Override
    public void update() {
        switch (jeu.getEtatDuJeu()) {
            case "EN_COURS":
                panel.removeAll();
                creation();
                panel.revalidate();
                panel.repaint();
                break;
            case "PERDU":
                Musique.stop();
                Musique.play("assets/sons/endlose.wav");
                frame.dispose();
                new EndFrame(false);
                break;
            case "GAGNE":
                Musique.stop();
                Musique.play("assets/sons/endwin.wav");
                frame.dispose();
                new EndFrame(true);
                break;
        }
    }
}
