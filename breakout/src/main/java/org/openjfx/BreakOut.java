package org.openjfx;

import java.util.Random;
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
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.image.Image;
//import javafx.scene.media.Media;
//import javafx.scene.media.MediaPlayer;
import java.io.File;

public class BreakOut extends Application {

    private boolean isPaused = false; // Variable pour l'état de pause
    private static final int width = 1024;
    private static final int height = 768;
    private int racketWidth = 50; // largeur raquette
    private int racketHeight = 10; // longueur de la raquette
    private double racketXPos = width / 2.;
    private double racketYPos = height - 40;
    private double ballXPos = width / 2; // ball at the center at game start
    private double ballYPos = height / 2;
    private int score = 0;
    private double ballYSpeed = 1.25 + score / 10;
    private double ballXSpeed = 1.25 + score / 10;
    private int ballSize = 10;
    private boolean gameStarted = false;
    private final int brickRows = 5;// rangee de brique
    private final int brickCols = 12; // colonne
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private Bricks[][] bricks = new Bricks[brickRows][brickCols];
    private Random random = new Random();
<<<<<<< HEAD
    private Image backgroundImage; // Image de fond pour chaque niveau
    private int currentLevel = 1; // Niveau actuel, commence par le niveau 1
=======
    private Media brickCasse = new Media(new File(
            "C:\\Users\\ouame\\Documents\\Université\\L2\\Prépro\\projet-pro-casse-brique-2024-25\\breakout\\sons\\brickbreak.mp3")
            .toURI().toString()); // variable pour jouer un bruitage
    private MediaPlayer brickCassePlayer = new MediaPlayer(brickCasse);
    private ListeNiveaux listNiv = new ListeNiveaux();
    private int niveau = random.nextInt(10);
>>>>>>> 22afef28445a55f3e4ae8bc143f1fafcec76f39c

    @Override
    public void start(Stage stage) throws Exception {
        currentLevel = 1;
        loadBackgroundImage(currentLevel);

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);
        canvas.setOnMouseMoved(e -> racketXPos = e.getX());
        canvas.setOnMouseClicked(e -> {
            if (!isPaused) {
                gameStarted = true; // Démarrer le jeu si pas en pause
            }
        });

        // Créer le bouton de pause et sa position
        Button pauseButton = new Button("Pause");
        pauseButton.setLayoutX(width - 110);
        pauseButton.setLayoutY(height - 60);
        pauseButton.setOnAction(e -> togglePause()); // Appeler la méthode pour mettre en pause

        StackPane root = new StackPane(canvas, pauseButton);
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
<<<<<<< HEAD
        stage.setScene(new Scene(root));

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = new Bricks(random.nextInt(6), true);
            }
        }

=======
        stage.setScene(new Scene(new StackPane(canvas)));
        bricks = listNiv.getNiveaux(niveau).getBricks();
>>>>>>> 22afef28445a55f3e4ae8bc143f1fafcec76f39c
        stage.show();
        tl.play();
    }

    private void togglePause() {
        isPaused = !isPaused; // Bascule l'état de pause
    }

    // pour choisir l'mage sleon le niveau
    private void loadBackgroundImage(int level) {
        System.out.println("Loading background image for level: " + level);
        backgroundImage = new Image(
                "file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/niveau" + level
                        + ".jpg");
    }

    // passer le niveau si toute les briques sont casse
    private boolean toutesLesBriquesCassees() {
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j].getPresence()) {
                    return false; // Une brique est encore présente
                }
            }
        }
        currentLevel++;
        if (currentLevel > 10) {
            currentLevel = 1; // Reviens au niveau 1 si nécessaire
        }
        loadBackgroundImage(currentLevel);
        return true; // Toutes les briques sont cassées
    }

    private void run(GraphicsContext gc) {
        // Dessiner l'image de fond
        gc.drawImage(backgroundImage, 0, 0, width, height); // pour mon image de fond
        gc.setFill(Color.BLACK);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);

        if (gameStarted) {
            if (!isPaused) { // Vérifiez si le jeu n'est pas en pause
                gc.fillText("Score: " + score, width / 2, height / 2);
                ballXPos += ballXSpeed;
                ballYPos += ballYSpeed;
                gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);
                // collision mur
                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        if (bricks[i][j].getPresence()) {
                            double brickX = j * (brickWidth + 5);
                            double brickY = i * (brickHeight + 5);
                            gc.drawImage(bricks[i][j].bricksImage(), brickX, brickY, brickWidth, brickHeight);
                        }
                    }
                }

                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        if (bricks[i][j].getPresence()) {
                            double brickX = j * (brickWidth + 5);
                            double brickY = i * (brickHeight + 5);

                            if (ballXPos + ballSize >= brickX &&
                                    ballXPos <= brickX + brickWidth &&
                                    ballYPos + ballSize >= brickY &&
                                    ballYPos <= brickY + brickHeight) {
                                ballYSpeed *= -1;
                                if (bricks[i][j].getColor() != 5) { // vérifie si la brick est incassable
                                    if (bricks[i][j].getColor() == 0) { // vérifie si la brick doit se casser
                                        bricks[i][j].setPresence(false); // fais disparaître la brick
                                    } else {
                                        bricks[i][j].setColor(bricks[i][j].getColor() - 1); // diminue le niveau de la
                                                                                            // brick
                                    }
                                    score += 10;
                                }
                            }
                        }
                    }
                }

