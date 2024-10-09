package org.openjfx;

import javafx.scene.paint.Color;

public class Bricks { // Class qui gère les bricks
    private int color; // variable qui gère la couleur de la brick
    private boolean presence; // gere la presence de la bricks

    public Bricks(int color, boolean presence) { // constructor
        this.color = color;
        this.presence = presence;
    }

    public boolean getPresence() {
        return presence;
    }

    public void setPresence(boolean presence) {
        this.presence = presence;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public Color bricksColor() { // renvoie une instance de Color selon la variable color de l'instance
        switch (this.color) {

            case 0:
                return Color.LIGHTGOLDENRODYELLOW;
            case 1:
                return Color.YELLOW;
            case 2:
                return Color.ORANGE;
            case 3:
                return Color.RED;
            case 4:
                return Color.DARKRED;
            case 5:
                return Color.GREY; // brick incassable
            default:
                return Color.WHITE;
        }
    }
}
