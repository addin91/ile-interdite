/**
 * Ce package contient les classes liées au modèle du jeu.
 * @author Abdelrahmen Bentahar
 */
package src.modele;

/**
 * La classe {@code Artefact} represente les artefatcs du jeu.
 * Cette classe implemente l'interface {@link Cellule}.
 * @author Abdelrahmen Bentahar
 */
public class Artefact implements Cellule{

  // ATTRIBUTS

  /**
   * L'attribut element contient l'element de l'artefact (Eau, Feu, Air, Terre).
   */
  private String element;

  /**
   * L'attribut recupere indique si l'artefact a été récupéré.
   */
  private boolean recupere;

  /**
   * L'attribut positionGrille indique la postion de l'artefact sur la grille.
   */
  private int positionGrille;

  /**
   * L'attribut cheminImage contient le chemin vers l'image de l'artefact correspondant.
   */
  private String cheminImage;

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe Artefact.
   * @param element l'element de l'artefact (Eau, Feu, Air, Terre).
   * @param cheminImage chemin de l'image.
   */
  public Artefact(final String element, final String cheminImage){
    this.element = element;
    this.recupere = false;
    this.positionGrille = 0;
    this.cheminImage = cheminImage;
  }

  // METHODES

  /**
   * Marque l'artefact comme étant récupéré
   */
  public void recuperer(){
    recupere = true;
  }

  // GETTERS ET SETTERS

  /**
   * Retourne l'element de l'artefact.
   * @return (EAU ou FEU ou TERRE ou AIR).
   */
  public String getElement(){
    return element;
  }

  /**
   * Retourne si l'artefact a été récupéré.
   * @return true si l'element a été récupéré sinon false.
   */
  public boolean getRecupere(){
    return recupere;
  }

  /**
   * Retourne la position de l'artefact dans la grille.
   * @return un entier représentant la position dans la grille, dans l'interval [1, 36].
   */
  @Override
  public int getPositionGrille(){
    return positionGrille;
  }

  /**
   * Retourne le chemin vers l'image.
   * @return une chaine de caractère qui représente le chemin.
   */
  @Override
  public String getCheminImage(){
      return cheminImage;
  }

  /**
   * Vérifie si l'artefact est sélectionnable.
   * @return false, car l'artefact ne peut pas être sélectionné.
   */
  @Override
  public boolean getSelectionnable(){
    return false;
  }

  /**
   * Modifie la position de l'artefact.
   * @param i un entier représentant la position dans la grille, dans l'interval [1, 36].
   */
  @Override
  public void setPositionGrille(int i){
    positionGrille = i;
  }

  /**
   * Méthode qui ne fait rien, utilisée pour respecter l'interface {@link Cellule}.
   * @param b le paramètre est un boolean qui n'est pas utilisé.
   */
  @Override
  public void setSelectionnable(boolean b){}

}
