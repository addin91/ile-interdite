/**
 * Ce package contient les classes liées à la vue du jeu.
 * @author Adel Mokhtari
 */
package src.vue;

import javax.swing.*;
import java.awt.*;
import src.modele.Carte;
import src.modele.Pioche;

/**
 * La classe {@code ZonePiochesPanel} représente le panneau de la zone de pioche.
 * Cette classe gère : l'affichage du fon des pioches (Clé et Inondation)
 * et l'affichage de la dernière carte défaussée pour chaque pioche.
 * @author Adel Mokhtari
 */

public class ZonePiochesPanel extends JPanel {
    
    // CONSTRUCTEUR

    /**
     * Constructeur de la classe ZonePiochesPanel.
     * Initialise l'affichage des pioches 
     * @param piocheCle        Objet {@link Pioche} représentant la pioche des cartes Clé.  
     * @param piocheInondation Objet {@link Pioche} représentanr la pioche des cartes Inondation.
     */
    public ZonePiochesPanel(Pioche piocheCle, Pioche piocheInondation) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);

        // Affichage du fond de la pioche Clé
        ImageIcon bgIconCle = new ImageIcon("assets/ressources/images/zonepioche.png");
        Image fondImageCle = bgIconCle.getImage().getScaledInstance(160, 100, Image.SCALE_SMOOTH);
        JLabel fondLabelCle = new JLabel(new ImageIcon(fondImageCle));
        fondLabelCle.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createVerticalStrut(10));
        add(fondLabelCle);

        // Affichage de la carte clé défaussée
        Carte derniereCle = piocheCle.voirDerniereCarteDefausse();
        JLabel labelCle = new JLabel();
        labelCle.setAlignmentX(Component.CENTER_ALIGNMENT);
        if (derniereCle != null) {
            ImageIcon iconeCle = new ImageIcon(derniereCle.getCheminImage());
            Image imgCle = iconeCle.getImage().getScaledInstance(80, 111, Image.SCALE_SMOOTH);
            labelCle.setIcon(new ImageIcon(imgCle));
        } else {
            labelCle.setText("Pas de carte clé défaussée");
            labelCle.setForeground(new Color(139, 69, 19));
        }
        add(Box.createVerticalStrut(5));
        add(labelCle);

        // Affichage du fond de la pioche Inondation
        ImageIcon bgIconInondation = new ImageIcon("assets/ressources/images/piocheinondation.png");
        Image fondImageInondation = bgIconInondation.getImage().getScaledInstance(160, 100, Image.SCALE_SMOOTH);
        JLabel fondLabelInondation = new JLabel(new ImageIcon(fondImageInondation));
        fondLabelInondation.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createVerticalStrut(30));
        add(fondLabelInondation);

        // Affichage de la carte inondation défaussée
        Carte derniereInondation = piocheInondation.voirDerniereCarteDefausse();
        JLabel labelInondation = new JLabel();
        labelInondation.setAlignmentX(Component.CENTER_ALIGNMENT);
        if (derniereInondation != null) {
            ImageIcon iconeInondation = new ImageIcon(derniereInondation.getCheminImage());
            Image imgInondation = iconeInondation.getImage().getScaledInstance(80, 111, Image.SCALE_SMOOTH);
            labelInondation.setIcon(new ImageIcon(imgInondation));
        } else {
            labelInondation.setText("Pas de carte inondation défaussée");
            labelInondation.setForeground(new Color(139, 69, 19));
        }
        add(Box.createVerticalStrut(10));
        add(labelInondation);

        add(Box.createVerticalGlue());
    }

    // METHODES

    /**
     * Redessine le composant graphique.
     * @param g Objet {@link Graphics} utilisé pour dessiner les composants.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}