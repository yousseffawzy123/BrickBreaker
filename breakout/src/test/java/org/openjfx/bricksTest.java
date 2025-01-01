package org.openjfx;

import javafx.scene.image.Image;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BricksTest {

    private Bricks brick;

    @BeforeEach
    void setUp() {
        brick = new Bricks(2, true);  // initialiser une brique avec un niveau de couleur 2 donc jaune
    }

    @Test
    void testGetPresence() {
        assertTrue(brick.getPresence(), "La brique devrait être présente.");
    }

    @Test
    void testSetPresence() {
        brick.setPresence(false);
        assertFalse(brick.getPresence(), "La brique devrait être absente.");
    }

    @Test
    void testGetColor() {
        assertEquals(2, brick.getColor(), "Le niveau de couleur de la brique devrait être 2.");
    }

    @Test
    void testSetColor() {
        brick.setColor(3);
        assertEquals(3, brick.getColor(), "Le niveau de couleur de la brique devrait être mis à jour à 3.");
    }

    @Test
    void testBricksImage() {
        Image expectedImage = Bricks.BRICK_IMAGES[5];  //verifie que l'image correspond a la couleur de la brique
        assertEquals(expectedImage.getUrl(), brick.bricksImage().getUrl(), "L'image de la brique devrait correspondre à la couleur 2.");
    }

    @Test
    void testGetBonus() {
        assertFalse(brick.getBonus(), "La brique ne devrait pas avoir de bonus.");
    }
}
