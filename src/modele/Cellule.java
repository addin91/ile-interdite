/**
 * Ce package contient les classes liées au modèle du jeu.
 * @author Abdelrahmen Bentahar
 */
package src.modele;

/**
 * L'interface {@code Cellule} définit les opérations que chaque cellule du jeu doit implémenter.
 * Cette interface est implementé par les classes {@link Artefact} et {@link Tuile} pour la grille du jeu.
 * @author Abdelrahmen Bentahar
 */
public interface Cellule{

  /**
   * Retourne la position de la cellule dans la grille.
   * @return un entier représentant la position dans la grille, dans l'interval [1, 36].
   */
  public int getPositionGrille();

  /**
   * Modifie la position de la cellule dans la grille.
   * @param i un entier représentant la position dans la grille, dans l'interval [1, 36].
   */
  public void setPositionGrille(int i);

  /**
   * Retourne le chemin vers l'image.
   * @return une chaine de caractère qui représente le chemin.
   */
  public String getCheminImage();

  /**
   * Vérifie si la cellule est sélectionnable.
   * @return true si elle est selectionnable, sinon false.
   */
  public boolean getSelectionnable();

  /**
   * Modifie l'état de selection de la cellule
   * @param b un booléen, true pour que la cellule soit selectionnable sinon false.
   */
  public void setSelectionnable(boolean b);

}
