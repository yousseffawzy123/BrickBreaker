package org.openjfx;
import javafx.scene.image.Image;
import java.util.Random;


public class Niveaux {
    private Bricks[][] bricks;
    private int difficulte;
    private Image fond;
    private Random rand = new Random();
    private static int row = 8;
    private static int col = 12;
    private int screenWidth;
    private int screenHeight;
    int brickWidth = screenWidth / col;
    int brickHeight = screenHeight / (2 * row);

    
    public Niveaux(int difficulte) {
        this.difficulte = difficulte;
        this.bricks = new Bricks[row][col];
        genereBricks();
    }

    public void genereBricks(){ // Fonction qui permet de generer le tableau de brique selon la difficulté
        genereNiv3(bricks);
    }

    public Bricks[][] getBricks() {
        return bricks;
    }

    public void genereNiv1(Bricks[][] bricks){
        for(int i=0; i < row; i++){
            for(int j=0; j < col; j++){
                bricks[i][j]= new Bricks(1, true);
            }
        }
    }

    public void genereNiv2(Bricks[][] bricks){
        for(int i=0; i < row; i++){
            for(int j=0; j < col; j++){
                if (j%2==1 && i%2==0) {
                    bricks[i][j] = new Bricks(2, true);
                } else {
                    bricks[i][j] = new Bricks(0, false);
                }

            }
        }
    }

    public void genereNiv3(Bricks[][] bricks){
        for(int i=0; i < row; i++){
            for(int j=0; j < col; j++){
                if (j%2==0) {
                    bricks[i][j] = new Bricks(3, true);
                } else {
                    bricks[i][j] = new Bricks(0, false);
                }

            }
        }
    }

    public void genereNiv4(Bricks[][] bricks){
        for(int i=0; i < row; i++){
            for(int j=0; j < col; j++){
                if (i%2==0) {
                    bricks[i][j] = new Bricks(3, true);
                } else {
                    bricks[i][j] = new Bricks(0, false);
                }

            }
        }
    }

    public void genereNiv5(Bricks[][] bricks) {
        int milieu = col / 2;
        int gauche = milieu - 1;
        int droite = milieu + 1;
    
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(0, false);
            }
        }
        for (int k = 0; k < row; k++) {
            bricks[k][milieu] = new Bricks(3, true);
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[k][j] = new Bricks(3, true);
                }
            }
            gauche-=1;
            droite+=1;
        }
    }

    public void genereNiv6(Bricks[][] bricks) {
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
                    bricks[i][j] = new Bricks(3, true);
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
                    bricks[i][j] = new Bricks(3, true);
                }
            }
            gauche++;
            droite--;
        }
    }

    

    public void genereDiamond(Bricks[][] bricks) {
        int milieu = col / 2; 
        int gauche = milieu - 1; 
        int droite = milieu + 1; 
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(0, false);
            }
        }

        for (int i = 0; i < row / 2; i++) {
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[i][j] = new Bricks(3, true);
                }
            }

            gauche--;
            droite++;
        }

        for (int i = row / 2; i < row; i++) {
            for (int j = gauche; j <= droite; j++) {
                if (j >= 0 && j < col) {
                    bricks[i][j] = new Bricks(3, true);
                }
            }

            gauche++;
            droite--;
        }
    }

    public void genereNiv7(Bricks[][] bricks) {
        int milieu = col / 2;
        int gauche = milieu - 1;
        int droite = milieu + 1;
    
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(3, true);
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
    }
}
