package org.openjfx;

import javafx.scene.image.Image;
import java.util.Random;

public class Niveaux {
    private Bricks[][] bricks;
    private int difficulte;
    private Image fond;
    private Random rand = new Random();
    private static int col = 12;
    private static int row = 5;
    private boolean locked;

<<<<<<< HEAD
    public Niveaux(int difficulte, int col, int row) {
        this.difficulte = difficulte;
        this.bricks = new Bricks[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(rand.nextInt(difficulte / 2), true);
            }
        }
        this.fond = new Image("file :/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images "
                + Integer.toString(difficulte) + ".png");
=======
    public Niveaux(int difficulte) {
        this.difficulte = difficulte;
        this.bricks = new Bricks[row][col];
        genereBricks();
    }

    public void genereBricks() { // Fonction qui permet de generer le tableau de brique selon la difficulté
        if (difficulte <= 5) {
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    bricks[i][j] = new Bricks(rand.nextInt(difficulte), true);
                }
            }
        } else {
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    bricks[i][j] = new Bricks(rand.nextInt(difficulte - 6, 5), true);
                }
            }
        }
    }

    public Bricks[][] getBricks() {
        return bricks;
    }

    public void unlocked() {
        this.locked = true;
    }

    public boolean finished() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (bricks[i][j].getPresence()) {
                    return false;
                }
            }
        }
        return true;
>>>>>>> 22afef28445a55f3e4ae8bc143f1fafcec76f39c
    }

}
