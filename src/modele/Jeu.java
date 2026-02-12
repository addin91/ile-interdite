/**
 * Ce package contient les classes liées au modèle du jeu.
 * @author Abdelrahmen Bentahar
 */
package src.modele;

import src.pattern.Observable;
import src.vue.JeuxFrame;

import java.util.List;
import java.util.ArrayList;

/**
 * La classe {@code Jeu} represente le jeu.
 * Cette classe gère toute la logique du jeu.
 * La classe étend le pattern {@link Observable}.
 * @author Abdelrahmen Bentahar
 */
public class Jeu extends Observable{

  // ATTRIBUTS

  /**
   * grille correspand à la grille du jeu.
   * Elle contient toute les données avec les tuiles et artefact.
   */
  private Grille grille;

  /**
   * piocheCarteInondation représente la pioche des cartes inondation.
   */
  private Pioche piocheCarteInondation;

  /**
   * piocheCle représente la pioche des clés.
   */
  private Pioche piocheCle;

  /**
   * joueurActif est le joueur courant qui est entrain de joueur.
   */
  private Joueur joueurActif;

  /**
   * joueurs la liste de tout les joueurs du jeu.
   */
  private List<Joueur> joueurs;

  /**
   * actionsRestantes indique le nombre d'actions restantes avant la fin du tour.
   */
  private int actionsRestantes;

  /**
   * actionSpecialRestantes indique le nombre d'actions spécial restantes pour le tour.
   */
  private double actionSpecialRestantes;

  /**
   * modeAsseche indique si le mode asséchement est activé.
   * Ce mode permet de selectionner une tuile inondée adjacentes pour l'assécher.
   */
  private boolean modeAsseche;

  /**
   * modeSupprimerCle indique si le mode suppression de clé est activé.
   * Ce mode permet de selectionner une clé pour la supprimer.
   */
  private boolean modeSupprimerCle;

  /**
   * modeDonnerCle indique si le mode don de clé est activé.
   * Ce mode permet de selectionner une clé pour la donner.
   */
  private boolean modeDonnerCle;

  /**
   * modeSacDeSable indique si l'action spécial "Sac de Sable" est activé.
   * Ce mode permet de selectionner une tuile inondée sur toute la grille pour l'assécher.
   */
  private boolean modeSacDeSable;

  /**
   * modeHelicoptere indique si le mode hélicoptère est activé.
   * Ce mode permet de selectionner une tuile non submergée sur toute la grille pour s'y envoler.
   */
  private boolean modeHelicoptere;

  /**
   * modeSelectionnerJoueurs indique si le mode sélection des joueurs est activé.
   * Ce mode permet de selectionner un joueur parmi les joueurs du jeu.
   */
  private boolean modeSelectionnerJoueurs;

  /**
   * artefactRecupere est une liste des artefacts déjà récupéré et vide si y'a aucun artefact récupéré.
   */
  private List<Artefact> artefactRecupere;

  /**
   * etatDuJeu indique l'état actuel du jeu (EN_COURS, GAGNE, PERDU).
   *
   */
  private EtatJeu etatDuJeu;

  /**
   * message est un attribut qui permet d'afficher un message personnalisé à l'utilisateur sur le jeu.
   */
  private String message;

  // CONSTRUCTEUR

  /**
   * Constructeur de la classe Jeu.
   * @param grille du jeu déjà initialisé.
   * @param piocheCarteInondation la pioche des cartes inondation.
   * @param piocheCle la pioche des clés.
   * @param joueurs la liste des joueurs du jeu.
   */
  public Jeu(final Grille grille, final Pioche piocheCarteInondation, final Pioche piocheCle, final List<Joueur> joueurs){
    this.grille = grille;
    this.piocheCarteInondation = piocheCarteInondation;
    this.piocheCle = piocheCle;
    this.joueurs = joueurs;
    this.modeAsseche = false;
    this.modeSupprimerCle = false;
    this.modeDonnerCle = false;
    this.artefactRecupere = new ArrayList<Artefact>();
    this.etatDuJeu = EtatJeu.EN_COURS;
    this.message = "";
    changementJoueurActif();
    debutJeu();
  }

  // METHODES

