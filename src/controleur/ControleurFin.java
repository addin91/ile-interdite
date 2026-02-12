/**
 * Ce package contient les classes liées au contrôle du jeu.
 * @author Adel Mokhtari
 * @author Abdelrahmen Bentahar
 */
package src.controleur;

import src.vue.EndFrame;
import src.vue.MenuFrame;

/**
 * La classe {@code ControleurFin} responsable du menu de fin de jeu et de ses actions.
 * Cette classe permet : de quitter complètement le jeu, ou de relancer une nouvelle partie.
 * @author Adel Mokhtari
 * @author Abdelrahmen Bentahar
 */
public class ControleurFin {

    // ATTRIBUTS

    /**
     * Objet {@link EndFrame} représentant la fenêtre de fin de jeu.
     */
    private EndFrame endFrame;

    // CONSTRUCTEUR

    /**
     * Constructeur de la classe ControleurFin.
     * Initialise un contrôleur sans fenêtres associées.
     */
    public ControleurFin(){}

    // METHODES

    /**
     * Associe une fenêtre de fin du jeu à ce contrôleur.
     * @param endFrame Objet {@link EndFrame} représentant la fenêtre de fin de jeu.
     */
    public void setFinDeJeu(EndFrame endFrame){
        this.endFrame = endFrame;
    }

    /**
     * Quitte complètement le jeu.
     */
    public void quitterJeu(){
        System.exit(0);
    }

    /**
     * Relance le jeu.
     */
    public void rejouer(){
        if (endFrame != null) endFrame.dispose();
        new MenuFrame();
    }
}