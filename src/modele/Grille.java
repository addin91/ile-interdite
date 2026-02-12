/**
 * Ce package contient les classes liées au modèle du jeu.
 * @author Abdelrahmen Bentahar
 */
package src.modele;

import java.util.Collections;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.List;

/**
 * La classe {@code Grille} represente la grille du jeu.
 * La grille est de taille 6x6 et elle peut contenir des {@code Artefact} et des {@code Tuile}.
 * @author Abdelrahmen Bentahar
 */
public class Grille{

  // ATTRIBUTS

  /**
   * L'attribut cellules est un double tableau contenant la grille.
   */
  private List<List<Cellule>> cellules;

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe Grille.
   * @param artefacts la liste des artefacts.
   * @param tuiles la liste des tuiles.
   */
  public Grille(LinkedList<Artefact> artefacts, LinkedList<Tuile> tuiles){
    this.cellules = new ArrayList<>();

    remplissageDesCellules(artefacts, tuiles);
  }

  // METHODES

  /**
   * La méthode remplissageDesCellules initialise l'attribut cellules.
   * Elle place tout les artefacts et les tuiles sur la grille de manière aleatoire.
   * @param artefacts la liste des artefacts.
   * @param tuiles la liste des tuiles.
   */
  private void remplissageDesCellules(LinkedList<Artefact> artefacts, LinkedList<Tuile> tuiles){
    // Mélange les artefacts et les tuiles
    Collections.shuffle(artefacts);
    Collections.shuffle(tuiles);

    // Lignes
    for(int i = 0; i < 6; i++){
      List<Cellule> row = new ArrayList<>();

      // Cellule
      for(int j = 1; j <= 6; j++){
        int p = i*6+j; // position dans la grille de 1 à 36 (6*6)
        // Emplacement des Artefact
        if(p == 1 || p == 6 || p == 31 || p == 36){
          Artefact artefact = artefacts.pollFirst();
          artefact.setPositionGrille(p);
          row.add(artefact);
        }
        // Emplacement vide
        else if(p == 2 || p == 5 || p == 7 || p == 12 || p == 25 || p == 30 || p == 32 || p == 35){
          row.add(null);
        }
        // Emplacement des tuiles
        else{
          Tuile tuile = tuiles.pollFirst();
          tuile.setPositionGrille(p);
          row.add(tuile);
        }
      }
      cellules.add(row);
    }
  }

  /**
   * Renvoie la tuile correspondante à la carte donnée en paramètre.
   * @param carte, carte inondation.
   * @return la tuile correspondant à la carte.
   */
  public Tuile tuileCorrespondante(Carte carte){
    for (List<Cellule> ligne : cellules) {
      for (Cellule cellule : ligne) {
        if (cellule instanceof Tuile) {
          Tuile tuile = (Tuile) cellule;
          if(tuile.getNom() == carte.getNom()){
            return tuile;
          }
        }
      }
    }
    return null;
  }

  /**
   * Renvoie la cellule correspondante à la position donnée en paramètre.
   * @param position un entier dans l'interval [1, 36].
   * @return la cellule correspondant à la postion.
   */
  public Cellule celluleCorrespandonte(int position){
    int y = (position-1) / 6;
    int x = (position-1) % 6;
    return (position > 0 && position <= 36) ? cellules.get(y).get(x) : null;
  }

  /**
   * Renvoie une liste de tuile adjacente (sauf diagonale) à la cellule donnée en paramètre.
   * @param c une cellule du jeu.
   * @return une list de tuile.
   */
  public List<Tuile> tuileVoisines(Cellule c){
    List<Cellule> voisines = new ArrayList<Cellule>();
    int x,y;
    for(y = 0; y < 6; y++){
      x = cellules.get(y).indexOf(c);
      if(x > -1){
        if(y>0) voisines.add(cellules.get(y-1).get(x));
        if(y<5) voisines.add(cellules.get(y+1).get(x));
        if(x>0) voisines.add(cellules.get(y).get(x-1));
        if(x<5) voisines.add(cellules.get(y).get(x+1));
        break;
      }
    }
    return testeTuileVoisine(voisines);
  }

  /**
   * Vérifier si les tuiles ne sont pas submergées.
   * @param voisines une list de tuile à vérifier.
   * @return une list de tuile vérifié.
   */
  private List<Tuile> testeTuileVoisine(List<Cellule> voisines){
    List<Tuile> voisinesTuile = new ArrayList<Tuile>();
    for(Cellule cellule : voisines){
      if(cellule instanceof Tuile){
        Tuile tuile = (Tuile) cellule;
        if(!tuile.isSubmergee()){
          voisinesTuile.add(tuile);
        }
      }
    }
    return voisinesTuile;
  }

  /**
   * Vérifie on peut se déplacer sur la nouvelle position.
   * Vérifie si la nouvelle position est dans l'interval [1, 36] et si la nouvelle position est sur une tuile non submergée.
   * @param positionActuelle un entier représentant la position actuelle.
   * @param i un entier représentant le déplacement à faire.
   * @return true si il peut se deplacer à cette nouvelle position, sinon false.
   */
  public boolean peutDeplacer(int positionActuelle, int i){
    int nouvellePosition = positionActuelle + i;
    int ya = (positionActuelle-1)/6;
    int yn = (nouvellePosition-1)/6;
    int xn = (nouvellePosition-1)%6;
    if (nouvellePosition > 0 && nouvellePosition <= 36 && cellules.get(yn).get(xn) instanceof Tuile){
      Tuile tuile = (Tuile) cellules.get(yn).get(xn);
      if(!tuile.isSubmergee()){
        return true;
      }
    }
    return false;
  }

  // GETTERS ET SETTERS

  /**
   * Retourne la grille du jeu.
   * @return une double liste contenant la grille du jeu.
   */
  public List<List<Cellule>> getCellules(){
    return cellules;
  }

}
