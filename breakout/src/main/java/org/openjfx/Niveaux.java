package org.openjfx;
import javafx.scene.image.Image;
import java.util.Random;


public class Niveaux {
    private Bricks[][] bricks;
    private int difficulte;
    private Image fond;
    private Random rand = new Random();

    public Niveaux(int difficulte,int col,int row) {
        this.difficulte = difficulte;
        this.bricks = new Bricks[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                bricks[i][j] = new Bricks(rand.nextInt(difficulte/2), true);
            }
        }
        this.fond=new Image("file:C:\\Users\\ouame\\Documents\\Université\\L2\\PréPro\\projet-pro-casse-brique-2024-25\\breakout\\images\\fond"+Integer.toString(difficulte)+".png");
    }

}