  /**
   * La méthode debutJeu lance l'affichage graphique du jeu.
   */
  public void debutJeu(){
    JeuxFrame jf = new JeuxFrame(this);
  }

  /**
   * La méthode monterEau pioche une carte inondation et fais monter l'eau sur la tuile correspondante.
   */
  public void monterEau(){
      Carte carte = piocheCarteInondation.piocher();
      if(carte != null){
        Tuile tuile = grille.tuileCorrespondante(carte);
        tuile.monterEau();
        if(tuile.isInondee()){
          piocheCarteInondation.placerCarteDefausse(carte);
        }
      }
  }

  /**
   * La méthode tirerCle pioche clé (80%) ou rien (20%) et la donne au joueur Actif.
   * Si la clé tiré est une clé "Montée des Eaux" alors la tuile du joueur Actif subi la monté de l'eau.
   */
  public void tirerCle(){
    if(Math.random() < 0.80){
      Carte carte = piocheCle.piocher();
      if(carte.getNom().equalsIgnoreCase("Montée des Eaux")){
        Tuile tuile = (Tuile) grille.celluleCorrespandonte(joueurActif.getPositionGrille());
        tuile.monterEau();
        piocheCarteInondation.remettreDefauseDansPile();
        piocheCle.placerCarteDefausse(carte);
      }
      else if(carte != null) joueurActif.setClePossede(carte);
    }
  }

  /**
   * La méthode deplacerJoueur déplace le pion du joueur selon la direction donné en paramètre.
   * @param direction du déplacement.
   */
  public void deplacerJoueur(String direction){
    int i;
    switch (direction) {
        case "haut":
          faireDeplacer(-6);
          break;
        case "bas":
          faireDeplacer(6);
          break;
        case "gauche":
          faireDeplacer(-1);
          break;
        case "droite":
          faireDeplacer(1);
          break;
    }
  }

  /**
   * La méthode faireDeplacer fait déplacer le joueur, si c'est possible.
   * @param i un entier distance du déplacement.
   */
  private void faireDeplacer(int i){
    int position = joueurActif.getPositionGrille();
    if( ((position-1)/6 == (position+i-1)/6 || !(Math.abs(i)==1)) && grille.peutDeplacer(position, i)){
      joueurActif.setPositionGrille(position+i);
      message = "Vous vous êtes déplacé";
      actionRealise();
      return;
    }else if(joueurActif.getRole().equalsIgnoreCase("PLONGEUR")){
      for(int j = 2; j < 6; j++){
        if(((position-1)/6 == (position+i*j-1)/6 || !(Math.abs(i)<6)) && grille.peutDeplacer(position, i*j)){
          joueurActif.setPositionGrille(position+i*j);
          message = "Vous vous êtes déplacé";
          actionRealise();
          return;
        } else message = "Vous pouvez pas vous déplacer sur cette endroit";
      }
    } else message = "Vous pouvez pas vous déplacer sur cette endroit";
    notifyObservers();
  }

  /**
   * La méthode recupererArtefact vérifie si c'est possible de récupérer l'artefact et si oui elle récupére l'artefact.
   * Condition : Être sur la bonne tuile artefact, avoir le minimum de clé, ne pas avoir déjà récupéré l'artefact.
   */
  public void recupererArtefact(){
    int position = joueurActif.getPositionGrille();
    Tuile tuile = (Tuile) grille.celluleCorrespandonte(position);
    if(tuile.aEtatSpecial() && tuile.getEtatSpecial() != "HELIPORT"){
      // recuperer artefact
      Artefact artefact = null;
      for (int i : new int[]{1, 6, 31, 36}) {
        artefact = (Artefact) grille.celluleCorrespandonte(i);
        if(artefact.getElement().equalsIgnoreCase(tuile.getEtatSpecial())){
          break;
        }
      }
      // Voir le nombre de carte correspandont
      List<Carte> cartesArtefact = new ArrayList<Carte>();
      for(Carte carte : joueurActif.getClesPossede()){
        if(carte.getNom() == artefact.getElement()){
          cartesArtefact.add(carte);
        }
      }
      int nbCarteNecessaire = 2;
      if(cartesArtefact.size() >= nbCarteNecessaire && !artefactRecupere.contains(artefact)){
        artefact.recuperer();
        for(int i = 0; i < nbCarteNecessaire; i++){
          joueurActif.supprimerClePossede(cartesArtefact.get(i));
          piocheCle.placerCarteDefausse(cartesArtefact.get(i));
        }
        artefactRecupere.add(artefact);
        message = "Vous avez recupéré l'artefact " + artefact.getElement();
        actionRealise();
      } else {
        message = "Vous pouvez pas récuperer l'artefact";
        if(artefactRecupere.contains(artefact)) message += " car vous avez déjà récupéré cette artefact";
        else if(cartesArtefact.size() < nbCarteNecessaire) message += " car vous avez moins de " + nbCarteNecessaire + " clés";
      }

    } else message = "Vous pouvez pas récupérer d'artefact sur cette tuile";

    notifyObservers();
  }

