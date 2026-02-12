/**
 * Ce package contient les classes liées au modèle du jeu.
 * @author Abdelrahmen Bentahar
 */
package src.modele;

/**
 * La classe {@code Tuile} represente les artefatcs du jeu.
 * Cette classe implemente l'interface {@link Cellule}.
 * @author Abdelrahmen Bentahar
 */
public class Tuile implements Cellule{

  // ATTRIBUTS

  /**
   * L'attribut etat indique l'état de la tuile (NORMALE, INONDEE, SUBMERGEE).
   */
  private Etat etat;

  /**
   * L'attribut nom contient le nom de la tuile.
   */
  private String nom;

  /**
   * L'attribut positionGrille indique la postion de la tuile sur la grille.
   */
  private int positionGrille;

  /**
   * L'attribut cheminImage contient le chemin vers l'image de la tuile.
   */
  private String cheminImage;

  /**
   * L'attribut cheminImageInonde contient le chemin vers l'image inondée de la tuile.
   */
  private String cheminImageInonde;

  /**
   * L'attribut selectionnable indique si la tuile est sélectionnable ou pas.
   */
  private boolean selectionnable;

  /**
   * L'attribut etatSpecial indique si la tuile contient un état spécial (HELIPORT, EAU, FEU, TERRE, AIR).
   */
  private Special etatSpecial;

  // CONSTRUCTEURS

  /**
   * Constructeur de la classe Tuile.
   * @param nom de la tuile.
   * @param cheminImage chemin de l'image.
   * @param etatSpecial  l'état spécial de la tuile ou null.
   */
  public Tuile(final String nom, final String cheminImage, final String etatSpecial){
    this.etat = Etat.NORMALE;
    this.nom = nom;
    this.positionGrille = 0;
    this.cheminImage = cheminImage;
    this.cheminImageInonde = cheminImage.split("[\\.]")[0]+"_Inonde."+cheminImage.split("[\\.]")[1];
    this.selectionnable = false;
    if(etatSpecial != null){
      try {
        this.etatSpecial = Special.valueOf(etatSpecial.toUpperCase());
      } catch (IllegalArgumentException e) {
        this.etatSpecial = null;
      }
    }
  }

  /**
   * Constructeur de la classe Tuile.
   * @param nom de la tuile.
   * @param cheminImage chemin de l'image.
   */
  public Tuile(final String nom, final String cheminImage){
    this(nom, cheminImage, null);
  }

  // METHODES

  /**
   * Asseche la tuile.
   */
  public void assecher(){
    etat = Etat.NORMALE;
  }

  /**
   * Monte le niveau de l'eau.
   * Deviens INONDEE si la tuile été NORMALE.
   * Deviens SUBMERGEE si la tuile été INONDEE.
   */
  public void monterEau(){
    etat = (etat == Etat.NORMALE) ? Etat.INONDEE : Etat.SUBMERGEE;
  }

  /**
   * Vérifie si la tuile a un état spécial.
   * @return true si la tuile a un état spécial sinon false.
   */
  public boolean aEtatSpecial(){
    return (etatSpecial != null) ? true : false;
  }

  // GETTERS ET SETTERS

  /**
   * Vérifie si la tuile est à l'état NORMALE
   * @return true si l'état de la tuile est NORMALE sinon false
   */
  public boolean isNormal(){
    return etat == Etat.NORMALE;
  }

  /**
   * Vérifie si la tuile est à l'état INONDEE
   * @return true si l'état de la tuile est INONDEE sinon false
   */
  public boolean isInondee(){
    return etat == Etat.INONDEE;
  }

  /**
   * Vérifie si la tuile est à l'état SUBMERGEE
   * @return true si l'état de la tuile est SUBMERGEE sinon false
   */
  public boolean isSubmergee(){
    return etat == Etat.SUBMERGEE;
  }

  /**
   * Retourne le nom de la tuile.
   * @return une chaine de caractère representant le nom.
   */
  public String getNom(){
    return nom;
  }

  /**
   * Retourne la position de la tuile dans la grille.
   * @return un entier représentant la position dans la grille, dans l'interval [1, 36].
   */
  @Override
  public int getPositionGrille(){
    return positionGrille;
  }

  /**
   * Retourne le chemin vers l'image.
   * L'image est choisi selon l'état de la tuile.
   * @return une chaine de caractère qui représente le chemin.
   */
  @Override
  public String getCheminImage(){
    switch(etat){
      case NORMALE:
        return cheminImage;
      case INONDEE:
        return cheminImageInonde;
      default:
        return "";
    }
  }

  /**
   * Vérifie si la tuile est sélectionnable.
   * @return true si elle est selectionnable, sinon false.
   */
  @Override
  public boolean getSelectionnable(){
    return selectionnable;
  }

  /**
   * Retourne l'état spécial de la tuile.
   * @return une chaine de caractère (HELIPORT, EAU, FEU, TERRE, AIR) ou null.
   */
  public String getEtatSpecial(){
    return (etatSpecial != null) ? etatSpecial.name() : null;
  }

  /**
   * Modifie la position de la tuile dans la grille.
   * @param i un entier représentant la position dans la grille, dans l'interval [1, 36].
   */
  @Override
  public void setPositionGrille(int i){
    positionGrille = i;
  }

  /**
   * Modifie l'état de selection de la tuile
   * @param b un booléen, true pour que la tuile soit selectionnable sinon false.
   */
  @Override
  public void setSelectionnable(boolean b){
    selectionnable = b;
  }

  // ENUMRATIONS

  /**
   * Cette énumération représente l'état de la tuile.
   * NORMALE, INONDEE, SUBMERGEE
   */
  public enum Etat{
    NORMALE, INONDEE, SUBMERGEE;
  }

  /**
   * Cette énumération represente les état spéciaux de la tuile si elle en a.
   * HELIPORT, EAU, FEU, TERRE, AIR
   */
  public enum Special{
    HELIPORT, EAU, FEU, TERRE, AIR;
  }

}
