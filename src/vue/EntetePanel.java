/**
 * Ce package contient les classes liées à la vue du jeu.
 * @author Adel Mokhtari
 */
package src.vue;

import src.controleur.Controleur;

import javax.swing.*;
import java.awt.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe {@code EntetePanel} représente le panneau d'en-tête du jeu.
 * Cette classe gère : l'affichage d'un message personnalisé, et les boutons d'actions
 * spéciales pour intéragir avec le jeu.
 * @author Adel Mokhtari
 */
public class EntetePanel extends JPanel{

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe EntetePanel.
   * Initialise le message d'en-tête du jeu et les boutons d'action du joueur.
   * @param controleur      Objet {@link Controleur} gérant les actions des boutons.
   * @param messageAfficher String représentant le message à afficher au joueur.
   */
  public EntetePanel(final Controleur controleur, String messageAfficher){
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    setOpaque(false);

    // Panel pour afficher le message
    JPanel messagePanel = new JPanel();
    messagePanel.setLayout(new FlowLayout(FlowLayout.CENTER));
    messagePanel.setOpaque(false);

    JLabel message = new JLabel(messageAfficher);
    message.setFont(new Font("Serif", Font.BOLD, 18 ));
    message.setOpaque(true);
    message.setBackground(new Color(139, 101, 57));
    message.setForeground(Color.WHITE);
    message.setBorder(BorderFactory.createEmptyBorder(2, 20, 2, 20));
    messagePanel.add(message);
    add(messagePanel);

    // Panel pour les boutons d'action
    JPanel buttonsPanel = new JPanel();
    buttonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
    buttonsPanel.setOpaque(false);

    // Liste des noms des boutons
    String[] nomsBoutons = {
      "Fin de tour", 
      "Assecher", 
      "Récuperer Artefact",
      "S'envoler",
      "Sac de Sable" ,
      "Supprimer clé",
      "Donner une clé"};

    // Attribution des actions aux boutons  
    for (String nomBouton : nomsBoutons) {
      JButton b = new JButton(nomBouton);
      b.setActionCommand(nomBouton);

      // Ajout d'une image de fond en planche de bois
      ImageIcon boisIcon = new ImageIcon("assets/ressources/images/planchejoueur.png");
      Image boisImg = boisIcon.getImage().getScaledInstance(140, 30, Image.SCALE_SMOOTH);
      b.setIcon(new ImageIcon(boisImg));

      b.setHorizontalTextPosition(JButton.CENTER);
      b.setVerticalTextPosition(JButton.CENTER);
      b.setForeground(Color.WHITE);
      b.setFont(new Font("Serif", Font.BOLD, 14));

      b.setContentAreaFilled(false);
      b.setBorderPainted(false);
      b.setFocusPainted(false);
      b.setOpaque(false);

      // Action associée à chaque bouton
      b.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
              controleur.buttonAppuye(e);
          }
      });
      buttonsPanel.add(b);
    }
    add(buttonsPanel);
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