  /**
   * La méthode senvoler vérifie fait envoler le pilote si il a pas déja utilisé son pouvoir.
   * Elle vérifie aussi si la partie est gagné et si le joueur actif a une clé hélicoptére pour s'enfuir de l'ile.
   * Sinon elle lance la méthode activerModeHelicoptere.
   */
  public void senvoler(){
    int positionReference = joueurActif.getPositionGrille();
    // Teste si la partie est gagné pour s'enfuire de l'ile
    Tuile tuile = (Tuile) grille.celluleCorrespandonte(positionReference);
    if(tuile.getNom() == "Heliport" && artefactRecupere.size() == 4){
      for(Carte carte : joueurActif.getClesPossede()){
        if(carte.getNom() == "Hélicoptère"){
           etatDuJeu=EtatJeu.GAGNE;
           message="Vous avez gagné";
           notifyObservers();
          return ;
        }
      }
      message="Vous avez pas de clé Hélicoptère";
    }
    // S'envoler pour le pilote
    else if(joueurActif.getRole().equalsIgnoreCase("PILOTE") && actionSpecialRestantes > 0.0) {
      selectionnerLesCellulesNonSubmerge();
      actionSpecialRestantes--;
      message = "Selectionnez une tuile sur laquelle s'envoler";
      notifyObservers();
      return ;
    }
    // Active le mode hélicoptere
    else activerModeHelicoptere();
  }

  /**
   * La méthode activerModeHelicoptere vérifie si le joueur a une clé hélicoptére et active le modeHelicoptere si c'est le cas.
   */
  private void activerModeHelicoptere(){
    for(Carte carte : joueurActif.getClesPossede()){
      if(carte.getNom() == "Hélicoptère"){
        modeHelicoptere = true;
        selectionnerLesCellulesNonSubmerge();
        message = "Selectionnez une tuile sur laquelle s'envoler";
        break;
      }
    }
    if(!modeHelicoptere){
      message="Vous avez pas de clé Hélicoptère";
    }
    notifyObservers();
  }

  /**
   * La méthode selectionnerLesCellulesNonSubmerge met toute les cellule (Tuile) non subermergé à true.
   */
  private void selectionnerLesCellulesNonSubmerge(){
    Cellule celluleActuel = grille.celluleCorrespandonte(joueurActif.getPositionGrille());
    for(List<Cellule> ligne : grille.getCellules()){
      for(Cellule cellule : ligne){
        if(cellule instanceof Tuile && cellule != celluleActuel){
          Tuile tuile = (Tuile) cellule;
          if(!tuile.isSubmergee()) tuile.setSelectionnable(true);
        }
      }
    }
  }

