package org.openjfx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;
    private Image backgroundImage;
    private Scene menuScene, levelScene;

    @Override
    public void start(Stage stage) {
        try {
            // Chargement de l'image de fond pour le menu principal
            backgroundImage = new Image(getClass().getResource("/background.jpeg").toExternalForm());
            Canvas canvas = new Canvas(width, height);
            GraphicsContext gc = canvas.getGraphicsContext2D();
            gc.drawImage(backgroundImage, 0, 0, width, height);

            // Création des éléments du menu principal
            Text titleText = new Text("Casse-Brique");
            titleText.setFont(Font.font(40));
            titleText.setFill(Color.PURPLE);

            Button startButton = new Button("Jouer");
            Button exitButton = new Button("Fermer");
            startButton.setStyle("-fx-text-fill: purple;");
            exitButton.setStyle("-fx-text-fill: purple;");

            // Action du bouton "Jouer" pour aller à la page des niveaux
            startButton.setOnAction(e -> stage.setScene(levelScene));
            exitButton.setOnAction(e -> stage.close());

            // Mise en page de la scène du menu principal
            StackPane menuRoot = new StackPane();
            menuRoot.getChildren().addAll(canvas, titleText, startButton, exitButton);
            menuRoot.setStyle("-fx-background-color: black;");

            StackPane.setAlignment(titleText, javafx.geometry.Pos.CENTER);
            StackPane.setAlignment(startButton, javafx.geometry.Pos.BOTTOM_CENTER);
            StackPane.setMargin(startButton, new javafx.geometry.Insets(0, 0, 30, 0));
            StackPane.setAlignment(exitButton, javafx.geometry.Pos.BOTTOM_CENTER);
            StackPane.setMargin(exitButton, new javafx.geometry.Insets(0, 0, 60, 0));

            menuScene = new Scene(menuRoot, width, height);

            // Création de la scène vide pour le sommaire des niveaux
            StackPane levelRoot = new StackPane();
            levelRoot.setStyle("-fx-background-color: black;");
            Text levelText = new Text("Sommaire des Niveaux");
            levelText.setFont(Font.font(30));
            levelText.setFill(Color.WHITE);
            levelRoot.getChildren().add(levelText);
            levelScene = new Scene(levelRoot, width, height);

            // Affichage de la scène du menu principal au démarrage
            stage.setScene(menuScene);
            stage.setTitle("Casse-brique");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
