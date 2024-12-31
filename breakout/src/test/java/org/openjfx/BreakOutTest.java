package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;

class BreakOutTest {

    private BreakOut breakOut;

    @BeforeEach
    void setUp() {
        breakOut = new BreakOut();
    }

    @Test
    void testInit() {
        breakOut.init();
        assertEquals(300, breakOut.timeLeft);
        assertEquals(2, breakOut.vie1);
        assertEquals(2, breakOut.vie2);
        assertEquals(1, breakOut.ballStrength1);
        assertEquals(1, breakOut.ballStrength2);
        assertEquals(0, breakOut.score1);
        assertEquals(0, breakOut.score2);
        assertFalse(breakOut.laserActive);
        assertTrue(breakOut.lasers.isEmpty());
    }

    @Test
    void testBonus() {
        int initialTime = breakOut.timeLeft;
        int initialVie1 = breakOut.vie1;
        int initialRacketWidth1 = breakOut.racketWidth1;
        int initialBallStrength1 = breakOut.ballStrength1;

        breakOut.bonus(1);

        assertTrue(breakOut.timeLeft >= initialTime ||
                breakOut.vie1 > initialVie1 ||
                breakOut.racketWidth1 > initialRacketWidth1 ||
                breakOut.ballStrength1 > initialBallStrength1 ||
                breakOut.laserActive);
    }

    @Test
    void testUpdateChrono() {
        breakOut.timeLeft = 65;
        javafx.scene.control.Label chronoLabel = new javafx.scene.control.Label();
        breakOut.updateChrono(chronoLabel);
        assertEquals("01:05", chronoLabel.getText());
    }

    @Test
    void testActiveLaser() {
        breakOut.activeLaser(1);
        assertTrue(breakOut.laserActive);
        assertFalse(breakOut.lasers.isEmpty());
    }

    @Test
    void testLaserMove() {
        BreakOut.Laser laser = breakOut.new Laser(100, 100);
        double initialY = laser.laserYPos;
        laser.move();
        assertEquals(initialY - 4, laser.laserYPos);
    }
}