  /**
   * La méthode deplacer permet de déplacer une joueur à la cellule c donné en paramètre.
   * Permet au navigateur de faire déplacer le joueur qu'il a séléctionné sur la tuile qu'il a choisi.
   * Permet aussi de faire déplacer le joueur avec le modeHelicoptere.
   * @param c la cellule sur laquel déplacer.
   */
  public void deplacer(Cellule c){
    if(joueurActif.getRole().equalsIgnoreCase("NAVIGATEUR")){
      for(Joueur joueur : joueurs){
        if(joueur.getSelectionne()){
          deselectionnerToutesLesCellules();
          joueur.setPositionGrille(c.getPositionGrille());
          message = "Vous avez déplacé " + joueur.getNom();
          joueur.setSelectionne(false);
          actionRealise();
          return;
        }
      }
    }
    joueurActif.setPositionGrille(c.getPositionGrille());
    message = "Vous vous êtes déplacé";
    deselectionnerToutesLesCellules();
    if(modeHelicoptere){
      for(Carte cle : joueurActif.getClesPossede()){
        if(cle.getNom() == "Hélicoptère"){
          joueurActif.supprimerClePossede(cle);
          piocheCle.placerCarteDefausse(cle);
          modeHelicoptere = false;
          break;
        }
      }
      notifyObservers();
    } else actionRealise();
  }

  /**
   * La méthode activerModeSupprimerCle active le mode de suppression de clé si le joueur a au moins une clé.
   */
  public void activerModeSupprimerCle(){
    if(joueurActif.getClesPossede().size() > 0){
      modeSupprimerCle = true;
      message = "Choisissez une clé à supprimer";
    } else message = "Vous pouvez pas supprimer de clé car vous en avez pas";
    notifyObservers();
  }

  /**
   * La méthode supprimerCle supprime la clé donné en paramètre au joueurActif.
   * @param cle à supprimer
   */
  public void supprimerCle(Carte cle){
    modeSupprimerCle = false;
    joueurActif.supprimerClePossede(cle);
    piocheCle.placerCarteDefausse(cle);
    message = "Vous avez supprimé la clé " + cle.getNom();
    actionRealise();
  }

  /**
   * La méthode activerModeDonnerCle active le mode de don de clé si le joueur Actif a au moins une clé et que le joueur à qui donner a maximum 4 clés
   * Permet aussi au messager de selectionner un joueur et la clé pour le don.
   */
  public void activerModeDonnerCle(){
    int position = joueurActif.getPositionGrille();
    if(joueurActif.getClesPossede().size() > 0){
      if(joueurActif.getRole().equalsIgnoreCase("messager") && !modeSelectionnerJoueurs){
        modeSelectionnerJoueurs = true;
        message = "Selectionnez un joueur à qui donner une clé";
      }
      else if(joueurActif.getRole().equalsIgnoreCase("messager") && modeSelectionnerJoueurs){
        modeSelectionnerJoueurs = false;
        for(Joueur joueur : joueurs){
          if(joueur.getSelectionne() && joueur.getClesPossede().size()<5){
            modeDonnerCle = true;
            message = "Choisissez une clé à donner à " + joueur.getNom();
            break;
          } else message = "Vous pouvez pas donner de clé à " + joueur.getNom() + " car il a déjà 5 clés";
        }
      }
      else{
        for(Joueur joueur : joueurs){
          if((joueur.getPositionGrille() == position && joueur != joueurActif) && joueur.getClesPossede().size()<5){
            modeDonnerCle = true;
            message = "Choisissez une clé à donner";
            break;
          }
          if(joueur.getClesPossede().size()>=5)message = "Vous pouvez pas donner de clé car le joueur sur votre case a déjà 5 clés";
          else message = "Vous pouvez pas donner de clé car il y a pas de joueur sur votre case";
        }
      }
    } else message = "Vous pouvez pas donner de clé car vous en avez pas";
    notifyObservers();
  }

  /**
   * La méthode donnerCle donne la clé donné en paramètre au joueur sur la même tuile que le joueur actif.
   * Pour le messager donne la clé au joueur sélectionné.
   * @param cle à donner
   */
  public void donnerCle(Carte cle){
      int position = joueurActif.getPositionGrille();
      if(joueurActif.getRole().equalsIgnoreCase("messager")){
        for(Joueur joueur : joueurs){
          if(joueur.getSelectionne() && joueur.getClesPossede().size()<5){
            joueurActif.supprimerClePossede(cle);
            joueur.setClePossede(cle);
            modeDonnerCle = false;
            joueur.setSelectionne(false);
            message = "Vous avez donné la clé " + cle.getNom() + " à " + joueur.getNom();
            break;
          }
        }
      }
      else{
        for(Joueur joueur : joueurs){
          if((joueur.getPositionGrille() == position && joueur != joueurActif) && joueur.getClesPossede().size()<5){
            joueurActif.supprimerClePossede(cle);
            joueur.setClePossede(cle);
            modeDonnerCle = false;
            message = "Vous avez donné la clé " + cle.getNom() + " à " + joueur.getNom();
            break;
          }
        }
      }
    actionRealise();
  }

