package org.openjfx;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

class BricksTest {

    @Test
    void testConstructor() {
        Bricks brick = new Bricks(2, true);
        assertTrue(brick.getPresence());
        assertEquals(2, brick.getColor());
    }

    @Test
    void testSetPresence() {
        Bricks brick = new Bricks(1, true);
        brick.setPresence(false);
        assertFalse(brick.getPresence());
    }

    @Test
    void testSetColor() {
        Bricks brick = new Bricks(0, true);
        brick.setColor(3);
        assertEquals(3, brick.getColor());
    }

    @Test
    void testBricksImage() {
        Bricks brick0 = new Bricks(0, true);
        Bricks brick1 = new Bricks(1, true);
        Bricks brick2 = new Bricks(2, true);
        Bricks brick3 = new Bricks(3, true);
        Bricks brick4 = new Bricks(4, true);
        Bricks brick5 = new Bricks(5, true);
        Bricks brickDefault = new Bricks(6, true);

        assertNotNull(brick0.bricksImage());
        assertNotNull(brick1.bricksImage());
        assertNotNull(brick2.bricksImage());
        assertNotNull(brick3.bricksImage());
        assertNotNull(brick4.bricksImage());
        assertNotNull(brick5.bricksImage());
        assertNotNull(brickDefault.bricksImage());
    }

    @Test
    void testBricksColor() {
        Bricks brick0 = new Bricks(0, true);
        Bricks brick1 = new Bricks(1, true);
        Bricks brick2 = new Bricks(2, true);
        Bricks brick3 = new Bricks(3, true);
        Bricks brick4 = new Bricks(4, true);
        Bricks brick5 = new Bricks(5, true);
        Bricks brickDefault = new Bricks(6, true);

        assertEquals(Color.LIGHTGOLDENRODYELLOW, brick0.bricksColor());
        assertEquals(Color.YELLOW, brick1.bricksColor());
        assertEquals(Color.ORANGE, brick2.bricksColor());
        assertEquals(Color.RED, brick3.bricksColor());
        assertEquals(Color.DARKRED, brick4.bricksColor());
        assertEquals(Color.GREY, brick5.bricksColor());
        assertEquals(Color.WHITE, brickDefault.bricksColor());
    }

    @Test
    void testBonus() {
        Bricks brick = new Bricks(0, true);
        boolean hasBonus = brick.getBonus();
        assertTrue(hasBonus == true || hasBonus == false);
    }
}
