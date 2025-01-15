package org.openjfx;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.Start;
import org.testfx.util.WaitForAsyncUtils;

import javafx.application.Platform;
import javafx.stage.Stage;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

class EtatTest {

    private Etat etat;
    private TestGameStage testGameStage;

    @Start
    private void start(Stage stage) {
        testGameStage = new TestGameStage();
        etat = new Etat(testGameStage);
    }

    @BeforeEach
    void setUp() {
        Platform.runLater(() -> {
            if (testGameStage == null) {
                testGameStage = new TestGameStage();
            }
            if (etat == null) {
                etat = new Etat(testGameStage);
            }
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testInitialState() {
        assertFalse(etat.isGagne());
        assertFalse(etat.isPerdu());
    }

    @Test
    void testSetGagne() {
        Platform.runLater(() -> {
            etat.setGagne(true);
            assertTrue(etat.isGagne());
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testSetPerdu() {
        Platform.runLater(() -> {
            etat.setPerdu(true);
            assertTrue(etat.isPerdu());
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testVerifierEtatGagne() {
        Platform.runLater(() -> {
            etat.setGagne(true);
            assertTrue(testGameStage.gagneAppele);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testVerifierEtatPerdu() {
        Platform.runLater(() -> {
            etat.setPerdu(true);
            assertTrue(testGameStage.perduAppele);
        });
        WaitForAsyncUtils.waitForFxEvents();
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
}