  /**
   * La méthode assecher asseche la Cellule t donné en paramètre.
   * Pour l'ingénieur permet de sélectionner une deuxieme Cellule a assécher.
   * @param t la cellule à assécher.
   */
  public void assecher(Cellule t){
    Tuile tuile = (Tuile) t;
    tuile.assecher();
    message = "Vous avez asseché la tuile " + tuile.getNom();
    modeAsseche = false;
    deselectionnerToutesLesCellules();
    if(modeSacDeSable){
      for(Carte cle : joueurActif.getClesPossede()){
        if(cle.getNom() == "Sac de Sable"){
          joueurActif.supprimerClePossede(cle);
          piocheCle.placerCarteDefausse(cle);
          modeSacDeSable = false;
          notifyObservers();
          return;
        }
      }
    }

    if(joueurActif.getRole().equalsIgnoreCase("INGENIEUR")){
      actionSpecialRestantes-=0.5;
      if(actionSpecialRestantes > 0){
        message = "Il vous reste 1 tuile à assecher gratuitement";
        notifyObservers();
        activerModeAsseche();
      }
      else{
        actionSpecialRestantes=1;
        actionRealise();
      }
      return;
    }
    actionRealise();
  }

  /**
   * La méthode activerModeAsseche active le modeAsseche et met à sélectionnable les tuiles inondé adjacentes.
   * Pour l'explorateur selectionne aussi les tuiles inondé diagonale.
   */
  public void activerModeAsseche(){
    int positionJoueurActif = joueurActif.getPositionGrille();
    Cellule celluleActuelle = grille.celluleCorrespandonte(positionJoueurActif);
    List<Tuile> celluleAssechable = grille.tuileVoisines(celluleActuelle);
    celluleAssechable.add((Tuile) celluleActuelle);
    for(Tuile tuile : celluleAssechable){
      if(tuile.isInondee()){
        if(!modeAsseche) deselectionnerToutesLesCellules();
        tuile.setSelectionnable(true);
        modeAsseche = true;
        message = "Selectionnez une tuile à assecher";
        if(joueurActif.getRole().equalsIgnoreCase("INGENIEUR") && actionSpecialRestantes == 0.5) message = "Selectionnez 2ème tuile à assecher";
      }
    }
    if(joueurActif.getRole().equalsIgnoreCase("EXPLORATEUR")){
      int position = joueurActif.getPositionGrille();
      for(int i : new int[]{-5, -7, 5, 7}){
        Cellule cellule = grille.celluleCorrespandonte(position-i);
        if(cellule instanceof Tuile){
          Tuile tuile = (Tuile) cellule;
          if(tuile.isInondee()) {
            if(!modeAsseche) deselectionnerToutesLesCellules();
            tuile.setSelectionnable(true);
            modeAsseche = true;
            message = "Selectionnez une tuile à assecher";
          }
        }
      }
    }
    if(!modeAsseche) message = "Il y a aucune tuile à assecher";
    if(joueurActif.getRole().equalsIgnoreCase("INGENIEUR") && !modeAsseche){
      message = "Il y a pas de tuile supplémentaire à assecher";
      actionRealise();
      return;
    }
    notifyObservers();
  }

  /**
   * La méthode activerModeAssecheSacDeSable active le modeSacDeSable si le joueurActif a une clé sac de sable, et met à sélectionnable toute les tuiles inondé de la grille.
   */
  public void activerModeAssecheSacDeSable(){
    for(Carte cle : joueurActif.getClesPossede()){
      if(cle.getNom() == "Sac de Sable"){
        for(List<Cellule> ligne : grille.getCellules()){
          for(Cellule cellule : ligne){
            if(cellule instanceof Tuile){
              Tuile tuile = (Tuile) cellule;
              if(tuile.isInondee()){
                tuile.setSelectionnable(true);
                  modeAsseche = true;
                  modeSacDeSable = true;
                  message = "Choisissez une tuile à assecher avec le Sac de Sable";
              }
            }
          }
        }
        break;
      }
      message = "Vous avez pas de clé Sac de Sable";
    }
    notifyObservers();
  }

