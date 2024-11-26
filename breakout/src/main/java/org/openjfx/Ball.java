package org.openjfx;

public class Ball {
    double x, y, xSpeed, ySpeed;
    final double size;

    public Ball(double size, double startX, double startY, double xSpeed, double ySpeed) {
        this.size = size;
        this.x = startX;
        this.y = startY;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    public void updatePosition() {
        x += xSpeed;
        y += ySpeed;
    }

    public void invertXSpeed() {
        xSpeed = -xSpeed;
    }

    public void invertYSpeed() {
        ySpeed = -ySpeed;
    }
}
