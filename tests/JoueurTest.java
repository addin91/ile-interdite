/**
 * Ce package contient tout les fichiers tests du jeu.
 * @author Adel Mokhtari 
 * @author Abdelrahmen Bentahar
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import src.modele.Joueur;
import src.modele.Carte;

import java.util.List;

/**
 * Classe de test JUnit pour {@link Joueur}.
 */
public class JoueurTest {

    /**
     * Teste la création d'un joueur avec un rôle valide.
     */
    @Test
    void testCreationJoueurValide() {
        Joueur joueur = new Joueur("Alice", "Pilote");

        assertEquals("Alice", joueur.getNom());
        assertEquals("PILOTE", joueur.getRole());
        assertTrue(joueur.getCheminImage().contains("assets/ressources/pions/pilote.png"));
    }

    /**
     * Teste la création d'un joueur avec un rôle invalide.
     */
    @Test
    void testCreationJoueurInvalide() {
        Joueur joueur = new Joueur("Bob", "Inexistant");

        assertEquals("Bob", joueur.getNom());
        assertThrows(NullPointerException.class, () -> {
            joueur.getRole();
        });
        assertEquals("", joueur.getCheminImage());
    }

    /**
     * Teste l'ajout d'une clé à la possession du joueur.
     */
    @Test
    void testAjouterCle() {
        Joueur joueur = new Joueur("Charlie", "Messager");
        Carte cle = new Carte("Feu", "assets/ressources/cles/Feu.png");

        joueur.setClePossede(cle);

        List<Carte> cles = joueur.getClesPossede();
        assertEquals(1, cles.size());
        assertEquals("Feu", cles.get(0).getNom());
    }

    /**
     * Teste qu'un joueur ne peut pas avoir plus de 5 clés.
     */
    @Test
    void testLimite5Cles() {
        Joueur joueur = new Joueur("Dana", "Explorateur");

        for (int i = 0; i < 7; i++) {
            joueur.setClePossede(new Carte("Cle" + i, "chemin" + i));
        }

        assertEquals(5, joueur.getClesPossede().size());
    }

    /**
     * Teste la suppression d'une clé possédée par le joueur.
     */
    @Test
    void testSupprimerCle() {
        Joueur joueur = new Joueur("Eli", "Plongeur");
        Carte cle = new Carte("Eau", "assets/ressources/cles/eau.png");

        joueur.setClePossede(cle);
        assertEquals(1, joueur.getClesPossede().size());

        joueur.supprimerClePossede(cle);
        assertEquals(0, joueur.getClesPossede().size());
    }

    /**
     * Teste le changement de position sur la grille.
     */
    @Test
    void testSetPositionGrille() {
        Joueur joueur = new Joueur("Fiona", "Navigateur");

        joueur.setPositionGrille(12);
        assertEquals(12, joueur.getPositionGrille());
    }

    /**
     * Teste la sélection d'un joueur.
     */
    @Test
    void testSelectionJoueur() {
        Joueur joueur = new Joueur("George", "Ingenieur");

        joueur.setSelectionne(true);
        assertTrue(joueur.getSelectionne());

        joueur.setSelectionne(false);
        assertFalse(joueur.getSelectionne());
    }

    /**
     * Teste l'obtention du chemin vers l'image du rôle (carte personnage).
     */
    @Test
    void testGetCheminImageCarte() {
        Joueur joueur = new Joueur("Hannah", "Pilote");

        String chemin = joueur.getCheminImageCarte();
        System.out.println(chemin);
        assertTrue(chemin.contains("assets/ressources/personnages/PILOTE.png"));
    }
}