  /**
   * La méthode joueurSelectionnee selectionne le joueur donné en paramètre.
   * Si joueur actif messager pour activer le mode donnerCle.
   * Si joueur actif NAVIGATEUR pour mettre a selectionnable l'ensemble des 1 ou 2 tuiles adjacentes.
   * @param j, joueur à sélectionné.
   */
  public void joueurSelectionnee(Joueur j){
    if(joueurActif.getRole().equalsIgnoreCase("MESSAGER")){
      j.setSelectionne(true);
      message = "Choisissez une clé à donner à " + j.getNom();
      activerModeDonnerCle();
    }
    else if(joueurActif.getRole().equalsIgnoreCase("NAVIGATEUR")){
      j.setSelectionne(true);
      message = "Selectionnez une tuile sur laquelle déplacer " + j.getNom();
      Cellule celluleJoueurSelectionne = grille.celluleCorrespandonte(j.getPositionGrille());
      for(Cellule cellule : grille.tuileVoisines(celluleJoueurSelectionne)){
        for(Cellule c : grille.tuileVoisines(cellule)){
          c.setSelectionnable(true);
        }
        cellule.setSelectionnable(true);
      }
      celluleJoueurSelectionne.setSelectionnable(false);
      notifyObservers();
    }
  }

  /**
   * La méthode actionRealise est appelé à chaque action réalisé qui enleve une action du compte.
   * Décrémente de 1 le compteur d'action restante.
   * Pour l'explorateur sélectionne les tuiles, non subermergé diagonale.
   */
  private void actionRealise(){
    actionsRestantes--;
    if(joueurActif.getRole().equalsIgnoreCase("EXPLORATEUR")){
      deselectionnerToutesLesCellules();
      int position = joueurActif.getPositionGrille();
      for(int i : new int[]{-5, -7, 5, 7}){
        if(grille.peutDeplacer(position, i)) grille.celluleCorrespandonte(position+i).setSelectionnable(true);
      }
    }
    if(actionsRestantes < 1) finDeTour();
    else notifyObservers();

  }

