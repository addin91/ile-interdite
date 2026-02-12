/**
 * Ce package contient tout les fichiers tests du jeu.
 * @author Adel Mokhtari 
 * @author Abdelrahmen Bentahar
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import src.modele.Pioche;
import src.modele.Carte;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe de test JUnit pour {@link Pioche}.
 */
public class PiocheTest {

    /**
     * Teste la création d'une pioche avec plusieurs cartes.
     */
    @Test
    void testCreationPioche() {
        List<Carte> cartes = new ArrayList<>();
        cartes.add(new Carte("Feu", "assets/ressources/cles/Feu.png"));
        cartes.add(new Carte("Eau", "assets/ressources/cles/Eau.png"));
        cartes.add(new Carte("Air", "assets/ressources/cles/Air.png"));

        Pioche pioche = new Pioche(cartes);

        assertNotNull(pioche.piocher());
    }

    /**
     * Teste la méthode piocher() en retirant une carte de la pile.
     */
    @Test
    void testPiocherCarte() {
        List<Carte> cartes = new ArrayList<>();
        cartes.add(new Carte("Feu", "assets/ressources/cles/Feu.png"));
        Pioche pioche = new Pioche(cartes);

        Carte cartePiochee = pioche.piocher();

        assertEquals("Feu", cartePiochee.getNom());
        assertNull(pioche.piocher());
    }

    /**
     * Teste l'ajout d'une carte dans la pioche avec remettreCartePioche().
     */
    @Test
    void testRemettreCarteDansLaPioche() {
        List<Carte> cartes = new ArrayList<>();
        Pioche pioche = new Pioche(cartes);

        Carte nouvelleCarte = new Carte("Terre", "assets/ressources/cles/Terre.png");
        pioche.remettreCartePioche(nouvelleCarte);

        Carte piochee = pioche.piocher();
        assertEquals("Terre", piochee.getNom());
    }

    /**
     * Teste la méthode placerCarteDefausse() et voirDerniereCarteDefausse().
     */
    @Test
    void testDefausseCarteEtVoirDerniere() {
        List<Carte> cartes = new ArrayList<>();
        cartes.add(new Carte("Eau", "assets/ressources/cles/Eau.png"));
        Pioche pioche = new Pioche(cartes);

        Carte carte = cartes.get(0);
        pioche.placerCarteDefausse(carte);

        assertEquals(carte, pioche.voirDerniereCarteDefausse());
    }

    /**
     * Teste la remise de la défausse dans la pile avec remettreDefauseDansPile().
     */
    @Test
    void testRemettreDefausseDansPile() {
        List<Carte> cartes = new ArrayList<>();
        cartes.add(new Carte("Air", "assets/ressources/cles/Air.png"));
        Pioche pioche = new Pioche(cartes);

        Carte carte = pioche.piocher();
        pioche.placerCarteDefausse(carte);

        pioche.remettreDefauseDansPile();

        assertNotNull(pioche.piocher());
    }

    /**
     * Teste la suppression d'une carte de la pioche avec enleverCarte().
     */
    @Test
    void testEnleverCarte() {
        List<Carte> cartes = new ArrayList<>();
        Carte carte = new Carte("Terre", "assets/ressources/cles/Terre.png");
        cartes.add(carte);
        Pioche pioche = new Pioche(cartes);

        pioche.enleverCarte(carte);

        assertNull(pioche.piocher());
    }
}