/**
 * Ce package contient les classes liées au contrôle du jeu.
 * @author Adel Mokhtari
 * @author Abdelrahmen Bentahar
 */
package src.controleur;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import src.modele.Artefact;
import src.modele.Carte;
import src.modele.Grille;
import src.modele.Jeu;
import src.modele.Joueur;
import src.modele.Pioche;
import src.modele.Tuile;
import src.vue.ChoixJoueursFrame;
import src.vue.MenuFrame;

/**
 * La classe {@code ControleurAccueil} responsable du menu principal, du menu de sélection
 * des joueurs et du démarrage de la partie .
 * Cette classe gère : le passage du menu principal au menu de sélection des joueurs,
 * créer les artefacts, tuiles, cartes, joueurs au lancement du jeu.
 * @author Adel Mokhtari
 * @author Abdelrahmen Bentahar
 */
public class ControleurAccueil {

    // ATTRIBUTS

    /**
     * Objet {@link MenuFrame} représentant la fenêtre du menu principal.
     */
    private MenuFrame menu;

    /**
     * Objet {@link ChoixJoueursFrame} représentant la fenêtre de choix de joueurs.
     */
    private ChoixJoueursFrame choixJoueurs;

    // CONSTRUCTEUR

    /**
     * Constructeur de la classe ControleurAccueil.
     * Initialise un contrôleur sans fenêtres associées.
     */
    public ControleurAccueil(){}

    // METHODES

    /**
     * Associe une fenêtre de menu principal à ce contrôleur.
     * @param menu Objet {@link MenuFrame} représentant la fenêtre principale.
     */
    public void setMenu(MenuFrame menu) {this.menu = menu;}

    /**
     * Associe une fenêtre de choix de joueurs à ce contrôleur.
     * @param choixJoueurs Objet {@link choixJoueurs} représentant la fenêtre de choix de joueurs.
     */
    public void setChoixJoueurs(ChoixJoueursFrame choixJoueurs) {this.choixJoueurs = choixJoueurs;}

    /**
     * Passe du menu principal aux choix des joueurs.
     */
    public void choisirJoueur(){
        if (menu != null) menu.dispose();
        this.choixJoueurs = new ChoixJoueursFrame();
    }