  /**
   * La méthode changementJoueurActif change de joueur actif, remet les compteurs a nouveau.
   * Vérifie si tout les joueur sont sur une tuile non subermergé. Si c'est pas le cas il déplace les joueurs sur une case adjacentes non submergé.
   * Pour les roles pilotes, plongeur et explorateur utilisation de leur pouvoir si pas possible d'aller sur une tuile adjacentes non submergé.
   * Si y'a pas de tuile non submergé où aller donc partie perdu.
   */
  private void changementJoueurActif(){
    int index = joueurs.indexOf(joueurActif);
    if(index == -1 || index+1 == joueurs.size()){
      joueurActif = joueurs.get(0);
    }else{
      joueurActif = joueurs.get(index+1);
    }
    actionsRestantes = 3;
    actionSpecialRestantes = 1;
    if(index != -1){
      for (Joueur joueur : joueurs) {
          int pos = joueur.getPositionGrille();
          Tuile tuileActuelle = (Tuile) grille.celluleCorrespandonte(pos);
          // Si la tuile est submergée
          if (tuileActuelle.isSubmergee()) {
              boolean deplace = false;
              List<Tuile> voisines = grille.tuileVoisines(tuileActuelle);
              for (Tuile voisine : voisines) {
                  if (!voisine.isSubmergee()) {
                      joueur.setPositionGrille(voisine.getPositionGrille());
                      deplace = true;
                      break;
                  }
              }
              if(!deplace && joueur.getRole().equalsIgnoreCase("PLONGEUR")){
                int position = joueur.getPositionGrille();
                int y = (position-1)/6;
                for(int x = 0; x < 6; x++){
                  Cellule cellule = grille.celluleCorrespandonte(y*6+(x+1));
                  if(cellule instanceof Tuile){
                    Tuile tuile = (Tuile) cellule;
                    if (!tuile.isSubmergee()) {
                        joueur.setPositionGrille(y*6+(x+1));
                        deplace = true;
                        break;
                    }
                  }
                }
                int x = (position-1)%6;
                for(y = 0; y < 6; y++){
                  Cellule cellule = grille.celluleCorrespandonte(y*6+(x+1));
                  if(cellule instanceof Tuile){
                    Tuile tuile = (Tuile) cellule;
                    if (!tuile.isSubmergee()) {
                        joueur.setPositionGrille(y*6+(x+1));
                        deplace = true;
                        break;
                    }
                  }
                }
              }
              else if(!deplace && joueur.getRole().equalsIgnoreCase("PILOTE")){
                for(List<Cellule> ligne : grille.getCellules()){
                  for(Cellule cellule : ligne){
                    if(cellule instanceof Tuile){
                      Tuile tuile = (Tuile) cellule;
                      if (!tuile.isSubmergee()) {
                          joueur.setPositionGrille(tuile.getPositionGrille());
                          deplace = true;
                          break;
                      }
                    }
                  }
                }
              }
              else if(!deplace && joueur.getRole().equalsIgnoreCase("EXPLORATEUR")){
                int position = joueurActif.getPositionGrille();
                for(int i : new int[]{-5, -7, 5, 7}){
                  Cellule cellule = grille.celluleCorrespandonte(position-i);
                  if(cellule instanceof Tuile){
                    Tuile tuile = (Tuile) cellule;
                    if(!tuile.isSubmergee()) {
                      joueur.setPositionGrille(tuile.getPositionGrille());
                      return;
                    }
                  }
                }
              }
              if(!deplace)  etatDuJeu=EtatJeu.PERDU;
          }
      }
    }
    if(joueurActif.getRole().equalsIgnoreCase("EXPLORATEUR")){
      int position = joueurActif.getPositionGrille();
      for(int i : new int[]{-5, -7, 5, 7}){
        if(grille.peutDeplacer(position, i)) {
          Cellule cellule = grille.celluleCorrespandonte(position+i);
          cellule.setSelectionnable(true);
        }
      }
    }
    if(joueurActif.getRole().equalsIgnoreCase("NAVIGATEUR")){
      modeSelectionnerJoueurs = true;
    }
    message = "C'est au tour de " + joueurActif.getNom();
  }

  /**
   * La méthode deselectionnerToutesLesCellules met selectionnable à false pour toutes les tuiles du jeu.
   */
  public void deselectionnerToutesLesCellules(){
    for(List<Cellule> ligne : grille.getCellules()){
      for(Cellule c : ligne){
        if(c instanceof Tuile) c.setSelectionnable(false);
      }
    }
  }

  /**
   * La méthode finDeTour remet tout les modes à false, déselectionner toutes les cellules, tire 2 clé et les donne au joueur actif, fais monter l'eau pour 3 tuiles, teste si la partie est perdu.
   * Si la parti est pas perdu alors il y a changement joueur actif.
   */
  public void finDeTour(){
    modeAsseche = false;
    modeSupprimerCle = false;
    modeDonnerCle = false;
    modeSelectionnerJoueurs = false;
    deselectionnerToutesLesCellules();
    for(int i = 0; i < 2; i++){
      tirerCle();
    }
    for(int i = 0; i < 3; i++){
      monterEau();
    }
    if(partiePerdu()) etatDuJeu=EtatJeu.PERDU;
    changementJoueurActif();


    notifyObservers();
  }

