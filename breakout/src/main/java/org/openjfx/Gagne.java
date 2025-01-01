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

public class Gagne {
    private GameStage gameStage;

    public Gagne(GameStage gameStage) {
        this.gameStage = gameStage;

    }

    public void gagne(int score) {
        Stage winStage = new Stage();
        winStage.setTitle("Vous avez remporté cette partie !");

        // conteneur de la fenêtre
        StackPane winLayout = new StackPane();

        Image winBackgroundImage = new Image(
                "file:/images/gagne.jpg"); // chemin relatif preferable
        ImageView backgroundImageView = new ImageView(winBackgroundImage);
        winLayout.getChildren().add(backgroundImageView);

        Label scoreLabel = new Label("Score: " + score);
        scoreLabel.setFont(Font.font(30));
        scoreLabel.setTextFill(Color.YELLOW);
        StackPane.setAlignment(scoreLabel, Pos.TOP_CENTER);
        winLayout.getChildren().add(scoreLabel);
        // le titre
        Label winTitle = new Label("Vous avez remporté la partie !");
        winTitle.setFont(Font.font(40));
        winTitle.setTextFill(Color.YELLOW);
        StackPane.setAlignment(winTitle, Pos.TOP_CENTER);
        winLayout.getChildren().add(winTitle);

        // bouton pour recommencer
        Button rejouer = new Button("rejouer");
        applyButtonStyle(rejouer);
        rejouer.setOnAction(e -> {
            winStage.close();
            gameStage.restartGame();
        });

        Button niveauSuivant = new Button("suivant");
        applyButtonStyle(niveauSuivant);

        niveauSuivant.setOnAction(e -> {
            winStage.close();

            GameStage niveauSuivantStage = new GameStage(
                    gameStage.getCurrentLevel() + 1,
                    gameStage.getBallXPos(),
                    gameStage.getBallYPos(),
                    (int) gameStage.getBallXSpeed(),
                    (int) gameStage.getBallYSpeed(),
                    false,
                    true);

            try {
                niveauSuivantStage.start(new javafx.stage.Stage());
            } catch (Exception e1) {
                e1.printStackTrace();
            } // pour lancer le niveau suivant
        });

        Button sommaire = new Button("sommaire");
        applyButtonStyle(sommaire);
        sommaire.setOnAction(e -> {
            // Sommaire();
            winStage.close();
        });

        winLayout.getChildren().addAll(rejouer, niveauSuivant, sommaire);

        StackPane.setAlignment(rejouer, Pos.BOTTOM_LEFT);
        StackPane.setAlignment(niveauSuivant, Pos.BOTTOM_CENTER);
        StackPane.setAlignment(sommaire, Pos.BOTTOM_RIGHT);

        Scene winScene = new Scene(winLayout, 600, 400);
        winStage.setScene(winScene);
        winStage.show();
    }