<<<<<<< HEAD
                if (ballXPos <= 0 || ballXPos >= width - ballSize) {
                    ballXSpeed = -ballXSpeed; // Rebond horizontal
                }

                if (ballYPos <= 0) {
                    ballYSpeed = -ballYSpeed; // Rebond vertical en haut de l'écran
                }

                if (ballYPos > height) {
                    gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
                }
                // collision raquette
                if (ballYPos + ballSize >= racketYPos - racketHeight / 2 &&
                        ballXPos + ballSize >= racketXPos - racketWidth / 2 &&
                        ballXPos <= racketXPos + racketWidth / 2) {

                    ballYSpeed = -ballYSpeed; // Rebond de la balle
                }
                if (ballYPos > racketYPos) {
                    gameStarted = false;
                    for (int i = 0; i < brickRows; i++) {
                        for (int j = 0; j < brickCols; j++) {
                            bricks[i][j] = new Bricks(random.nextInt(6), true); // Toutes les briques sont présentes au
                                                                                // début
                        }
                    }
                    score = 0;
                }
            } else {
                gc.setStroke(Color.WHITE);
                gc.setTextAlign(TextAlignment.CENTER);
                gc.strokeText("Jeu en pause. Cliquez pour reprendre.", width / 2, height / 2);
=======
            if (ballXPos <= 0 || ballXPos >= width - ballSize) {
                ballXSpeed = -ballXSpeed; // Rebond horizontal
            }

            if (ballYPos <= 0) {
                ballYSpeed = -ballYSpeed; // Rebond vertical en haut de l'écran
            }

            if (ballYPos > height) {
                gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
            }
            // collision raquette
            if (ballYPos + ballSize >= racketYPos - racketHeight / 2 &&
                    ballXPos + ballSize >= racketXPos - racketWidth / 2 &&
                    ballXPos <= racketXPos + racketWidth / 2) {

                ballYSpeed = -ballYSpeed; // Rebond de la balle
            }
            if (ballYPos > racketYPos) {
                gameStarted = false;
                listNiv.getNiveaux(niveau).genereBricks();
                score = 0;
>>>>>>> 22afef28445a55f3e4ae8bc143f1fafcec76f39c
            }

            if (listNiv.getNiveaux(niveau).finished()) {

            }
        } else {
            gc.setStroke(Color.WHITE);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Cliquez pour démarrer", width / 2, height / 2);
            ballXPos = width / 2;
            ballYPos = height / 2;
        }
<<<<<<< HEAD
        gc.fillRect(racketXPos - racketWidth / 2, racketYPos - racketHeight / 2, racketWidth, racketHeight);
=======

        gc.fillRect(racketXPos - racketWidth / 2, racketYPos - racketHeight / 2, racketWidth, racketHeight);

>>>>>>> 22afef28445a55f3e4ae8bc143f1fafcec76f39c
    }

    public static void main(String[] args) {
        launch();
    }

    // la balle aura une vitesse differente selon les niveaux
    private double getBallSpeed(int level) {
        switch (level) {
            case 1:
                return 1.25;
            case 2:
                return 1.75;
            case 3:
                return 2.25;
            case 4:
                return 2.75;
            case 5:
                return 3.25;
            case 6:
                return 3.75;
            case 7:
                return 4.25;
            case 8:
                return 4.75;
            case 9:
                return 5.25;
            case 10:
                return 5.75;

            default:
                return 1.25; // Vitesse par défaut
        }
    }

}
