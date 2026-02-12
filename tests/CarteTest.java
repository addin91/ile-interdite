/**
 * Ce package contient tout les fichiers tests du jeu.
 * @author Adel Mokhtari 
 * @author Abdelrahmen Bentahar
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import src.modele.Carte;

/**
 * Classe de test JUnit pour {@link Carte}.
 */
public class CarteTest {

    /**
     * Teste la création d'une carte avec des paramètres valides.
     */
    @Test
    void testCreationCarte() {
        Carte carte = new Carte("Feu", "assets/ressources/cles/Feu.png");

        assertEquals("Feu", carte.getNom());
        assertEquals("assets/ressources/cles/Feu.png", carte.getCheminImage());
    }

    /**
     * Teste que getNom() retourne le bon nom de la carte.
     */
    @Test
    void testGetNom() {
        Carte carte = new Carte("Eau", "assets/ressources/cles/Eau.png");

        assertEquals("Eau", carte.getNom());
    }

    /**
     * Teste que getCheminImage() retourne le bon chemin.
     */
    @Test
    void testGetCheminImage() {
        Carte carte = new Carte("Terre", "assets/ressources/cles/Terre.png");

        assertEquals("assets/ressources/cles/Terre.png", carte.getCheminImage());
    }
}