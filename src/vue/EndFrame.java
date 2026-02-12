/**
 * Ce package contient les classes liées à la vue du jeu.
 * @author Adel Mokhtari
 */
package src.vue;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import src.audio.Musique;
import src.controleur.ControleurFin;

/**
 * La classe {@code EndFrame} représente la fenêtre de fin de partie.
 * Cette classe gère : l'affichage du message de victoire ou de défaite
 * et les options pour rejouer ou quitter le jeu.
 * @author Adel Mokhtari
 */
public class EndFrame extends JFrame{

    // ATTRIBUTS

    /**
     * Objet {@link JPanel} représentant le panneau principal contenant
     * tous les éléments de fin.
     */
    private JPanel panel;

    /**
     * Objet {@link ControleurFin} gérant les actions de fin de jeu.
     */
    private ControleurFin controleurFin;

    /**
     * Objet {@link Image} représentant le fond d'écran de fin.
     */
    private Image background;

    // CONSTRUCTEUR

    /**
     * Constructeur de la classe EndFrame.
     * Initialise l'affichage selon que la partie est gagnée ou perdue.
     * @param victoire booléen, si partie gagné true sinon si partie perdu false
     */
    public EndFrame(boolean victoire){
        super("Fin de Jeu");
        this.controleurFin = new ControleurFin();
        controleurFin.setFinDeJeu(this);

        // Configuration de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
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

        // Message de victoire ou défaite
        JLabel message = new JLabel(victoire ? "Victoire ! Vous avez sauvé l'île !" : "Défaite... L'île est engloutie !");
        message.setForeground(new Color(25, 25, 112));
        message.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 22));
        message.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(40));
        panel.add(message);
        panel.add(Box.createVerticalStrut(20));

        // Bouton Rejouer
        JButton rejouerButton = new JButton("Rejouer");
        rejouerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        rejouerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Musique.stop();
                controleurFin.rejouer();
            }
        });

        // Bouton Quitter
        JButton quitterButton = new JButton("Quitter");
        quitterButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        quitterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Musique.stop();
                controleurFin.quitterJeu();
            }
        });

        panel.add(rejouerButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(quitterButton);

        add(panel);
        setVisible(true);
    }
}