    /**
     * Lance la partie après avoir récupéré les joueurs et leurs rôles.
     * Crée les artefacts, les tuiles, la grille, les cartes trésors, les cartes
     * d'inondation et les joueurs puis démarre la partie
     * @param nomsJoueurs, les noms donné pour les joueurs.
     * @param rolesJoueurs, les roles choisi pour les joueurs.
     */
    public void lancerPartie(ArrayList<String> nomsJoueurs, ArrayList<String> rolesJoueurs) {
        if (choixJoueurs != null) choixJoueurs.dispose();

        // Création des artefacts
        Artefact Air = new Artefact("Air", "assets/ressources/artefacts/air.png");
        Artefact Eau = new Artefact("Eau", "assets/ressources/artefacts/eau.png");
        Artefact Feu = new Artefact("Feu", "assets/ressources/artefacts/feu.png");
        Artefact Terre = new Artefact("Terre", "assets/ressources/artefacts/terre.png");

        LinkedList<Artefact> artefacts = new LinkedList<>(Arrays.asList(
        Air, Eau, Feu, Terre
        ));

        // Création des tuiles
        LinkedList<Tuile> tuiles = new LinkedList<>(Arrays.asList(
        new Tuile("Heliport", "assets/ressources/tuiles/Heliport.png", "Heliport"),
        new Tuile("La Caverne Des Ombres", "assets/ressources/tuiles/LaCaverneDesOmbres.png", "Feu"),
        new Tuile("La Caverne Du Brasier", "assets/ressources/tuiles/LaCaverneDuBrasier.png", "Feu"),
        new Tuile("La Foret Pourpre", "assets/ressources/tuiles/LaForetPourpre.png"),
        new Tuile("La Porte d'Argent", "assets/ressources/tuiles/LaPortedArgent.png"),
        new Tuile("La Porte De Bronze", "assets/ressources/tuiles/LaPorteDeBronze.png"),
        new Tuile("La Porte De Cuivre", "assets/ressources/tuiles/LaPorteDeCuivre.png"),
        new Tuile("La Porte De Fer", "assets/ressources/tuiles/LaPorteDeFer.png"),
        new Tuile("La Porte d'Or", "assets/ressources/tuiles/LaPortedOr.png"),
        new Tuile("La Tour Du Guet", "assets/ressources/tuiles/LaTourDuGuet.png"),
        new Tuile("Le Jardin Des Hurlements", "assets/ressources/tuiles/LeJardinDesHurlements.png", "Air"),
        new Tuile("Le Jardin Des Murmures", "assets/ressources/tuiles/LeJardinDesMurmures.png", "Air"),
        new Tuile("Le Lagon Perdu", "assets/ressources/tuiles/LeLagonPerdu.png"),
        new Tuile("Le Marais Brumeux", "assets/ressources/tuiles/LeMaraisBrumeux.png"),
        new Tuile("Le Palais De Corail", "assets/ressources/tuiles/LePalaisDeCorail.png", "Eau"),
        new Tuile("Le Palais Des Marees", "assets/ressources/tuiles/LePalaisDesMarees.png", "Eau"),
        new Tuile("Le Pont Des Abimes", "assets/ressources/tuiles/LePontDesAbimes.png"),
        new Tuile("Le Rocher Fantome", "assets/ressources/tuiles/LeRocherFantome.png"),
        new Tuile("Les Dunes De L'Illusion", "assets/ressources/tuiles/LesDunesDeLIllusion.png"),
        new Tuile("Les Falaises De L'Oubli", "assets/ressources/tuiles/LesFalaisesDeLOubli.png"),
        new Tuile("Le Temple De La Lune", "assets/ressources/tuiles/LeTempleDeLaLune.png", "Terre"),
        new Tuile("Le Temple Du Soleil", "assets/ressources/tuiles/LeTempleDuSoleil.png", "Terre"),
        new Tuile("Le Val Du Crepuscule", "assets/ressources/tuiles/LeValDuCrepuscule.png"),
        new Tuile("Observatoire", "assets/ressources/tuiles/Observatoire.png")
        ));


        // Création de la grille du jeu
        Grille grille = new Grille(artefacts, tuiles);

        // Création de la piochde d'inondation
        Pioche carteInondation = new Pioche(new ArrayList<Carte>(Arrays.asList(
        new Carte("Heliport", "assets/ressources/cartes/Heliport.png"),
        new Carte("La Caverne Des Ombres", "assets/ressources/cartes/LaCaverneDesOmbres.png"),
        new Carte("La Caverne Du Brasier", "assets/ressources/cartes/LaCaverneDuBrasier.png"),
        new Carte("La Foret Pourpre", "assets/ressources/cartes/LaForetPourpre.png"),
        new Carte("La Porte d'Argent", "assets/ressources/cartes/LaPortedArgent.png"),
        new Carte("La Porte De Bronze", "assets/ressources/cartes/LaPorteDeBronze.png"),
        new Carte("La Porte De Cuivre", "assets/ressources/cartes/LaPorteDeCuivre.png"),
        new Carte("La Porte De Fer", "assets/ressources/cartes/LaPorteDeFer.png"),
        new Carte("La Porte d'Or", "assets/ressources/cartes/LaPortedOr.png"),
        new Carte("La Tour Du Guet", "assets/ressources/cartes/LaTourDuGuet.png"),
        new Carte("Le Jardin Des Hurlements", "assets/ressources/cartes/LeJardinDesHurlements.png"),
        new Carte("Le Jardin Des Murmures", "assets/ressources/cartes/LeJardinDesMurmures.png"),
        new Carte("Le Lagon Perdu", "assets/ressources/cartes/LeLagonPerdu.png"),
        new Carte("Le Marais Brumeux", "assets/ressources/cartes/LeMaraisBrumeux.png"),
        new Carte("Le Palais De Corail", "assets/ressources/cartes/LePalaisDeCorail.png"),
        new Carte("Le Palais Des Marees", "assets/ressources/cartes/LePalaisDesMarees.png"),
        new Carte("Le Pont Des Abimes", "assets/ressources/cartes/LePontDesAbimes.png"),
        new Carte("Le Rocher Fantome", "assets/ressources/cartes/LeRocherFantome.png"),
        new Carte("Les Dunes De L'Illusion", "assets/ressources/cartes/LesDunesDeLIllusion.png"),
        new Carte("Les Falaises De L'Oubli", "assets/ressources/cartes/LesFalaisesDeLOubli.png"),
        new Carte("Le Temple De La Lune", "assets/ressources/cartes/LeTempleDeLaLune.png"),
        new Carte("Le Temple Du Soleil", "assets/ressources/cartes/LeTempleDuSoleil.png"),
        new Carte("Le Val Du Crepuscule", "assets/ressources/cartes/LeValDuCrepuscule.png"),
        new Carte("Observatoire", "assets/ressources/cartes/Observatoire.png")
        )));

        // Création de la pioche de trésors
        Pioche carteTresor = new Pioche(new ArrayList<Carte>(Arrays.asList(
        new Carte("Air", "assets/ressources/cles/Air.png"),
        new Carte("Air", "assets/ressources/cles/Air.png"),
        new Carte("Air", "assets/ressources/cles/Air.png"),
        new Carte("Air", "assets/ressources/cles/Air.png"),
        new Carte("Air", "assets/ressources/cles/Air.png"),

        new Carte("Eau", "assets/ressources/cles/Eau.png"),
        new Carte("Eau", "assets/ressources/cles/Eau.png"),
        new Carte("Eau", "assets/ressources/cles/Eau.png"),
        new Carte("Eau", "assets/ressources/cles/Eau.png"),
        new Carte("Eau", "assets/ressources/cles/Eau.png"),

        new Carte("Terre", "assets/ressources/cles/Terre.png"),
        new Carte("Terre", "assets/ressources/cles/Terre.png"),
        new Carte("Terre", "assets/ressources/cles/Terre.png"),
        new Carte("Terre", "assets/ressources/cles/Terre.png"),
        new Carte("Terre", "assets/ressources/cles/Terre.png"),

        new Carte("Feu", "assets/ressources/cles/Feu.png"),
        new Carte("Feu", "assets/ressources/cles/Feu.png"),
        new Carte("Feu", "assets/ressources/cles/Feu.png"),
        new Carte("Feu", "assets/ressources/cles/Feu.png"),
        new Carte("Feu", "assets/ressources/cles/Feu.png"),

        new Carte("Sac de Sable", "assets/ressources/cles/SacsDeSable.png"),
        new Carte("Sac de Sable", "assets/ressources/cles/SacsDeSable.png"),

        new Carte("Montée des Eaux", "assets/ressources/cles/MonteeDesEaux.png"),
        new Carte("Montée des Eaux", "assets/ressources/cles/MonteeDesEaux.png"),

        new Carte("Hélicoptère", "assets/ressources/cles/Helicoptere.png"),
        new Carte("Hélicoptère", "assets/ressources/cles/Helicoptere.png")
        )));

        // Création des joueurs
        List<Joueur> joueurs = new ArrayList<>();
        for (int i = 0; i < nomsJoueurs.size(); i++){
            joueurs.add(new Joueur(nomsJoueurs.get(i), rolesJoueurs.get(i)));
        }

        // Création du jeu
        Jeu jeu = new Jeu(grille, carteInondation, carteTresor, joueurs);
        }
}
