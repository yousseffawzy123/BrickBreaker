package org.openjfx;

import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import java.util.Random;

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

    }

    public boolean getPresence() {
        return presence;
    }

    public void setPresence(boolean presence) {
        this.presence = presence;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;

    }

    public Image bricksImage() { // renvoie une instance d'Image selon la variable color de l'instance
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

            case 0:
                return Color.LIGHTGOLDENRODYELLOW;
            case 1:
                return Color.YELLOW;
            case 2:
                return Color.ORANGE;
            case 3:
                return Color.RED;
            case 4:
                return Color.DARKRED;
            case 5:
                return Color.GREY; // brick incassable
            default:
                return Color.WHITE;
        }
    }

    public boolean getBonus() {
        return this.bonus;
    }
}
