/**
 * Ce package contient tout les fichiers tests du jeu.
 * @author Adel Mokhtari 
 * @author Abdelrahmen Bentahar
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import src.modele.Grille;
import src.modele.Carte;
import src.modele.Tuile;
import src.modele.Artefact;
import src.modele.Cellule;

import java.util.LinkedList;
import java.util.List;

/**
 * Classe de test JUnit pour {@link Grille}.
 */
public class GrilleTest {

    /**
     * Crée une grille de test avec 4 artefacts et 24 tuiles.
     */
    private Grille createGrille() {
        LinkedList<Artefact> artefacts = new LinkedList<>();
        artefacts.add(new Artefact("Air", "assets/ressources/artefacts/air.png"));
        artefacts.add(new Artefact("Feu", "assets/ressources/artefacts/feu.png"));
        artefacts.add(new Artefact("Eau", "assets/ressources/artefacts/eau.png"));
        artefacts.add(new Artefact("Terre", "assets/ressources/artefacts/terre.png"));

        LinkedList<Tuile> tuiles = new LinkedList<>();
        for (int i = 0; i < 24; i++) {
            tuiles.add(new Tuile("Tuile" + i, "tuile.png"));
        }

        return new Grille(artefacts, tuiles);
    }

    /**
     * Teste la création d'une grille correctement remplie.
     */
    @Test
    void testCreationGrille() {
        Grille grille = createGrille();
        List<List<Cellule>> cellules = grille.getCellules();

        assertEquals(6, cellules.size());
        assertEquals(6, cellules.get(0).size());
    }

    /**
     * Teste que les artefacts sont bien placés aux coins.
     */
    @Test
    void testArtefactsAuxBonsEndroits() {
        Grille grille = createGrille();

        assertTrue(grille.celluleCorrespandonte(1) instanceof Artefact);
        assertTrue(grille.celluleCorrespandonte(6) instanceof Artefact);
        assertTrue(grille.celluleCorrespandonte(31) instanceof Artefact);
        assertTrue(grille.celluleCorrespandonte(36) instanceof Artefact);
    }

    /**
     * Teste que tous les artefacts ne sont pas null et sont en bonne position.
     */
    @Test
    void testArtefactsNonNull() {
        Grille grille = createGrille();
        int[] positionsArtefact = {1, 6, 31, 36};
        for (int pos : positionsArtefact) {
            assertNotNull(grille.celluleCorrespandonte(pos));
            assertTrue(grille.celluleCorrespandonte(pos) instanceof Artefact);
        }
    }


    /**
     * Teste que les emplacements vides sont bien placés.
     */
    @Test
    void testEmplacementsVides() {
        Grille grille = createGrille();

        int[] vides = {2, 5, 7, 12, 25, 30, 32, 35};
        for (int pos : vides) {
            assertNull(grille.celluleCorrespandonte(pos));
        }
    }

    /**
     * Teste la méthode celluleCorrespandonte().
     */
    @Test
    void testCelluleCorrespondante() {
        Grille grille = createGrille();
        Cellule c = grille.celluleCorrespandonte(1);
        assertNotNull(c);

        assertNull(grille.celluleCorrespandonte(0));
        assertNull(grille.celluleCorrespandonte(37));
    }

    /**
     * Teste la méthode tuileCorrespondante() avec une carte existante.
     */
    @Test
    void testTuileCorrespondanteExiste() {
        Grille grille = createGrille();
        Tuile uneTuile = null;

        for (List<Cellule> ligne : grille.getCellules()) {
            for (Cellule cellule : ligne) {
                if (cellule instanceof Tuile) {
                    uneTuile = (Tuile) cellule;
                    break;
                }
            }
            if (uneTuile != null) break;
        }

        assertNotNull(uneTuile);

        Carte carte = new Carte(uneTuile.getNom(), "x.png");
        Tuile correspondance = grille.tuileCorrespondante(carte);

        assertNotNull(correspondance);
        assertEquals(uneTuile.getNom(), correspondance.getNom());
    }

    /**
     * Teste la méthode tuileCorrespondante() avec une carte inexistante.
     */
    @Test
    void testTuileCorrespondanteInexistante() {
        Grille grille = createGrille();

        Carte carte = new Carte("Inexistante", "x.png");
        Tuile correspondance = grille.tuileCorrespondante(carte);

        assertNull(correspondance);
    }

    /**
     * Teste la méthode tuileVoisines().
     */
    @Test
    void testTuileVoisines() {
        Grille grille = createGrille();

        Cellule cellule = grille.celluleCorrespandonte(8);
        List<Tuile> voisines = grille.tuileVoisines(cellule);

        assertTrue(voisines.size() >= 2 && voisines.size() <= 4);
    }

    /**
     * Teste la méthode peutDeplacer() vers une position valide.
     */
    @Test
    void testPeutDeplacerValide() {
        Grille grille = createGrille();

        int positionInitiale = 8;
        assertTrue(grille.peutDeplacer(positionInitiale, 1) || grille.peutDeplacer(positionInitiale, -1));
    }

    /**
     * Teste la méthode peutDeplacer() vers une position invalide.
     */
    @Test
    void testPeutDeplacerInvalide() {
        Grille grille = createGrille();

        assertFalse(grille.peutDeplacer(2, -3));
        assertFalse(grille.peutDeplacer(6, 1));
    }

    /**
     * Teste qu'une tuile submergée n'est pas comptée comme voisine valide.
     */
    @Test
    void testVoisineSubmergeePasIncluse() {
        Grille grille = createGrille();
        Tuile tuile = null;

        // Cherche une tuile pas en bord
        for (int pos = 8; pos <= 28; pos++) {
            Cellule cellule = grille.celluleCorrespandonte(pos);
            if (cellule instanceof Tuile) {
                tuile = (Tuile) cellule;
                break;
            }
        }

        assertNotNull(tuile);

        int nouvellePosition = tuile.getPositionGrille() + 1;
        Cellule voisineDroite = grille.celluleCorrespandonte(nouvellePosition);
        if (voisineDroite instanceof Tuile) {
            Tuile tuileDroite = (Tuile) voisineDroite;
            tuileDroite.monterEau();
            tuileDroite.monterEau();

            List<Tuile> voisines = grille.tuileVoisines(tuile);
            assertFalse(voisines.contains(tuileDroite));
        }
    }
}