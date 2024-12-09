package org.openjfx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Perdu {
    private GameStage gameStage;

    public Perdu(GameStage gameStage) {
        this.gameStage = gameStage;
    }

    public void perdu(int score) {
        Stage lostStage = new Stage();
        lostStage.setTitle("Game Over");

        StackPane lostLayout = new StackPane();

        Image lostBackgroundImage = new Image("file:/images/perdu.jpg"); // Chemin relatif préférable
        ImageView backgroundImageView = new ImageView(lostBackgroundImage);
        lostLayout.getChildren().add(backgroundImageView);

        Label scoreLabel = new Label("Score: " + score);
        scoreLabel.setFont(Font.font(30));
        scoreLabel.setTextFill(Color.RED); // Le texte sera en rouge pour signaler la défaite
        StackPane.setAlignment(scoreLabel, Pos.TOP_CENTER);
        lostLayout.getChildren().add(scoreLabel);

        // le titre
        Label lostTitle = new Label("Vous avez perdu la partie !");
        lostTitle.setFont(Font.font(40));
        lostTitle.setTextFill(Color.RED);
        StackPane.setAlignment(lostTitle, Pos.TOP_CENTER);
        lostLayout.getChildren().add(lostTitle);

        // bouton pour recommencer
        Button rejouer = new Button("Recommencer");
        applyButtonStyle(rejouer);
        rejouer.setOnAction(e -> {
            lostStage.close();
            gameStage.restartGame(); // Redémarre le jeu
        });

        Button sommaire = new Button("Sommaire");
        applyButtonStyle(sommaire);
        sommaire.setOnAction(e -> {
            lostStage.close();
            // sommaire
        });

        lostLayout.getChildren().addAll(rejouer, sommaire);

        StackPane.setAlignment(rejouer, Pos.BOTTOM_LEFT);
        StackPane.setAlignment(sommaire, Pos.BOTTOM_RIGHT);

        Scene lostScene = new Scene(lostLayout, 600, 400);
        lostStage.setScene(lostScene);
        lostStage.show();
    }

    private void applyButtonStyle(Button button) {
        button.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: yellow; " +
                        "-fx-border-color: yellow; " + // bordure jaune
                        "-fx-border-width: 2px; " + // largeur bordure
                        "-fx-font-size: 14px; " + // taille texte
                        "-fx-padding: 10px 20px;"); // Espace du texte
    }
}
