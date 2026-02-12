/**
 * Ce package contient les classes liées à la vue du jeu.
 * @author Adel Mokhtari
 */
package src.vue;

import src.modele.Joueur;
import src.modele.Carte;
import src.controleur.Controleur;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import javax.swing.*;
import java.awt.*;

/**
 * La classe {@code JoueurPanel} représente le panneau d'affichage d'un joueur.
 * Cette classe gère : l'affichage du rôle du joueur, de son nom et de ses cartes.
 * @author Adel Mokhtari
 */
public class JoueurPanel extends JPanel {

  // CONSTRUCTEUR

  /**
   * Construceur de la classe JoueurPanel.
   * Initialise l'affichage des informations principales du joueur, et configure
   * les interactions entre les joueurs si nécessaire.
   * @param joueur               Objet {@link Joueur} représentant le joueur à afficher.
   * @param estJoueurActif       Booléen représentant si ce joueur est actif.
   * @param selectionnable       Booléen représentant si les cartes du joueur peuvent être sélectionnées.
   * @param selectionnableJoueur Booléen représentant si ce joueur peut être sélectionné.
   * @param controleur           Objet {@link Controleur} gérant les actions du joueur.
   */
  public JoueurPanel(Joueur joueur, boolean estJoueurActif, boolean selectionnable, boolean selectionnableJoueur, final Controleur controleur) {
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    setOpaque(false);
    setPreferredSize(new Dimension(600, 180));

    // Panneau principal
    JPanel zoneJoueur = new JPanel();
    zoneJoueur.setLayout(new BoxLayout(zoneJoueur, BoxLayout.X_AXIS));
    zoneJoueur.setOpaque(false);

    // Rôle du joueur
    ImageIcon roleIcon = new ImageIcon(joueur.getCheminImageCarte());
    Image roleImg = roleIcon.getImage().getScaledInstance(120, 168, Image.SCALE_SMOOTH);
    JLabel roleLabel = new JLabel(new ImageIcon(roleImg));
    roleLabel.setMaximumSize(new Dimension(120, 168));
    
    // Si le joueur peut être sélectionné
    if(selectionnableJoueur && !estJoueurActif)
      roleLabel.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
      roleLabel.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
          // action à faire quand on selectionne un joueur
          controleur.joueurSelectionnee(joueur);
        }
      });

    // Panneau infos sur le joueur
    JPanel panelInfos = new JPanel();
    panelInfos.setLayout(new BoxLayout(panelInfos, BoxLayout.Y_AXIS));
    panelInfos.setOpaque(false);

    // Panneau nom du joueur
    JPanel panelNom = new JPanel();
    panelNom.setLayout(new OverlayLayout(panelNom));
    panelNom.setOpaque(false);
    panelNom.setMaximumSize(new Dimension(250, 40));
    panelNom.setAlignmentX(Component.CENTER_ALIGNMENT);

    // Image de fond planche de bois
    ImageIcon plancheIcon = new ImageIcon("assets/ressources/images/planchejoueur.png");
    Image plancheImg = plancheIcon.getImage().getScaledInstance(250, 40, Image.SCALE_SMOOTH);
    JLabel fondPlanche = new JLabel(new ImageIcon(plancheImg));
    fondPlanche.setAlignmentX(Component.CENTER_ALIGNMENT);    

    // Nom du joueur
    JLabel labelNom = new JLabel(joueur.getNom());
    labelNom.setAlignmentX(Component.CENTER_ALIGNMENT);
    labelNom.setForeground(Color.WHITE);
    labelNom.setFont(new Font("Arial", Font.BOLD, 14));
    if (estJoueurActif) {
      labelNom.setOpaque(true);
      labelNom.setBackground(Color.GREEN);
    }
    panelNom.add(labelNom);
    panelNom.add(fondPlanche);

    // Cartes du joueur
    JPanel panelCartes = new JPanel();
    panelCartes.setLayout(new BoxLayout(panelCartes, BoxLayout.X_AXIS));
    panelCartes.setBackground(new Color(139, 101, 57)); 
    panelCartes.setPreferredSize(new Dimension(430, 130));
    panelCartes.setMaximumSize(new Dimension(430, 130));
    panelCartes.setMinimumSize(new Dimension(430, 130));
    panelCartes.add(Box.createHorizontalStrut(5));
    for (final Carte cle : joueur.getClesPossede()) {
      ImageIcon fondIcon = new ImageIcon(cle.getCheminImage());
      Image fondImg = fondIcon.getImage().getScaledInstance(80, 111, Image.SCALE_SMOOTH);
      JLabel fondLabel = new JLabel(new ImageIcon(fondImg));
      fondLabel.setMaximumSize(new Dimension(80, 120));
      if (selectionnable) {
        fondLabel.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
        fondLabel.addMouseListener(new MouseAdapter() {
          @Override
          public void mouseClicked(MouseEvent e) {
            controleur.cleSelectionnee(cle);
          }
        });
      }
      panelCartes.add(fondLabel);
      panelCartes.add(Box.createHorizontalStrut(5));
    }

    panelInfos.add(panelNom);
    panelInfos.add(Box.createVerticalStrut(10));
    panelInfos.add(panelCartes);

    zoneJoueur.add(Box.createHorizontalStrut(10));
    zoneJoueur.add(roleLabel);
    zoneJoueur.add(Box.createHorizontalStrut(5));
    zoneJoueur.add(panelInfos);

    add(Box.createVerticalStrut(5));
    add(zoneJoueur);
  }
}