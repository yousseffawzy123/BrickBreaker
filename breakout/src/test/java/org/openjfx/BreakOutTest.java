package org.openjfx;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.util.WaitForAsyncUtils;

import javafx.application.Platform;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
class BreakOutTest {

    private BreakOut breakOut;

    @Start
    private void start(Stage stage) {
        Platform.runLater(() -> {
            breakOut = new BreakOut();
            breakOut.start(stage);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testInit() {
        Platform.runLater(() -> {
            breakOut.init();
            assertEquals(300, breakOut.timeLeft);
            assertEquals(3, breakOut.vie1);
            assertEquals(3, breakOut.vie2);
            assertEquals(1, breakOut.ballStrength1);
            assertEquals(1, breakOut.ballStrength2);
            assertEquals(0, breakOut.score1);
            assertEquals(0, breakOut.score2);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testBonus() {
        Platform.runLater(() -> {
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
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testActiveLaser() {
        Platform.runLater(() -> {
            breakOut.activeLaser(1);
            assertTrue(breakOut.laserActive);
            assertFalse(breakOut.lasers.isEmpty());
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testLaserMove() {
        Platform.runLater(() -> {
            BreakOut.Laser laser = breakOut.new Laser(100, 100);
            double initialY = laser.laserYPos;
            laser.move();
            assertEquals(initialY - 4, laser.laserYPos);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

}
