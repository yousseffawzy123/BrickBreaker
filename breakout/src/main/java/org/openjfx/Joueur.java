package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Joueur {
    private double racketXPos, racketYPos;
    private int racketHeight,racketWidth;
    private Color racketColor;

    public Joueur(double rX, double rY, int width, int height, Color color) {
        this.racketXPos = rX;
        this.racketYPos = rY;
        this.racketWidth = width;
        this.racketHeight = height;
        this.racketColor = color;
    }

    public void moveLeft(double step) {
        racketXPos = Math.max(0, racketXPos - step);
    }

    public void moveRight(double step, double ecranWidth) {
        racketXPos = Math.min(ecranWidth - racketWidth, racketXPos + step);
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(racketColor);
        gc.fillRect(racketXPos, racketYPos, racketWidth, racketHeight);
    }

    public boolean checkCollision(double ballX, double ballY, double ballSize) {
        return ballX + ballSize >= racketXPos &&
               ballX <= racketXPos + racketWidth &&
               ballY + ballSize >= racketYPos &&
               ballY <= racketYPos + racketHeight;
    }
}
