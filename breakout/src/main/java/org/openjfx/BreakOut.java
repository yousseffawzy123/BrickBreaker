package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;
    private int racketWidth = 50;
    private int racketHeight = 10;
    private double racketXPos = width / 2.;
    private double racketYPos = height - 40;
    private double ballXPos = width / 2;
    private double ballYPos = height / 2;
    private int ballYSpeed = 1;
    private int ballXSpeed = 1;
    private int ballSize = 10;
    private boolean gameStarted = false;
    private int brickRows = 5;
    private int brickCols = 12;
    private double brickWidth = 80;
    private double brickHeight = 20;
    private boolean[][] bricks = new boolean[brickRows][brickCols];
    private int score = 0;

    private Scene menuScene, levelScene, gameScene;

    @Override
    public void start(Stage stage) {
        try {
            Canvas canvas = new Canvas(width, height);
            GraphicsContext gc = canvas.getGraphicsContext2D();
            Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
            tl.setCycleCount(Timeline.INDEFINITE);

            Text titleText = new Text("Casse-Brique");
            titleText.setFont(Font.font(40));
            titleText.setFill(Color.PURPLE);

            Button startButton = new Button("Start");
            Button exitButton = new Button("Exit");
            startButton.setStyle("-fx-text-fill: purple;");
            exitButton.setStyle("-fx-text-fill: purple;");

            startButton.setOnAction(e -> stage.setScene(levelScene));
            exitButton.setOnAction(e -> stage.close());

            // StackPane pour le menu
            StackPane menuRoot = new StackPane();
            menuRoot.getChildren().addAll(titleText, startButton, exitButton);
            menuRoot.setStyle("-fx-background-color: black;");

            // Positionnement des éléments
            StackPane.setAlignment(titleText, javafx.geometry.Pos.CENTER);
            StackPane.setAlignment(startButton, javafx.geometry.Pos.BOTTOM_CENTER);
            StackPane.setMargin(startButton, new javafx.geometry.Insets(0, 0, 30, 0));
            StackPane.setAlignment(exitButton, javafx.geometry.Pos.BOTTOM_CENTER);
            StackPane.setMargin(exitButton, new javafx.geometry.Insets(0, 0, 60, 0));

            menuScene = new Scene(menuRoot, width, height);
            StackPane levelRoot = new StackPane();
            levelRoot.setStyle("-fx-background-color: black;");
            levelScene = new Scene(levelRoot, width, height);

            StackPane gameLayout = new StackPane(canvas);
            gameScene = new Scene(gameLayout, width, height);
            gameLayout.setStyle("-fx-background-color: black;");

            resetBricks();

            stage.setScene(menuScene);
            stage.setTitle("Breakout");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void run(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));

        if (gameStarted) {
            gc.fillText("Score: " + score, width / 2, 50);
            ballXPos += ballXSpeed;
            ballYPos += ballYSpeed;
            gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);

            // Affichage des briques
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j]) {
                        double brickX = j * (brickWidth + 5);
                        double brickY = i * (brickHeight + 5);
                        gc.setFill(Color.BLUE);
                        gc.fillRect(brickX, brickY, brickWidth, brickHeight);
                    }
                }
            }

            // Collision avec les briques
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j]) {
                        double brickX = j * (brickWidth + 5);
                        double brickY = i * (brickHeight + 5);

                        if (ballXPos + ballSize >= brickX &&
                                ballXPos <= brickX + brickWidth &&
                                ballYPos + ballSize >= brickY &&
                                ballYPos <= brickY + brickHeight) {
                            ballYSpeed = -ballYSpeed;
                            bricks[i][j] = false;
                            score += 10;
                        }
                    }
                }
            }

            // Collision avec les murs
            if (ballXPos <= 0 || ballXPos >= width - ballSize) {
                ballXSpeed = -ballXSpeed;
            }

            if (ballYPos <= 0) {
                ballYSpeed = -ballYSpeed;
            }

            if (ballYPos > height) {
                gameStarted = false;
                resetGame();
            }

            // Collision avec la raquette
            if (ballYPos + ballSize >= racketYPos - racketHeight / 2 &&
                    ballXPos + ballSize >= racketXPos - racketWidth / 2 &&
                    ballXPos <= racketXPos + racketWidth / 2) {
                ballYSpeed = -ballYSpeed;
            }
        } else {
            ballXPos = width / 2;
            ballYPos = height / 2;
        }

        gc.fillRect(racketXPos - racketWidth / 2, racketYPos - racketHeight / 2, racketWidth, racketHeight);
    }

    private void resetBricks() {
        bricks = new boolean[brickRows][brickCols];
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true;
            }
        }
    }

    private void resetGame() {
        ballXPos = width / 2;
        ballYPos = height / 2;
        gameStarted = false;
        resetBricks(); // Réinitialise les briques
        score = 0;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
