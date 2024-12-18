package org.openjfx;

import javafx.scene.image.Image;
import java.util.Random;

<<<<<<< HEAD
public class Bricks {
    private int colorLevel; // Niveau de "dureté" de la brique
    private boolean isPresent; // Indique si la brique est toujours présente
    private static final Image[] BRICK_IMAGES = {
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/darkred.png"),
            new Image(
                    "file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/default.jfif"),
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/jaune.png"),
            new Image(
                    "file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/jauneClaire.png"),
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/pierre.png"),
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/orange.png"),
            new Image("file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/rouge.png"),

    };

    public Bricks(int colorLevel, boolean isPresent) {
        this.colorLevel = colorLevel;
        this.isPresent = isPresent;
=======
public class Bricks { // Class qui gère les bricks
    private int color; // variable qui gère la couleur de la brick
    private boolean presence; // gere la presence de la bricks
    private boolean bonus; // savoir si la brique dois donner un bonus
    private static Image rosePale = new Image(Bricks.class.getResource("/images/rosePale.png").toString()); // texture
                                                                                                            // de la
                                                                                                            // brick
                                                                                                            // jaune
                                                                                                            // claire
    private static Image roseClaire = new Image(Bricks.class.getResource("/images/roseClaire.png").toString()); // texture
                                                                                                                // de la
                                                                                                                // brick
                                                                                                                // jaune
    private static Image rose = new Image(Bricks.class.getResource("/images/rose.png").toString()); // texture de la
                                                                                                    // brick orange
    private static Image violet = new Image(Bricks.class.getResource("/images/violet.png").toString()); // texture de la
                                                                                                        // brick
                                                                                                        // deepslate
    private static Image violetFonce = new Image(Bricks.class.getResource("/images/violetFonce.png").toString()); // texture
                                                                                                                  // de
                                                                                                                  // la
                                                                                                                  // brick
                                                                                                                  // darkred
    private static Image pierre = new Image(Bricks.class.getResource("/images/default.png").toString()); // texture de
                                                                                                         // la brick
                                                                                                         // pierre
                                                                                                         // incassable
    private static Image blanc = new Image(Bricks.class.getResource("/images/default.png").toString());

    public Bricks(int color, boolean presence) { // constructeur qui assigne une couleur et une image selon le niveau
        Random rand = new Random(); // int color
        this.presence = presence;
        this.color = color;
        if (rand.nextDouble() < 0.15) {
            this.bonus = true;
        }

>>>>>>> 5f5981e0658a5d4e248b67a1b30e770a24bdbf20
    }

    // Retourne l'image correspondant au niveau de couleur de la brique

    // Retourne si la brique est présente ou non
    public boolean getPresence() {
        return isPresent;
    }

    // Définit si la brique est présente ou non
    public void setPresence(boolean isPresent) {
        this.isPresent = isPresent;
    }

    // Retourne le niveau de couleur de la brique
    public int getColor() {
        return colorLevel;
    }

    // Définit le niveau de couleur de la brique
    public void setColor(int colorLevel) {
        this.colorLevel = colorLevel;
    }

    public Image bricksImage() { // renvoie une instance d'Image selon la variable color de l'instance
<<<<<<< HEAD
        switch (this.colorLevel) {
=======
        if (this.bonus) {
            return Bricks.pierre;
        }
        switch (this.color) {

            case 0:
                return Bricks.rosePale;
            case 1:
                return Bricks.roseClaire;
            case 2:
                return Bricks.rose;
            case 3:
                return Bricks.violet;
            case 4:
                return Bricks.violetFonce;
            case 5:
                return Bricks.pierre;
            default:
                return Bricks.blanc;
        }
    }

    public Color bricksColor() { // renvoieu une insantce de Color selon la variable color
        switch (this.color) {
>>>>>>> 5f5981e0658a5d4e248b67a1b30e770a24bdbf20

            case 0:
                return Bricks.BRICK_IMAGES[3];
            case 1:
                return Bricks.BRICK_IMAGES[2];
            case 2:
                return Bricks.BRICK_IMAGES[5];
            case 3:
                return Bricks.BRICK_IMAGES[6];
            case 4:
                return Bricks.BRICK_IMAGES[0];
            case 5:
                return Bricks.BRICK_IMAGES[4];
            default:
                return Bricks.BRICK_IMAGES[1];
        }
    }

<<<<<<< HEAD
}
=======
    public boolean getBonus() {
        return this.bonus;
    }
}
>>>>>>> 5f5981e0658a5d4e248b67a1b30e770a24bdbf20
