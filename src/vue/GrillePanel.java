/**
 * Ce package contient les classes liées à la vue du jeu.
 * @author Adel Mokhtari
 */
package src.vue;

import src.modele.Grille;
import src.controleur.Controleur;
import src.modele.Joueur;
import src.modele.Artefact;
import src.modele.Cellule;
import src.modele.Tuile;
import java.util.List;
import java.util.ArrayList;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

/**
 * La classe {@code GrillePanel} représente le panneau de la grille du jeu.
 * Cette classe gère : l'affichage des tuiles, artefacts, et joueurs sur la grille,
 * la gestion des positions initiales des joueur sur la grille, et la sélection sur les tuiles
 * interactives pour réaliser des actions.
 * @author Adel Mokhtari
 */
public class GrillePanel extends JPanel{

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe GrillePanel.
   * Initialise l'affichage de la grille, place les joueurs, affiche les artefacts
   * récupérés et configurer les interactions avec les tuiles si nécessaires.
   * @param grilleTuiles      Objet {@link Grille} représentant la grille de tuiles à afficher.
   * @param joueurs           Liste Objet {@link Joueur} représentant la liste des joueurs.
   * @param artefactsRecupere Liste Objet {@link Artefact} représentant la liste des artefacts récupérés.
   * @param leJoueurActif     Objet {@link Joueur} représentant le joueur actif actuellement.
   * @param controleur        Objet {@link Controleur} gérant les actions sur les tuiles.
   */
  public GrillePanel(Grille grilleTuiles, List<Joueur> joueurs, List<Artefact> artefactsRecupere, Joueur leJoueurActif, final Controleur controleur){
    setLayout(new GridLayout(6, 6));
    setOpaque(false);
    Random rand = new Random();
    List<Integer> positionJoueurs = new ArrayList<>();

     // Placement aléatoire des joueurs
    for(Joueur joueur : joueurs){
      if(joueur.getPositionGrille() == 0){
        int x = rand.nextInt(6);
        int y = rand.nextInt(6);
        int i = y*6+(x+1);
        while(grilleTuiles.getCellules().get(y).get(x) == null || !(grilleTuiles.getCellules().get(y).get(x) instanceof Tuile) || (positionJoueurs.indexOf(i) != -1)){
          x = rand.nextInt(6);
          i = y*6+(x+1);
        }
        joueur.setPositionGrille(i);
      }
      positionJoueurs.add(joueur.getPositionGrille());
    }

    // Placement des tuiles
    int i = 1;
    for(List<Cellule> ligne : grilleTuiles.getCellules()) {
      for(final Cellule cellule : ligne){
        if(cellule != null){
          // Chargement de l'image de la cellule
          ImageIcon fondIcon = new ImageIcon(cellule.getCheminImage());
          Image fondImg = fondIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
          JLabel fondLabel = new JLabel(new ImageIcon(fondImg));
          fondLabel.setBounds(0, 0, 100, 100);

          // Bordure rouge si la cellule est sélectionnable
          if(cellule.getSelectionnable()) fondLabel.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
          
          // Déclenchement d'une action si c'est une tuile
          if(cellule instanceof Tuile){
            fondLabel.addMouseListener(new MouseAdapter() {
              @Override
              public void mouseClicked(MouseEvent e) {
                  controleur.tuileSelectionnee(cellule);
              }
            });
          }

          // Création du panneau superposé
          JLayeredPane layeredPane = new JLayeredPane();
          layeredPane.setPreferredSize(new Dimension(100, 100));
          layeredPane.add(fondLabel, Integer.valueOf(0));

          if (i == 1 || i == 6 || i == 31 || i == 36) {
            Artefact artefactSurGrille = (Artefact) cellule;
            String typeArtefact = artefactSurGrille.getElement();
              
            // Affichage d'un check si l'artefact récupérable a été récupéré
            boolean recupere = false;
            for (Artefact a : artefactsRecupere) {
              if (a.getElement().equalsIgnoreCase(typeArtefact)) {
                recupere = true;
                break;
              }
            }
            if (recupere) {
              ImageIcon checkIcon = new ImageIcon("assets/ressources/images/check.png");
              Image checkImg = checkIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
              JLabel checkLabel = new JLabel(new ImageIcon(checkImg));
              checkLabel.setBounds(25, 25, 50, 50);
              layeredPane.add(checkLabel, Integer.valueOf(3));
            }
          }        

          // Ajout des joueurs sur la tuile 
          List<Joueur> joueursSurTuile = new ArrayList<>();
          for (Joueur j : joueurs) {
            if (j.getPositionGrille() == i) {
              joueursSurTuile.add(j);
              }
          }
          int totalJoueurs = joueursSurTuile.size();
          int spacing = 20;
          int centreOffset = (totalJoueurs - 1) * spacing / 2 -7;
           
          // Positionnement visuel des joueurs sans chevauchement
          for (int index = 0; index < totalJoueurs; index++) {
            Joueur joueur = joueursSurTuile.get(index);
            ImageIcon joueurIcon = new ImageIcon(joueur.getCheminImage());
            Image joueurImg = joueurIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
            JLabel joueurLabel = new JLabel(new ImageIcon(joueurImg));
            
            int decalX = index * spacing - centreOffset;
            joueurLabel.setBounds(30 + decalX, 30, 40, 40);
            
            int layer = (joueur == leJoueurActif) ? 2 : 1;
            layeredPane.add(joueurLabel, Integer.valueOf(layer));
          }
        add(layeredPane);

        // Case vide (cellule nulle)
        }else{
          JLabel imageLabel = new JLabel();
          imageLabel.setOpaque(false);
          imageLabel.setPreferredSize(new Dimension(100, 100));
          add(imageLabel);
        }
      i++;
      }
    }
  }
}