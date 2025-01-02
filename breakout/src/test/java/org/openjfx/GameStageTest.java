package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameStageTest {

    private GameStage gameStage;

    @BeforeEach
    void setUp() {
        gameStage = new GameStage(1, 100, 200, 2, 2, false, false);
    }

    @Test
    void testConstructor() {
        assertEquals(0, gameStage.getScore());
        assertEquals(1, gameStage.getCurrentLevel());
        assertEquals(100, gameStage.getBallXPos());
        assertEquals(200, gameStage.getBallYPos());
        assertEquals(2.0, gameStage.getBallXSpeed());
        assertEquals(2.0, gameStage.getBallYSpeed());
        assertEquals(180, gameStage.getTimeLeft());
        assertFalse(gameStage.isGameStarted());
    }

    @Test
    void testRestartGame() {
        gameStage.restartGame();
        assertEquals(0, gameStage.getScore());
        assertEquals(1, gameStage.getCurrentLevel());
        assertTrue(gameStage.isGameStarted());
    }

    @Test
    void testGetBallSpeed() {
        assertEquals(2.0, gameStage.getBallSpeed(1));
        assertEquals(2.20, gameStage.getBallSpeed(2));
        assertEquals(3.0, gameStage.getBallSpeed(5));
        assertEquals(4.0, gameStage.getBallSpeed(10));
        assertEquals(1.75, gameStage.getBallSpeed(11));
    }

    @Test
    void testSetGameStarted() {
        gameStage.setGameStarted(true);
        assertTrue(gameStage.isGameStarted());
    }

    @Test
    void testSetCurrentLevel() {
        gameStage.setCurrentLevel(5);
        assertEquals(5, gameStage.getCurrentLevel());
    }

    @Test
    void testSetisPaused() {
        gameStage.SetisPaused(true);
    }
}
