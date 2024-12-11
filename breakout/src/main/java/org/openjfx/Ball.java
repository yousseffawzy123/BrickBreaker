package org.openjfx;

public class Ball {
    double x, y, XSpeed, YSpeed;
    final double size;

    public Ball(double size, double startX, double startY, double xSpeed, double ySpeed) {
        this.size = size;
        this.x = startX;
        this.y = startY;
        this.XSpeed = XSpeed;
        this.YSpeed = YSpeed;
    }

    public void updatePosition() {
        x += XSpeed;
        y += YSpeed;
    }

    public void invertXSpeed() {
        XSpeed = -XSpeed;
    }

    public void invertYSpeed() {
        YSpeed = -YSpeed;
    }
}
