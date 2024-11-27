package org.openjfx;

import javafx.geometry.Insets;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class Perdu {

    public static void afficherPerdu(GraphicsContext gc, int score, int width, int height, StackPane conteneur, Runnable relanceJeu) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);
        gc.setStroke(Color.RED);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFont(Font.font(40)); 

        gc.strokeText("Game Over", width/2, height/2-50);
        gc.strokeText("Score : " + score, width/2, height/2);
        gc.strokeText("Rejouer", width/2, height/2+50);

        conteneur.setOnMouseClicked(e -> relanceJeu.run());

        
       
  }
}
