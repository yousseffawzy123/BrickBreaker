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

    
    
    public Niveaux(int difficulte) {
        this.difficulte = difficulte;
        this.bricks = new Bricks[row][col];
        genereBricks();
    }

    public void genereBricks() { // Fonction qui permet de generer le tableau de brique selon la difficulté
        Random random = new Random(); // pour pouvoir generé une brique avec un powerUp
        if (difficulte <= 5) {
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    int pouvoir= random.nextInt(100); // genere un chiffre entre 0 et 100 non inclu
                    if(pouvoir < 5){ //si le chiffre "pouvoir" est endessous de 5 alors la brique est speciale (5% de chance)
                        bricks[i][j] = new Bricks(rand.nextInt(difficulte), true,true);
                    }
                    else{
                    bricks[i][j] = new Bricks(rand.nextInt(difficulte), true,false);
                    }
                }
            }
        } else {
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    int pouvoir = random.nextInt(100);
                    if(pouvoir < 5){ 
                        bricks[i][j] = new Bricks(rand.nextInt(difficulte), true,true);
                    }
                    else{
                    bricks[i][j] = new Bricks(rand.nextInt(difficulte), true,false);
                    }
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
    }

}
