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

public class Gagne extends BreakOut {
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
                "file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/gagne.jpg");
        ImageView backgroundImageView = new ImageView(winBackgroundImage);
        winLayout.getChildren().add(backgroundImageView);

        Label scoreLabel = new Label("Score: " + score);
        scoreLabel.setFont(Font.font(30));
        scoreLabel.setTextFill(Color.YELLOW); // Couleur du texte en jaune
        StackPane.setAlignment(scoreLabel, Pos.TOP_CENTER);
        winLayout.getChildren().add(scoreLabel);

        // Intitulé général
        Label winTitle = new Label("Vous avez remporté la partie !");
        winTitle.setFont(Font.font(40));
        winTitle.setTextFill(Color.YELLOW); // Couleur du texte en jaune
        StackPane.setAlignment(winTitle, Pos.TOP_CENTER);
        winLayout.getChildren().add(winTitle);

        // Bouton "Recommencer"
        Button rejouer = new Button("Recommencer");
        applyButtonStyle(rejouer); // Applique le style aux boutons
        rejouer.setOnAction(e -> {
            winStage.close();
            gameStage.restartGame(); // Recommencer le jeu
        });

        Button niveauSuivant = new Button("Passer au niveau suivant");
        applyButtonStyle(niveauSuivant); // Applique le style aux boutons

        niveauSuivant.setOnAction(e -> {
            winStage.close(); // Ferme la fenêtre actuelle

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
                // TODO Auto-generated catch block
                e1.printStackTrace();
            } // Lancer le nouveau niveau
        });

        // Bouton "Retour au menu"
        Button sommaire = new Button("Retour au menu des niveaux");
        applyButtonStyle(sommaire); // Applique le style aux boutons
        sommaire.setOnAction(e -> {
            // Sommaire(); // Retourner au menu principal
            winStage.close();
        });

        // Ajouter les boutons au layout
        winLayout.getChildren().addAll(rejouer, niveauSuivant, sommaire);

        // Positionner les boutons
        StackPane.setAlignment(rejouer, Pos.BOTTOM_LEFT);
        StackPane.setAlignment(niveauSuivant, Pos.BOTTOM_CENTER);
        StackPane.setAlignment(sommaire, Pos.BOTTOM_RIGHT);

        // Créer la scène et l'afficher
        Scene winScene = new Scene(winLayout, 600, 400);
        winStage.setScene(winScene);
        winStage.show();
    }

    // Méthode pour appliquer le style aux boutons
    private void applyButtonStyle(Button button) {
        button.setStyle(
                "-fx-background-color: transparent; " + // Fond transparent
                        "-fx-text-fill: yellow; " + // Texte en jaune
                        "-fx-border-color: yellow; " + // Bordure jaune
                        "-fx-border-width: 2px; " + // Largeur de la bordure
                        "-fx-font-size: 14px; " + // Taille du texte
                        "-fx-padding: 10px 20px;"); // Espacement du texte
    }
}
