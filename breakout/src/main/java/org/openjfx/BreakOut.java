package org.openjfx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import java.util.List;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;
    private Image backgroundImage;
    private Scene menuScene, levelScene;
    private ListeNiveaux listeNiv=new ListeNiveaux();
    private int niveau=0;

    @Override
    public void start(Stage stage) {
        try {
            setupMenuScene(stage);
            setupLevelScene(stage);

            stage.setScene(menuScene);
            stage.setTitle("Casse-brique");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setupMenuScene(Stage stage) {
        backgroundImage = new Image(getClass().getResource("/background.jpeg").toExternalForm());
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.drawImage(backgroundImage, 0, 0, width, height);

        Font customFont = Font.loadFont(getClass().getResource("/Bangers-Regular.ttf").toExternalForm(), 90);
        Text titleText = new Text("Breakout");
        titleText.setFont(customFont);
        titleText.setFill(Color.WHITE);

        Button startButton = new Button("Jouer");
        Button exitButton = new Button("Fermer");
        startButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        exitButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        startButton.setPrefWidth(200);
        startButton.setPrefHeight(50);
        exitButton.setPrefWidth(200);
        exitButton.setPrefHeight(50);

        startButton.setOnAction(e -> stage.setScene(levelScene));
        exitButton.setOnAction(e -> stage.close());

        StackPane menuRoot = new StackPane();
        menuRoot.getChildren().addAll(canvas, titleText, startButton, exitButton);
        menuRoot.setStyle("-fx-background-color: black;");

        StackPane.setAlignment(titleText, javafx.geometry.Pos.CENTER);
        StackPane.setAlignment(startButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(startButton, new javafx.geometry.Insets(0, 0, 80, 0));
        StackPane.setAlignment(exitButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(exitButton, new javafx.geometry.Insets(0, 0, 20, 0));

        menuScene = new Scene(menuRoot, width, height);
    }

    private void setupLevelScene(Stage stage) {
        backgroundImage = new Image(getClass().getResource("/background.jpeg").toExternalForm());
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.drawImage(backgroundImage, 0, 0, width, height);

        StackPane levelRoot = new StackPane();
        levelRoot.setStyle("-fx-background-color: black;");

        Font customFont = Font.loadFont(getClass().getResource("/Bangers-Regular.ttf").toExternalForm(), 70);
        Text levelText = new Text("Sommaire des Niveaux");
        levelText.setFont(customFont);
        levelText.setFill(Color.WHITE);

        StackPane.setAlignment(levelText, javafx.geometry.Pos.TOP_CENTER);
        StackPane.setMargin(levelText, new javafx.geometry.Insets(30, 0, 0, 0));

        GridPane gridPane = new GridPane();
        gridPane.setHgap(50);
        gridPane.setVgap(50);
        gridPane.setStyle("-fx-background-color: transparent;");
        gridPane.setAlignment(javafx.geometry.Pos.CENTER);

        for (int i = 0; i < listeNiv.getSize(); i++) {
            listeNiv.getNiveaux(i).unlocked();
        }

        for (int i = 0; i < listeNiv.getSize(); i++) {
            if (listeNiv.getNiveaux(i).getLocked()) {
                Button levelButton = new Button("Niveau " + (i + 1));
                levelButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 24px; -fx-background-radius: 15;");
                int levelIndex = i;
                levelButton.setOnAction(e -> startLevel(levelIndex + 1, stage));
                gridPane.add(levelButton, i % 3, i / 3);
            }
        }

        StackPane.setAlignment(gridPane, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(gridPane, new javafx.geometry.Insets(150, 0, 0, 0));

        levelRoot.getChildren().addAll(canvas, levelText, gridPane);
        levelScene = new Scene(levelRoot, width, height);
    }


    private void startLevel(int levelNumber, Stage stage) {
        System.out.println("Niveau " + levelNumber + " lancé !");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
