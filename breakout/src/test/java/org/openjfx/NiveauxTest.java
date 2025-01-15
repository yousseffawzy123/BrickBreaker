package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NiveauxTest {

    private Niveaux niveau;

    @BeforeEach
    void setUp() {
        niveau = new Niveaux(1);
    }

    @Test
    void testConstructeur() {
        assertNotNull(niveau.getBricks());
        assertEquals(8, niveau.getBricks().length);
        assertEquals(12, niveau.getBricks()[0].length);
    }

    

    @Test
    void testGenereBricks() {
        niveau = new Niveaux(1);
        niveau.genereBricks();
        Bricks[][] bricks = niveau.getBricks();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 12; j++) {
                assertTrue(bricks[i][j].getPresence());
                assertEquals(0, bricks[i][j].getColor());
            }
        }
    }

    @Test
    void testUnlocked() {
        assertFalse(niveau.getLocked());
        niveau.unlocked();
        assertTrue(niveau.getLocked());
    }

    @Test
    void testFinished() {
        assertFalse(niveau.finished());

        Bricks[][] bricks = niveau.getBricks();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 12; j++) {
                bricks[i][j] = new Bricks(0, false);
            }
        }

        assertTrue(niveau.finished());
    }

    @Test
    void testGetBallSpeed() {
        assertEquals(2.0, niveau.getBallSpeed(2), 0.01);
        assertEquals(3.0, niveau.getBallSpeed(6), 0.01);
        assertEquals(4.0, niveau.getBallSpeed(11), 0.01);
    }

    @Test
    void testGetSpeed() {
        assertEquals(1.75, niveau.getSpeed(), 0.01);
    }
}
