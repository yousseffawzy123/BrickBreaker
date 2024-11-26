package org.openjfx;

import java.util.Random;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.File;

public class BreakOut extends Application {

    private boolean isPaused = false; // Variable pour l'état de pause
    private static final int width = 1024;
    private static final int height = 768;
    private int racketWidth = 50; // largeur raquette
    private int racketHeight = 10; // longueur de la raquette
    private double racketXPos = width / 2.;
    private double racketYPos = height - 40;
    double ballXPos = width / 2; // balle au centre au début du jeu
    double ballYPos = height / 2;
    int score = 0;
    private int ballSize = 15;
    double ballXSpeed;
    double ballYSpeed;
    private boolean gameStarted = false;
    private final int brickRows = 5; // rangée de briques
    private final int brickCols = 12; // colonne
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private Bricks[][] bricks = new Bricks[brickRows][brickCols];
    private Random random = new Random();
    private final Image backgroundImage = new Image(
            "file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/imagefond.jpg");
    private int currentLevel = 1; // Niveau actuel, commence par le niveau 1
    private static int timeLeft = 180; // pour le chrono ca fais 3min la brique pourra l'incrementer aussi

    private ListeNiveaux listNiv = new ListeNiveaux();
    private int niveau = random.nextInt(10);
    private Gagne pageGagne = new Gagne();

