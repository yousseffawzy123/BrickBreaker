package org.openjfx;

import javafx.scene.image.Image;
import java.util.Random;

public class Niveaux {
    private Bricks[][] bricks;
    private int difficulte;
    private Image fond;
    private Random rand = new Random();
    private static int col = 12;
    private static int row = 8;
    private boolean locked;
    private double speed;

<<<<<<< HEAD
    public Niveaux(int difficulte, int col, int row) {
=======
    public Niveaux(int difficulte) {
>>>>>>> 5f5981e0658a5d4e248b67a1b30e770a24bdbf20
        this.difficulte = difficulte;
        this.bricks = new Bricks[row][col];
        this.speed = getBallSpeed(difficulte);
        genereBricks();
    }

    public void genereBricks() { // Fonction qui permet de generer le tableau de brique selon la difficulté
        switch (this.difficulte) {
            case 1:
                genereNiv1();
                break;
            case 2:
                genereNiv2();
                break;
            case 3:
                genereNiv3();
                break;
            case 4:
                genereNiv4();
                break;
            case 5:
                genereNiv5();
                break;
            case 6:
                genereNiv6();
                break;
            case 7:
                genereNiv7();
                break;
            case 8:
                genereniv8();
                break;
            case 9:
                genereniv8();
                break;
            case 10:
                genereniv8();
                break;
            default:
                break;
        }
    }

    public Bricks[][] getBricks() {
        return bricks;
    }

    public void unlocked() {
        this.locked = true;
    }

    public boolean getLocked() {
        return locked;
    }

    public boolean finished() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
<<<<<<< HEAD
                bricks[i][j] = new Bricks(rand.nextInt(difficulte / 2), true);
            }
        }
        this.fond = new Image("file :/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images "
                + Integer.toString(difficulte) + ".png");
=======
                if (bricks[i][j].getPresence()) {
                    return false;
                }
            }
        }
        return true;
    }

    public double getBallSpeed(int level) {
        switch (level - 1) {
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

    public double getSpeed() {
        return this.speed;
    }

    public void genereNiv1() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(0, true);
            }
        }
    }

    public void genereNiv2() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (j % 2 == 1 && i % 2 == 0) {
                    bricks[i][j] = new Bricks(rand.nextInt(2), true);
                } else {
                    bricks[i][j] = new Bricks(0, false);
                }

            }
        }
    }

    public void genereNiv3() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (j % 2 == 0) {
                    bricks[i][j] = new Bricks(rand.nextInt(3), true);
                } else {
                    bricks[i][j] = new Bricks(0, false);
                }

            }
        }
    }

    public void genereNiv4() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (i % 2 == 0) {
                    bricks[i][j] = new Bricks(rand.nextInt(4), true);
                } else {
                    bricks[i][j] = new Bricks(0, false);
                }

            }
        }
    }

    public void genereNiv5() {
        int milieu = col / 2;
        int gauche = milieu - 1;
        int droite = milieu + 1;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(0, false);
            }
        }
        for (int k = 0; k < row; k++) {
            bricks[k][milieu] = new Bricks(rand.nextInt(5), true);
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[k][j] = new Bricks(rand.nextInt(5), true);
                }
            }
            gauche -= 1;
            droite += 1;
        }
    }

    public void genereNiv6() {
        int milieu = col / 2;
        int gauche = milieu;
        int droite = milieu;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(0, false);
            }
        }

        for (int i = 0; i < row / 2; i++) {
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[i][j] = new Bricks(rand.nextInt(0, 5), true);
                }
            }
            if (i < row / 2 - 1) {
                gauche--;
                droite++;
            }
        }
        gauche++;
        droite--;
        for (int i = row / 2; i < row; i++) {
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[i][j] = new Bricks(rand.nextInt(0, 5), true);
                }
            }
            gauche++;
            droite--;
        }
    }

    public void genereniv8() {
        int milieu = col / 2;
        int gauche = milieu - 1;
        int droite = milieu + 1;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(rand.nextInt(2, 5), false);
            }
        }

        for (int i = 0; i < row / 2; i++) {
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[i][j] = new Bricks(rand.nextInt(2, 5), true);
                }
            }

            gauche--;
            droite++;
        }

        for (int i = row / 2; i < row; i++) {
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[i][j] = new Bricks(rand.nextInt(2, 5), true);
                }
            }

            gauche++;
            droite--;
        }
    }

    public void genereNiv7() {
        int milieu = col / 2;
        int gauche = milieu - 1;
        int droite = milieu + 1;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(rand.nextInt(1, 5), true);
            }
        }

        for (int i = 0; i < row / 2; i++) {
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[i][j] = new Bricks(0, false);
                }
            }

            gauche--;
            droite++;
        }

        for (int i = row / 2; i < row; i++) {
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[i][j] = new Bricks(0, false);
                }
            }

            gauche++;
            droite--;
        }
>>>>>>> 5f5981e0658a5d4e248b67a1b30e770a24bdbf20
    }

}
