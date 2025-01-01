package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EtatTest {

    private Etat etat;
    private TestGameStage testGameStage;

    @BeforeEach
    void setUp() {
        testGameStage = new TestGameStage();
        etat = new Etat(testGameStage);
    }

    @Test
    void testInitialState() {
        assertFalse(etat.isGagne());
        assertFalse(etat.isPerdu());
    }

    @Test
    void testSetGagne() {
        etat.setGagne(true);
        assertTrue(etat.isGagne());
    }

    @Test
    void testSetPerdu() {
        etat.setPerdu(true);
        assertTrue(etat.isPerdu());
    }

    @Test
    void testVerifierEtatGagne() {
        etat.setGagne(true);
        assertTrue(testGameStage.gagneAppele);
    }

    @Test
    void testVerifierEtatPerdu() {
        etat.setPerdu(true);
        assertTrue(testGameStage.perduAppele);
    }

    private class TestGameStage extends GameStage {
        boolean gagneAppele = false;
        boolean perduAppele = false;

        public TestGameStage() {
            super(1, 0, 0, 1, 1, false, false);
        }

        @Override
        public int getScore() {
            return 100;
        }
    }

    private class Gagne {
        public Gagne(GameStage gameStage) {}
        public void gagne(int score) {
            ((TestGameStage) etat.gameStage).gagneAppele = true;
        }
    }

    private class Perdu {
        public Perdu(GameStage gameStage) {}
        public void perdu(int score) {
            ((TestGameStage) etat.gameStage).perduAppele = true;
        }
    }
}
