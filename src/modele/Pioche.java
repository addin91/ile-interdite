/**
 * Ce package contient les classes liées au modèle du jeu.
 * @author Abdelrahmen Bentahar
 */
package src.modele;

import java.util.LinkedList;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * La classe {@code Pioche} représente une pioche dans le jeu.
 * @author Abdelrahmen Bentahar
 */
public class Pioche{

  // ATTRIBUTS

  /**
   * L'attribut pile contient les cartes de la pioche à tirer.
   */
  private LinkedList<Carte> pile;

  /**
   * L'attribut defausse est une list de carte qui représente la défausse.
   */
  private List<Carte> defausse;

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe Pioche.
   * @param cartes une liste de cartes.
   */
  public Pioche(final List<Carte> cartes){
    Collections.shuffle(cartes);
    this.pile = new LinkedList<>(cartes);
    this.defausse = new ArrayList<>();
  }

  // METHODES

  /**
   * Pioche une carte, renvoi et retire la premiere carte de la liste.
   * @return une carte.
   */
  public Carte piocher(){
    if(pile.size() == 0){
      remettreDefauseDansPile();
    }
    return pile.pollFirst();
  }

  /**
   * Remet une carte dans la pioche (au début).
   * @param carte à mettre dans la pioche.
   */
  public void remettreCartePioche(Carte carte){
    pile.add(0, carte);
  }

  /**
   * Place la carte dans la défausse.
   * @param carte à mettre dans la défausse.
   */
  public void placerCarteDefausse(Carte carte){
    int index = pile.indexOf(carte);
    defausse.add(carte);
  }

  /**
   * Enlève la carte de la pioche.
   * @param carte à enlever de la pioche.
   */
  public void enleverCarte(Carte carte){
    int index = pile.indexOf(carte);
    pile.remove(index);
  }

  /**
   * Mélange les cartes de la défausse et la replace dans la pile (au début).
   */
  public void remettreDefauseDansPile(){
    Collections.shuffle(defausse);
    pile.addAll(0, defausse);
    defausse.clear();
  }

  /**
   * Renvoi la dernière carte placer dans la défausse.
   * @return une carte.
   */
  public Carte voirDerniereCarteDefausse(){
    return (defausse.isEmpty()) ? null : defausse.get(defausse.size()-1);
  }

}
