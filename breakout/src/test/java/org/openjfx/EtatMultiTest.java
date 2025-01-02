package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Map;


import static org.junit.jupiter.api.Assertions.*;

class EtatMultiTest {
    private GameStage gameStage; //me permettra de pourvoir faire appel a la methode dans gagne 
    private EtatMulti etatMulti;

    @BeforeEach
    void setUp() {
        etatMulti = new EtatMulti(gameStage);
    }

    @Test
    void testSetScoreAndGetScore() {
        etatMulti.setScore("Joueur1", 10);
        etatMulti.setScore("Joueur2", 20);

        assertEquals(10, etatMulti.getScore("Joueur1"));
        assertEquals(20, etatMulti.getScore("Joueur2"));
    }

    @Test
    void testVerifierGagnantJoueur1Gagne() {
        etatMulti.setScore("Joueur1", 30);
        etatMulti.setScore("Joueur2", 20);

        etatMulti.verifierGagnant();

        assertEquals("Joueur1", etatMulti.getGagnant());
    }

    @Test
    void testVerifierGagnantJoueur2Gagne() {
        etatMulti.setScore("Joueur1", 10);
        etatMulti.setScore("Joueur2", 40);

        etatMulti.verifierGagnant();

        assertEquals("Joueur2", etatMulti.getGagnant());
    }

    @Test
    void testVerifierGagnantEgalite() {
        etatMulti.setScore("Joueur1", 25);
        etatMulti.setScore("Joueur2", 25);

        etatMulti.verifierGagnant();
    }

    @Test
    void testGetScores() {
        etatMulti.setScore("Joueur1", 15);
        etatMulti.setScore("Joueur2", 25);

        Map<String, Integer> scores = etatMulti.getScores();
        
        assertEquals(2, scores.size());
        assertEquals(15, scores.get("Joueur1"));
        assertEquals(25, scores.get("Joueur2"));
    }
}
