package org.openjfx;

import javafx.application.Application; // Importer la classe Application

public class GameStage extends Application {
    private int score;
    private int currentLevel;
    private int ballXPos;
    private int ballYPos;
    private double ballXSpeed;
    private double ballYSpeed;
    private final int timeLeft = 180;
    private boolean isPaused;
    private boolean gameStarted;

    // j'initialise un stage pour pouvoir rejouer
    public GameStage(int currentLevel, int ballXPos, int ballYPos,
            int ballXSpeed, int ballYSpeed,
            boolean isPaused, boolean gameStarted) {
        this.score = 0;
        this.currentLevel = currentLevel;// je recupere bien le niveau courant que je veux refaire
        this.ballXPos = ballXPos;
        this.ballYPos = ballYPos;
        this.ballXSpeed = getBallSpeed(currentLevel);
        this.ballYSpeed = getBallSpeed(currentLevel);
        this.isPaused = isPaused;
        this.gameStarted = gameStarted;
    }

    // son appel serai currentLevel.start
    public void restartGame() {
        this.score = 0;
        setCurrentLevel(this.currentLevel);
        this.ballXPos = getBallXPos();
        this.ballYPos = getBallYPos();
        this.ballXSpeed = getBallSpeed(currentLevel);
        this.ballYSpeed = getBallSpeed(currentLevel);
        this.isPaused = false;
        this.gameStarted = true;

        System.out.println("Le jeu redémarre à partir du niveau " + currentLevel);
    }

    public static void main(String[] args) {
        launch(args); // Lancer l'application JavaFX
    }

    public double getBallSpeed(int level) {
        switch (level) {
            case 1:
                return 2;
            case 2:
                return 2.20;
            case 3:
                return 2.55;
            case 4:
                return 2.75;
            case 5:
                return 3;
            case 6:
                return 3.25;
            case 7:
                return 3.25;
            case 8:
                return 3.75;
            case 9:
                return 3.75;
            case 10:
                return 4;
            default:
                return 1.75;
        }
    }

    public void setGameStarted(boolean b) { // pour pouvoir fiare demarrer mon niveau
        this.gameStarted = b;
    }

    public void setCurrentLevel(int a) {// pour mettre le score a 0 sur le niveau
        this.currentLevel = a;
    }

    public int getScore() {
        return score;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public int getBallXPos() {
        return ballXPos;
    }

    public int getBallYPos() {
        return ballYPos;
    }

    public double getBallXSpeed() {
        return ballXSpeed;
    }

    public double getBallYSpeed() {
        return ballYSpeed;
    }

    public int getTimeLeft() {
        return timeLeft;
    }

    public void SetisPaused(boolean b) {
        this.isPaused = b;
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    @Override
    public void start(javafx.stage.Stage arg0) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'start'");
    }

}
