package org.openjfx;

import javafx.scene.paint.Color;
import javafx.scene.image.Image;

public class Bricks { // Class qui gère les bricks
    private int color; // variable qui gère la couleur de la brick
    private boolean presence; // gere la presence de la bricks
    private static Image dirt = new Image(
            "file:C:\\Users\\ouame\\Documents\\Université\\L2\\PréPro\\projet-pro-casse-brique-2024-25\\breakout\\images\\dirt.jfif"); // texture de la brick dirt
    private static Image bois = new Image(
            "file:C:\\Users\\ouame\\Documents\\Université\\L2\\PréPro\\projet-pro-casse-brique-2024-25\\breakout\\images\\bois.jfif"); // texture de la brick bois
    private static Image pierre = new Image(
            "file:C:\\Users\\ouame\\Documents\\Université\\L2\\PréPro\\projet-pro-casse-brique-2024-25\\breakout\\images\\pierre.jfif"); // texture de la brick pierre
    private static Image deepslate = new Image(
            "file:C:\\Users\\ouame\\Documents\\Université\\L2\\PréPro\\projet-pro-casse-brique-2024-25\\breakout\\images\\deepslate.png"); // texture de la brick deepslate
    private static Image obsidian = new Image(
            "file:C:\\Users\\ouame\\Documents\\Université\\L2\\PréPro\\projet-pro-casse-brique-2024-25\\breakout\\images\\obisdian.jfif"); // texture de la brick obsidian
    private static Image bedrock = new Image(
            "file:C:\\Users\\ouame\\Documents\\Université\\L2\\PréPro\\projet-pro-casse-brique-2024-25\\breakout\\images\\bedrock.png"); // texture de la brick bedrock
    private static Image blanc= new Image(
            "file:C:\\Users\\ouame\\Documents\\Université\\L2\\PréPro\\projet-pro-casse-brique-2024-25\\breakout\\images\\default.jfif");

    public Bricks(int color, boolean presence) { // constructeur qui assigne une couleur et une image selon le niveau
                                                 // int color
        this.presence = presence;
        this.color = color;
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
        switch (this.color) {
                        

            case 0:  
                return Bricks.dirt;
            case 1:  
                return Bricks.bois;
            case 2:
                return Bricks.pierre;
            case 3:    
                return Bricks.deepslate;
            case 4:
                return Bricks.obsidian;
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
}
