/**
 * Ce package contient tout les fichiers tests du jeu.
 * @author Adel Mokhtari 
 * @author Abdelrahmen Bentahar
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import src.modele.Tuile;

/**
 * Classe de test JUnit pour {@link Tuile}.
 */
public class TuileTest {

    /**
     * Teste la création d'une tuile normale sans état spécial.
     */
    @Test
    void testCreationTuileNormale() {
        Tuile tuile = new Tuile("LaCaverneDesOmbres", "assets/ressources/tuiles/LaCaverneDesOmbres.png");

        assertEquals("LaCaverneDesOmbres", tuile.getNom());
        assertEquals("assets/ressources/tuiles/LaCaverneDesOmbres.png", tuile.getCheminImage());
        assertEquals(0, tuile.getPositionGrille());
        assertNull(tuile.getEtatSpecial());
        assertTrue(tuile.isNormal());
        assertFalse(tuile.isInondee());
        assertFalse(tuile.isSubmergee());
        assertFalse(tuile.getSelectionnable());
    }

    /**
     * Teste l'initialisation d'une tuile avec un état spécial.
     */
    @Test
    void testCreationTuileAvecEtatSpecial() {
        Tuile tuile = new Tuile("Heliport", "assets/ressources/tuiles/Heliport.png", "heliport");

        assertEquals("HELIPORT", tuile.getEtatSpecial());
        assertTrue(tuile.aEtatSpecial());
    }

    /**
     * Teste la montée des eaux pour changer l'état de la tuile.
     */
    @Test
    void testMonterEau() {
        Tuile tuile = new Tuile("LaCaverneDesOmbres", "assets/ressources/tuiles/LaCaverneDesOmbres.png");

        tuile.monterEau();
        assertTrue(tuile.isInondee());
        assertFalse(tuile.isNormal());
        assertFalse(tuile.isSubmergee());

        tuile.assecher();
        assertTrue(tuile.isNormal());

        tuile.monterEau();
        tuile.monterEau(); 
        assertTrue(tuile.isSubmergee());
    }

    /**
     * Teste l'assèchement d'une tuile inondée.
     */
    @Test
    void testAssecherTuile() {
        Tuile tuile = new Tuile("LaCaverneDesOmbres", "assets/ressources/tuiles/LaCaverneDesOmbres.png");

        tuile.monterEau();
        tuile.assecher();

        assertTrue(tuile.isNormal());
        assertFalse(tuile.isInondee());
    }

    /**
     * Teste la sélection de la tuile.
     */
    @Test
    void testSelectionnable() {
        Tuile tuile = new Tuile("Observatoire", "assets/ressources/tuiles/Observatoire.png");

        tuile.setSelectionnable(true);
        assertTrue(tuile.getSelectionnable());

        tuile.setSelectionnable(false);
        assertFalse(tuile.getSelectionnable());
    }

    /**
     * Teste que le chemin de l'image change correctement en fonction de l'état (inondée).
     */
    @Test
    void testCheminImageSelonEtat() {
        Tuile tuile = new Tuile("LaCaverneDesOmbres", "assets/ressources/tuiles/LaCaverneDesOmbres.png");

        assertEquals("assets/ressources/tuiles/LaCaverneDesOmbres.png", tuile.getCheminImage());

        tuile.monterEau();
        assertEquals("assets/ressources/tuiles/LaCaverneDesOmbres_Inonde.png", tuile.getCheminImage());

        tuile.monterEau();
        assertEquals("", tuile.getCheminImage());
    }
}