  /**
   * La méthode partiePerdu teste si la parti est perdu.
   * Condition : Il y a plus de tuile heliport, il y a plus les 2 tuiles spécial artefact avant d'avoir récupéré l'artefact.
   * @return true si la partie est perdu sinon false.
   */
  public boolean partiePerdu(){
    boolean heliportNoye = false;
    int nbTuilesNoyeEau = 0, nbTuilesNoyeFeu = 0, nbTuilesNoyeAir = 0, nbTuilesNoyeTerre = 0;
    for(List<Cellule> ligne : grille.getCellules()){
      for(Cellule cellule : ligne){
        if(cellule instanceof Tuile){
          Tuile tuile = (Tuile) cellule;
          if(tuile.isSubmergee()){
            if(tuile.getEtatSpecial() == "HELIPORT") heliportNoye = true;
            else if(tuile.getEtatSpecial() == "EAU") nbTuilesNoyeEau++;
            else if(tuile.getEtatSpecial() == "FEU") nbTuilesNoyeFeu++;
            else if(tuile.getEtatSpecial() == "AIR") nbTuilesNoyeAir++;
            else if(tuile.getEtatSpecial() == "TERRE") nbTuilesNoyeTerre++;
          }
        }
      }
    }
    for(Artefact artefact : artefactRecupere){
      switch (artefact.getElement()) {
        case "Eau":
          nbTuilesNoyeEau=0;
          break;
        case "Feu":
          nbTuilesNoyeFeu=0;
          break;
        case "Air":
          nbTuilesNoyeAir=0;
          break;
        case "Terre":
          nbTuilesNoyeTerre=0;
          break;
      }
    }
    if(heliportNoye || nbTuilesNoyeEau > 1 || nbTuilesNoyeFeu > 1 || nbTuilesNoyeAir > 1 || nbTuilesNoyeTerre > 1) return true;
    return false;
  }

  // GETTERS ET SETTERS

  /**
   * Retourne la grille du jeu.
   * @return une grille
   */
  public Grille getGrille(){
    return grille;
  }

  /**
   * Retourne la pioche des clé.
   * @return une Pioche correspondant à la pioche clé.
   */
  public Pioche getPiocheCle(){
    return piocheCle;
  }

  /**
   * Retourne la pioche des cartes inondations.
   * @return une Pioche correspondant à la pioche des cartes inondations.
   */
  public Pioche getPiocheCarteInondation(){
    return piocheCarteInondation;
  }

  /**
   * Retourne le joueur actif.
   * @return un Joueur.
   */
  public Joueur getJoueurActif(){
    return joueurActif;
  }

  /**
   * Retourne la liste des joueurs du jeu.
   * @return une list de joueur.
   */
  public List<Joueur> getJoueurs(){
    return joueurs;
  }

  /**
   * Retourne le nombre d'actions restantes.
   * @return un entier representant le nombre d'actions restantes.
   */
  public int getActionsRestantes(){
    return actionsRestantes;
  }

  /**
   * Retourne si le mode asseché est activé.
   * @return true si le mode asseché est activé sinon false.
   */
  public boolean getModeAsseche(){
    return modeAsseche;
  }

  /**
   * Retourne si le mode supprimer clé est activé.
   * @return true si le mode supprimer clé est activé sinon false.
   */
  public boolean getModeSupprimerCle(){
    return modeSupprimerCle;
  }

  /**
   * Retourne si le mode donner clé  est activé.
   * @return true si le mode donner clé  est activé sinon false.
   */
  public boolean getModeDonnerCle(){
    return modeDonnerCle;
  }

  /**
   * Retourne si le mode hélicoptére  est activé.
   * @return true si le mode hélicoptére est activé sinon false.
   */
  public boolean getModeHelicoptere(){
    return modeHelicoptere;
  }

  /**
   * Retourne si le mode selectionner joueur est activé.
   * @return true si le mode selectionner joueur est activé sinon false.
   */
  public boolean getModeSelectionnerJoueurs(){
    return modeSelectionnerJoueurs;
  }

  /**
   * Retourne la liste des artefact déjà récupéré.
   * @return une list d'artefact.
   */
  public List<Artefact> getArtefactRecupere(){
    return artefactRecupere;
  }

  /**
   * Retourne l'état du jeu.
   * @return une chaine de caractère décrivant l'état du jeu.
   */
  public String getEtatDuJeu(){
    return etatDuJeu.name();
  }

  /**
   * Retourne le message personnalisé.
   * @return une chaine de caractère représentant l'etat du jeu.
   */
  public String getMessage(){
    return message;
  }

  // ENUMRATION

  /**
   * Cette énumération represente l'état du jeu.
   * EN_COURS, GAGNE, PERDU
   */
  public enum EtatJeu{
    EN_COURS, GAGNE, PERDU;
  }
}
