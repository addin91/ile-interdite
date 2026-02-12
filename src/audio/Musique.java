/**
 * Ce package contient les classes liées à l'audio du jeu.
 * @author Adel Mokhtari
 */
package src.audio;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

/**
 * La classe {@code Music} permettant de jouer ou d'arrêter la musique.
 * Cette classe gère : l'ambiance sonore du jeu.
 * @author Adel Mokhtari
 */
public class Musique {

    /**
     * Objet {@link Clip} représentant l'audio actuellement joué.
     */
    private static Clip clip;

    /**
     * Joue une musique en boucle à partir d'un fichier donné.
     * @param chemin String représentant le chemin du fichier audio
     * à jouer
     */
    public static void play(String chemin) {
        // Arrête toute musique existante
        stop();
        try {
            File fichier = new File(chemin);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(fichier);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            
            // Lecture en boucle infinie
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    /**
     * Arrête la musique en cours si elle est entrain de jouer
     */
    public static void stop() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }
    }
}