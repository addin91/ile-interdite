/**
 * Ce package contient tout les fichiers tests du jeu.
 * @author Adel Mokhtari 
 * @author Abdelrahmen Bentahar
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import src.modele.Artefact;

/**
 * Classe de test JUnit pour {@link Artefact}.
 */
public class ArtefactTest {

    /**
     * Teste la création d'un Artefact avec des paramètres valides.
     */
    @Test
    void testCreationArtefact() {
        Artefact artefact = new Artefact("Eau", "assets/ressources/artefacts/eau.png");

        assertEquals("Eau", artefact.getElement());
        assertEquals("assets/ressources/artefacts/eau.png", artefact.getCheminImage());
        assertEquals(0, artefact.getPositionGrille());
        assertFalse(artefact.getRecupere());
        assertFalse(artefact.getSelectionnable());
        System.out.println(artefact.getCheminImage());
    }

    /**
     * Teste que l'artefact est bien marqué comme récupéré après appel à recuperer().
     */
    @Test
    void testRecuperer() {
        Artefact artefact = new Artefact("Feu", "assets/ressources/artefacts/feu.png");
        artefact.recuperer();
        assertTrue(artefact.getRecupere());
    }

    /**
     * Teste que l'on peut modifier la position de l'artefact.
     */
    @Test
    void testSetPositionGrille() {
        Artefact artefact = new Artefact("Terre", "assets/ressources/artefacts/terre.png");
        artefact.setPositionGrille(15);
        assertEquals(15, artefact.getPositionGrille());
    
    }
    
    /**
     * Teste que getElement() retourne bien l'élément passé lors de la création de l'artefact.
     */
    @Test
    void testGetElement() {
        Artefact artefact = new Artefact("Feu", "assets/ressources/artefacts/feu.png");
        assertEquals("Feu", artefact.getElement());
    }
}