    public void gagneMulti(String nom ,int score) {
        Stage winStage = new Stage();
        winStage.setTitle("Vous avez remporté cette partie !" + nom);

        // conteneur de la fenêtre
        StackPane winLayout = new StackPane();

        Image winBackgroundImage = new Image(
                "file:/images/gagne.jpg"); 
        ImageView backgroundImageView = new ImageView(winBackgroundImage);
        winLayout.getChildren().add(backgroundImageView);

        Label scoreLabel = new Label("Score: " + score);
        scoreLabel.setFont(Font.font(30));
        scoreLabel.setTextFill(Color.YELLOW);
        StackPane.setAlignment(scoreLabel, Pos.TOP_CENTER);
        winLayout.getChildren().add(scoreLabel);
        // le titre
        Label winTitle = new Label("Vous avez remporté la partie !");
        winTitle.setFont(Font.font(40));
        winTitle.setTextFill(Color.YELLOW);
        StackPane.setAlignment(winTitle, Pos.TOP_CENTER);
        winLayout.getChildren().add(winTitle);

        // bouton pour recommencer
        Button rejouer = new Button("rejouer");
        applyButtonStyle(rejouer);
        rejouer.setOnAction(e -> {
            winStage.close();
            gameStage.restartGame();
        });

        Button niveauSuivant = new Button("suivant");
        applyButtonStyle(niveauSuivant);

        niveauSuivant.setOnAction(e -> {
            winStage.close();

            GameStage niveauSuivantStage = new GameStage(
                    gameStage.getCurrentLevel() + 1,
                    gameStage.getBallXPos(),
                    gameStage.getBallYPos(),
                    (int) gameStage.getBallXSpeed(),
                    (int) gameStage.getBallYSpeed(),
                    false,
                    true);

            try {
                niveauSuivantStage.start(new javafx.stage.Stage());
            } catch (Exception e1) {
                e1.printStackTrace();
            } // pour lancer le niveau suivant
        });

        Button sommaire = new Button("sommaire");
        applyButtonStyle(sommaire);
        sommaire.setOnAction(e -> {
            // Sommaire();
            winStage.close();
        });

        winLayout.getChildren().addAll(rejouer, niveauSuivant, sommaire);

        StackPane.setAlignment(rejouer, Pos.BOTTOM_LEFT);
        StackPane.setAlignment(niveauSuivant, Pos.BOTTOM_CENTER);
        StackPane.setAlignment(sommaire, Pos.BOTTOM_RIGHT);

        Scene winScene = new Scene(winLayout, 600, 400);
        winStage.setScene(winScene);
        winStage.show();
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

// pour egalite 
    public void gagneEgal(int score) {
        Stage winStage = new Stage();
        winStage.setTitle("Egalité!");

        StackPane winLayout = new StackPane();

        Image winBackgroundImage = new Image(
                "file:/images/gagne.jpg"); 
        ImageView backgroundImageView = new ImageView(winBackgroundImage);
        winLayout.getChildren().add(backgroundImageView);

        Label scoreLabel = new Label("Score: " + score);
        scoreLabel.setFont(Font.font(30));
        scoreLabel.setTextFill(Color.YELLOW);
        StackPane.setAlignment(scoreLabel, Pos.TOP_CENTER);
        winLayout.getChildren().add(scoreLabel);
        // le titre
        Label winTitle = new Label("Egalité!");
        winTitle.setFont(Font.font(40));
        winTitle.setTextFill(Color.YELLOW);
        StackPane.setAlignment(winTitle, Pos.TOP_CENTER);
        winLayout.getChildren().add(winTitle);

        // bouton pour recommencer
        Button rejouer = new Button("rejouer");
        applyButtonStyle(rejouer);
        rejouer.setOnAction(e -> {
            winStage.close();
            gameStage.restartGame();
        });

        Button niveauSuivant = new Button("suivant");
        applyButtonStyle(niveauSuivant);

        niveauSuivant.setOnAction(e -> {
            winStage.close();

            GameStage niveauSuivantStage = new GameStage(
                    gameStage.getCurrentLevel() + 1,
                    gameStage.getBallXPos(),
                    gameStage.getBallYPos(),
                    (int) gameStage.getBallXSpeed(),
                    (int) gameStage.getBallYSpeed(),
                    false,
                    true);

            try {
                niveauSuivantStage.start(new javafx.stage.Stage());
            } catch (Exception e1) {
                e1.printStackTrace();
            } // pour lancer le niveau suivant
        });

        Button sommaire = new Button("sommaire");
        applyButtonStyle(sommaire);
        sommaire.setOnAction(e -> {
            // Sommaire();
            winStage.close();
        });

        winLayout.getChildren().addAll(rejouer, niveauSuivant, sommaire);

        StackPane.setAlignment(rejouer, Pos.BOTTOM_LEFT);
        StackPane.setAlignment(niveauSuivant, Pos.BOTTOM_CENTER);
        StackPane.setAlignment(sommaire, Pos.BOTTOM_RIGHT);

        Scene winScene = new Scene(winLayout, 600, 400);
        winStage.setScene(winScene);
        winStage.show();
    }
}
