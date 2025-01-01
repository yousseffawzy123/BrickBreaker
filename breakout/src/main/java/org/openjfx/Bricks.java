package org.openjfx;

import javafx.scene.image.Image;

public class Bricks {
    private int colorLevel; // Niveau de "dureté" de la brique
    private boolean isPresent; // Indique si la brique est toujours présente
    public static final Image[] BRICK_IMAGES = {
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/darkred.png"),
            new Image(
                    "file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/default.jfif"),
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/jaune.png"),
            new Image(
                    "file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/jauneClaire.png"),
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/pierre.png"),
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/orange.png"),
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/rouge.png"),

    };
    private static final boolean bonus = false;

    public Bricks(int colorLevel, boolean isPresent) {
        this.colorLevel = colorLevel;
        this.isPresent = isPresent;
    }

    // Retourne l'image correspondant au niveau de couleur de la brique

    // Retourne si la brique est présente ou non
    public boolean getPresence() {
        return isPresent;
    }

    // Définit si la brique est présente ou non
    public void setPresence(boolean isPresent) {
        this.isPresent = isPresent;
    }

    // Retourne le niveau de couleur de la brique
    public int getColor() {
        return colorLevel;
    }

    // Définit le niveau de couleur de la brique
    public void setColor(int colorLevel) {
        this.colorLevel = colorLevel;
    }

    public Image bricksImage() { // renvoie une instance d'Image selon la variable color de l'instance
        switch (this.colorLevel) {

            case 0:
                return Bricks.BRICK_IMAGES[3];
            case 1:
                return Bricks.BRICK_IMAGES[2];
            case 2:
                return Bricks.BRICK_IMAGES[5];
            case 3:
                return Bricks.BRICK_IMAGES[6];
            case 4:
                return Bricks.BRICK_IMAGES[0];
            case 5:
                return Bricks.BRICK_IMAGES[4];
            default:
                return Bricks.BRICK_IMAGES[1];
        }
    }

    public boolean getBonus() {
        return this.bonus;
    }
}
