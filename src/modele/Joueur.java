/**
 * Ce package contient les classes liées au modèle du jeu.
 * @author Abdelrahmen Bentahar
 */
package src.modele;

import src.modele.Carte;
import java.util.ArrayList;
import java.util.List;

/**
 * La classe {@code Joueur} représente un joueur dans le jeu.
 * @author Abdelrahmen Bentahar
 */
public class Joueur{

  // ATTRIBUTS

  /**
   * L'attribut nom contient le nom du joueur.
   */
  private String nom;

  /**
   * L'attribut cheminImage contient le chemin vers l'image de l'artefact correspondant.
   */
  private String cheminImage;

  /**
   * L'attribut positionGrille indique la postion de l'artefact sur la grille.
   */
  private int positionGrille;

  /**
   * L'attribut clePossede contient une liste des clés que le joueur posséde.
   */
  private List<Carte> clePossede;

  /**
   * L'attribut rôle contient le rôle spécial du joueur (PILOTE, INGENIEUR, EXPLORATEUR, NAVIGATEUR, PLONGEUR, MESSAGER).
   */
  private Role role;

  /**
   * L'attribut selectionne indique si le joueur a été selectionné ou pas.
   */
  private boolean selectionne;

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe Joueur.
   * @param nom du joueur.
   * @param role spécial du joueur (PILOTE, INGENIEUR, EXPLORATEUR, NAVIGATEUR, PLONGEUR, MESSAGER).
   */
  public Joueur(final String nom, final String role){
    this.nom = nom;
    this.positionGrille = 0;
    this.clePossede = new ArrayList<Carte>();
    try {
      this.role = Role.valueOf(role.toUpperCase());
      this.cheminImage = "assets/ressources/pions/"+role.toLowerCase()+".png";
    } catch (IllegalArgumentException e) {
      this.role = null;
      this.cheminImage = "";
    }
  }

  // METHODES

  /**
   * Supprime la clé de la possession du joueur.
   * @param cle à supprimer.
   */
  public void supprimerClePossede(Carte cle){
    clePossede.remove(cle);
  }

  // GETTERS ET SETTERS

  /**
   * Retourne le nom du joueur.
   * @return une chaine de caractère representant le nom du joueur.
   */
  public String getNom(){
    return nom;
  }

  /**
   * Retourne le chemin vers l'image.
   * @return une chaine de caractère qui représente le chemin.
   */
  public String getCheminImage(){
      return cheminImage;
  }

  /**
   * Retourne la position du joueur dans la grille.
   * @return un entier représentant la position dans la grille, dans l'interval [1, 36].
   */
  public int getPositionGrille(){
    return positionGrille;
  }

  /**
   * Retourne les clès possédées par le joueur.
   * @return une liste de carte.
   */
  public List<Carte> getClesPossede(){
    return clePossede;
  }

  /**
   * Retourne le rôle du joueur.
   * @return une chaine de caractère representant le rôle.
   */
  public String getRole(){
    return role.name();
  }

  /**
   * Vérifie si le joueur est sélectionné..
   * @return true si le joueur est sélectionné sinon false.
   */
  public boolean getSelectionne(){
    return selectionne;
  }

  /**
   * Retourne le chemin vers l'image du rôle du joueur.
   * @return une chaine de caractère qui représente le chemin.
   */
  public String getCheminImageCarte() {
    return "assets/ressources/personnages/"+role.name().toUpperCase()+".png";
  }

  /**
   * Modifie la position du joueur.
   * @param i un entier représentant la position dans la grille, dans l'interval [1, 36].
   */
  public void setPositionGrille(int i){
    positionGrille = i;
  }

  /**
   * Ajoute une clé pour le joueur.
   * @param cle à ajouter au joueur.
   */
  public void setClePossede(Carte cle){
    if(clePossede.size() < 5) clePossede.add(cle);
  }

  /**
   * Modifie l'état de selection du joueur.
   * @param b un booléen, true si le joueur est à selectionner sinon false.
   */
  public void setSelectionne(boolean b){
    selectionne = b;
  }

  // ENUMRATION

  /**
   * Cette énumération represente les rôles spéciaux des joueurs.
   * PILOTE, INGENIEUR, EXPLORATEUR, NAVIGATEUR, PLONGEUR, MESSAGER
   */
  public enum Role{
    PILOTE, INGENIEUR, EXPLORATEUR, NAVIGATEUR, PLONGEUR, MESSAGER;
  }
}