    // LE CHRONO
    public void startChronometer(Label chronoLabel) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    timeLeft--;// maj du temps qui rest
                    updateChrono(chronoLabel); // maj affichage du chrono
                }));
        timeline.setCycleCount(Timeline.INDEFINITE); // Répéter indéfiniment
        timeline.play(); // dmr le chronomètre
    }

    public void updateChrono(Label chronoLabel) {
        int minutes = timeLeft / 60;
        int seconds = timeLeft % 60;

        // affichage du temps restant
        String timeString = String.format("%02d:%02d", minutes, seconds); // mode d'affichage
        chronoLabel.setText(timeString); // Met à jour le label avec le chrono
        if (timeLeft <= 0) {
            gameStarted = false;
            // perdu();
        }
    }

    @Override
    public void start(Stage stage) throws Exception {
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        if (backgroundImage == null) {
            System.out.println("Image non chargée !");
            return; // je sors du jeu si ya pas d'image
        } else {
            gc.setFill(Color.BLACK); // Sinon, fond noir
            gc.fillRect(0, 0, width, height);
        }
        currentLevel = 1;
        // vitesse de depart de la balle pour qu'elle reste pas au milieu de l'ecran
        ballXSpeed = getBallSpeed(currentLevel);
        ballYSpeed = getBallSpeed(currentLevel);

        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);
        canvas.setOnMouseMoved(e -> racketXPos = e.getX());
        canvas.setOnMouseClicked(e -> {
            if (!isPaused) {
                gameStarted = true; // Démarrer le jeu si pas en pause
            }
        });
        // cree le chrono label
        Label chronoLabel = new Label();
        chronoLabel.setFont(Font.font(25));
        chronoLabel.setTextFill(Color.WHITE);
        chronoLabel.setLayoutX(width - 100);
        chronoLabel.setLayoutY(height - 50);
        // dmr le chrono
        startChronometer(chronoLabel);

        // cree le bouton pause et sa position
        Button pauseButton = new Button("Pause");
        pauseButton.setLayoutX(20); // 20px du côté gauche
        pauseButton.setLayoutY(height - 60); // 60px du bas
        pauseButton.setOnAction(e -> togglePause()); // Appel la méthode pour mettre en pause
        pauseButton.setStyle(
                "-fx-background-color: transparent; -fx-border-color: white; -fx-border-width: 2px; -fx-border-radius: 15px; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        // ajt le label du chrono au StackPane
        StackPane root = new StackPane(canvas, pauseButton, chronoLabel);
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        stage.setScene(new Scene(root));
        bricks = listNiv.getNiveaux(niveau).getBricks();
        stage.show();
        tl.play();

    }

    private void togglePause() {
        isPaused = !isPaused; // Bascule l'état de pause
    }

    private boolean veriftemps() {
        if (timeLeft > 0) {
            return true; // Si le temps est supérieur à zéro, on retourne vrai
        } else {
            // des qu'il vaut 0 on met faux
            return false;
            // perdu();
        }
    }

    // passer le niveau si toutes les briques sont cassées a separer certains vont
    // dans la classe niveaux
    private void passerAuNiveauSuivant() {
        boolean toutesLesBriquesCassees = true;

        // Vérifier si toutes les briques sont cassées
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j].getPresence()) {
                    toutesLesBriquesCassees = false;
                    break;
                }
            }
        }

        if (toutesLesBriquesCassees) {

            currentLevel++;
            if (currentLevel > 10) {
                currentLevel = 1;// ou niveaux mystere
            }

            ballXSpeed = getBallSpeed(currentLevel);
            ballYSpeed = getBallSpeed(currentLevel);

            // refaire les brique du niveaux suivant
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    bricks[i][j] = new Bricks(random.nextInt(6), true); // Créer de nouvelles briques
                }
            }

            // Réinitialiser la position de la balle
            ballXPos = width / 2;
            ballYPos = height / 2;

        }
    }

    public void run(GraphicsContext gc) {

        gc.drawImage(backgroundImage, 0, 0, width, height); // pour mon image de fond
        gc.setFill(Color.BLACK);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);

        if (gameStarted) {
            if (!isPaused) { // Vérifiez si le jeu n'est pas en pause
                gc.fillText("Score: " + score, 50, height - 30);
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
                                                                                            // brique
                                    }
                                    score += 10;
                                }
                            }
                        }
                    }
                }
                passerAuNiveauSuivant();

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
                }

                if (listNiv.getNiveaux(niveau).finished()) {
                    // Logique pour terminer le niveau
                }
            }
        } else {
            gc.setStroke(Color.WHITE);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Cliquez pour démarrer", width / 2, height / 2);
            ballXPos = width / 2;
            ballYPos = height / 2;
        }

        gc.fillRect(racketXPos - racketWidth / 2, racketYPos - racketHeight / 2, racketWidth, racketHeight);

    }

    private void gagne() {
        Stage winStage = new Stage();
        winStage.setTitle("Vous avez gagné!");

        // ce qui sera conteneur de notre fenetre
        StackPane winLayout = new StackPane();

        Image winBackgroundImage = new Image(
                "file:/Users/melissaboukais/Desktop/projet-pro-casse-brique-2024-25/breakout/images/gagne.jpg");
        ImageView backgroundImageView = new ImageView(winBackgroundImage);
        winLayout.getChildren().add(backgroundImageView);

        Label scoreLabel = new Label("Score: " + score);
        scoreLabel.setFont(Font.font(30));
        scoreLabel.setTextFill(Color.WHITE);
        StackPane.setAlignment(scoreLabel, Pos.TOP_CENTER);
        winLayout.getChildren().add(scoreLabel);

        Button rejouer = new Button("Recommencer");
        rejouer.setOnAction(e -> {
            gameStarted = true; // Recommencer le jeu a dmd
            // run();
            winStage.close();
        });

        Button sommaire = new Button("Retour au menu des niveaux");
        sommaire.setOnAction(e -> {
            // goToMainMenu(); // Retourner au menu principal
            winStage.close();
        });

        // ajt boutons au layout
        winLayout.getChildren().addAll(rejouer, sommaire);

        // leur position
        StackPane.setAlignment(rejouer, Pos.BOTTOM_LEFT);
        StackPane.setAlignment(sommaire, Pos.BOTTOM_RIGHT);

        // on cree la scene et on la met a la fenetre
        Scene winScene = new Scene(winLayout, 600, 400);
        winStage.setScene(winScene);

        winStage.show();
        // faire un bouton avec appel a la fonciotn passer au niveau suivant
    }

    public static void main(String[] args) {
        launch();
    }

    // la balle aura une vitesse différente selon les niveaux
    public double getBallSpeed(int level) {
        switch (level) {
            case 1:
                return 2;
            case 2:
                return 2.20;
            case 3:
                return 2.55;
            case 4:
                return 2.75;
            case 5:
                return 3;
            case 6:
                return 3.25;
            case 7:
                return 3.25;
            case 8:
                return 3.75;
            case 9:
                return 3.75;
            case 10:
                return 4;
            default:
                return 1.75;
        }
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    public double getBallXPos() {
        return ballXPos;
    }

    public void setBallXPos(int ballXPos) {
        this.ballXPos = ballXPos;
    }

    public double getBallYPos() {
        return ballYPos;
    }

    public void setBallYPos(int ballYPos) {
        this.ballYPos = ballYPos;
    }

    public double getBallXSpeed() {
        return ballXSpeed;
    }

    public void setBallXSpeed(int ballXSpeed) {
        this.ballXSpeed = ballXSpeed;
    }

    public double getBallYSpeed() {
        return ballYSpeed;
    }

    public void setBallYSpeed(int ballYSpeed) {
        this.ballYSpeed = ballYSpeed;
    }

    public boolean isPaused() {
        return isPaused;
    }

    public void setPaused(boolean paused) {
        isPaused = paused;
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    public void setGameStarted(boolean gameStarted) {
        this.gameStarted = gameStarted;
    }

}
