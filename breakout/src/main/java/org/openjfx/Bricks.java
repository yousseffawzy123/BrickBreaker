package org.openjfx;

import javafx.scene.paint.Color;

public class Bricks {
    private int color;
    private boolean presence;

    public Bricks(int color, boolean presence) {
        this.color = color;
        this.presence = presence;
    }

    public boolean getPresence() {
        return presence;
    }

    public void setPresence(boolean presence) {
        this.presence = presence;
    }

    public Color bricksColor() {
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
                return Color.GREY;
            default:
                return Color.WHITE;
        }
    }
}
