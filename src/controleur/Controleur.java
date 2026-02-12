/**
 * Ce package contient les classes liées au contrôleur du jeu.
 * @author Abdelrahmen Bentahar
 * @author Adel Mokhtari
 */
package src.controleur;

import src.modele.Jeu;
import src.modele.Cellule;
import src.modele.Carte;
import src.modele.Joueur;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/**
 * La classe {@code Controleur} est responsable du jeu.
 * Elle s'occupe de tout les évenement, click, touche clavier, etc.
 * @author Abdelrahmen Bentahar
 * @author Adel Mokhtari
 */
public class Controleur{

  // ATTRIBUTS

  /**
   * Objet {@link Jeu} représentant le jeu.
   */
  Jeu jeu;

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe Controleur.
   * @param jeu, le modele.
   */
  public Controleur(final Jeu jeu) {
    this.jeu = jeu;
  }

  // METHODES

  /**
   * Gère les événement lié au click sur un bouton.
   * La méthode va appeler la méthode de Jeu correspondante selon le bouton appuyé.
   * @param e, ActionEvent pour les évenement du click.
   */
  public void buttonAppuye(ActionEvent e){
    switch(e.getActionCommand()){
      case "Fin de tour":
        jeu.finDeTour();
        break;
      case "Assecher":
        jeu.activerModeAsseche();
        break;
      case "Récuperer Artefact":
        jeu.recupererArtefact();
        break;
      case "S'envoler":
        jeu.senvoler();
        break;
      case "Supprimer clé":
        jeu.activerModeSupprimerCle();
        break;
      case "Donner une clé":
        jeu.activerModeDonnerCle();
        break;
      case "Sac de Sable":
        jeu.activerModeAssecheSacDeSable();
        break;
    }
  }

  /**
   * Gère les événement lié au click sur une tuile.
   * La méthode va appeler la méthode de Jeu correspondante selon les mode activé.
   * @param t, Cellule qui a été clické.
   */
  public void tuileSelectionnee(Cellule t){
    if(jeu.getModeAsseche() && t.getSelectionnable()) jeu.assecher(t);
    else if(!jeu.getModeAsseche() && t.getSelectionnable()) jeu.deplacer(t);
  }

  /**
   * Gère les événement lié au click sur un joueur.
   * La méthode va appeler la méthode de Jeu correspondant à joueurSelectionnee(j).
   * @param j, Joueur qui a été clické.
   */
  public void joueurSelectionnee(Joueur j){
    jeu.joueurSelectionnee(j);
  }

  /**
   * Gère les événement lié au click sur une clé.
   * La méthode va appeler la méthode de Jeu correspondante selon les mode activé.
   * @param cle qui a été clické.
   */
  public void cleSelectionnee(Carte cle){
    if(jeu.getModeSupprimerCle()) jeu.supprimerCle(cle);
    else if(jeu.getModeDonnerCle()) jeu.donnerCle(cle);
  }

  /**
   * Gère les événement lié au touche appuyé (fléches).
   * La méthode va appeler la méthode de Jeu déplacer(direction) avec la direction correspondante à la touche enfoncé.
   * @param direction une chaine de caractère donnant la direction.
   */
  public void deplacerJoueur(String direction){
    if(!jeu.getModeAsseche() && !jeu.getModeSupprimerCle() && !jeu.getModeDonnerCle()) jeu.deplacerJoueur(direction);
  }
}
