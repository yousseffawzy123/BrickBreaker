package org.openjfx;

import java.util.List;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    private static final int width = 1024;
	private static final int height = 768;
    private int racketWidth = 50;
    private int racketHeight = 10;
    private double racketXPos = width / 2.;
	private double racketYPos = height - 40;
    private double ballXPos = width / 2; // ball at the center at game start
    private double ballYPos = height / 2;
    private int ballYSpeed = 1;
	private int ballXSpeed = 1;
    private int ballSize = 10;    
    private boolean gameStarted = false;
    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private boolean[][] bricks = new boolean[brickRows][brickCols];
    private int score = 0;

    @Override
    public void start(Stage stage) throws Exception {

        StackPane root = new StackPane(); //pr l'icone trophée

        Canvas canvas = new Canvas(width, height);
        root.getChildren().add(canvas); //pr hS

        VBox tropheeBox = new VBox(10);
        tropheeBox.setPadding(new Insets(10));
        tropheeBox.setAlignment(Pos.TOP_LEFT);

        Button trophee = new Button();
        trophee.setStyle("-fx-background-color: transparent;"); // Pas de fond pour le bouton

        try {

            Image imgTrophee = new Image(getClass().getResource("/images/trophy-star.png").toExternalForm());
            ImageView tropheeView = new ImageView(imgTrophee);
            tropheeView.setFitWidth(50);
            tropheeView.setFitHeight(50);
            trophee.setGraphic(tropheeView);
        }   catch (NullPointerException e) {
            System.err.println("Erreur : l'image 'trophy-star.png' n'a pas été trouvée.");
        }

        trophee.setOnAction(e -> TableauHighscores.afficheHighscores());
        tropheeBox.getChildren().add(trophee);
        root.getChildren().add(tropheeBox);

        tropheeBox.setVisible(true);

    
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
		tl.setCycleCount(Timeline.INDEFINITE);
		canvas.setOnMouseMoved(e ->  racketXPos  = e.getX());
		canvas.setOnMouseClicked(e -> {
            gameStarted = true;
            tropheeBox.setVisible(false);
        });
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        stage.setScene(new Scene(root));
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true; // Toutes les briques sont présentes au début
            }
        }
        
        stage.show();
        tl.play();

    }


    private void run(GraphicsContext gc) {
        // black background: TODO add better graphics using layers.
		gc.setFill(Color.BLACK); 
		gc.fillRect(0, 0, width, height);
		gc.setFill(Color.WHITE);
		gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);
        

		if(gameStarted) {
            gc.fillText("Score: " + score, width/2, height/2);
			ballXPos+=ballXSpeed;
			ballYPos+=ballYSpeed;
			gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);
            // collision mur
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
            
            if (ballXPos <= 0 || ballXPos >= width - ballSize) {
                ballXSpeed = -ballXSpeed; // Rebond horizontal
            }
            
            if (ballYPos <= 0) {
                ballYSpeed = -ballYSpeed; // Rebond vertical en haut de l'écran
            }
            
            if (ballYPos > height) {
                sauveScoreJeu();
                gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
                
            }
            // collision raquette
            if (ballYPos + ballSize >= racketYPos - racketHeight / 2 &&
                ballXPos + ballSize >= racketXPos - racketWidth / 2 &&
                ballXPos <= racketXPos + racketWidth / 2) {
                ballYSpeed = -ballYSpeed; // Rebond de la balle
            }


            if (ballYPos > racketYPos) {
                    sauveScoreJeu();
                    gameStarted=false;
                    for (int i = 0; i < brickRows; i++) {
                        for (int j = 0; j < brickCols; j++) {
                            bricks[i][j] = true; // Toutes les briques sont présentes au début
                        }
                    }
                    score = 0;
                }

		} else {
			gc.setStroke(Color.YELLOW);
			gc.setTextAlign(TextAlignment.CENTER);
			gc.strokeText("Click to Start", width / 2, height / 2);
			ballXPos = width / 2;
			ballYPos = height / 2;
		}
		
		gc.fillRect(racketXPos - racketWidth/2, racketYPos - racketHeight/2, racketWidth, racketHeight);
	}

    private void sauveScoreJeu() {
        List<Integer> listeScores = Score.ajoutScores();
        listeScores.add(score);
        Score.sauveScores(listeScores);
        System.out.println("Score obtenu : " + score);
    }
    public static void main(String[] args) {
        launch(args);

    }
}