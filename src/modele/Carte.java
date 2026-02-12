/**
 * Ce package contient les classes liées au modèle du jeu.
 * @author Abdelrahmen Bentahar
 */
package src.modele;

/**
 * La classe {@code Carte} représente une carte dans le jeu.
 * @author Abdelrahmen Bentahar
 */
public class Carte{

  // ATTRIBUTS

  /**
   * L'attribut nom contient le nom de la carte.
   */
  private String nom;

  /**
   * L'attribut cheminImage contient le chemin vers l'image de la carte.
   */
  private String cheminImage;

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe Carte.
   * @param nom de la carte.
   * @param cheminImage chemin de l'image.
   */
  public Carte(String nom, String cheminImage){
    this.nom = nom;
    this.cheminImage = cheminImage;
  }

  // GETTERS ET SETTERS

  /**
   * Retourne le nom de la carte.
   * @return une chaine de caratère correspondant au nom.
   */
  public String getNom(){
    return nom;
  }

  /**
   * Retourne le chemin vers l'image.
   * @return un chemin relative.
   */
  public String getCheminImage(){
    return cheminImage;
  }

}
