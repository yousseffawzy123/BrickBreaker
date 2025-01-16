package org.openjfx;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.openjfx.BreakOut.Laser;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.layout.HBox;
import javafx.util.Duration;
import javafx.scene.text.TextAlignment;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.application.Platform;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;
    private Image backgroundImage;
    private Scene menuScene, levelScene, settingsScene, previousScene;
    private int numJoueur; // Player number for multiplayer
    private MediaPlayer mediaPlayer;
    private Image muteIconImage;
    private Image unmuteIconImage;
    private ImageView volumeIcon;
    private int racketWidthInit = 50; // largeur raquette initale
    int racketWidth1 = racketWidthInit; // largeur raquette J1
    private int racketWidth2 = racketWidthInit; // largeur raquette J2
    private int racketHeight = 10; // longueur de la raquette
    private double racketXPos1 = width / 2;
    private double racketXPos2 = width / 2;
    private double racketYPos1 = height - 40;
    private double racketYPos2 = height - 40;
    private double ballXPos1 = width / 2;
    private double ballXPos2 = width / 2;
    private double ballYPos1 = height / 2;
    private double ballYPos2 = height / 2;
    int score1 = 0;
    int score2 = 0;
    private double ballYSpeed1 = 1;
    private double ballXSpeed1 = 1;
    private double ballYSpeed2 = 1;
    private double ballXSpeed2 = 1;
    private int ballSize = 10;
    private boolean gameStarted = false;
    private final int brickRows = 8;// rangee de brique
    private final int brickCols = 12; // colonne
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private Bricks[][] bricks = new Bricks[brickRows][brickCols];
    private Random random = new Random();
    private Media brickCasse = new Media(getClass().getResource("/sons/brickbreak.mp3").toString()); // variable pour
    // jouer un
    // bruitage
    private MediaPlayer brickCassePlayer = new MediaPlayer(brickCasse);
    int timeLeft = 300;// temps restant
    int vie1 = 3;// nombre de vie J1
    int vie2 = 3;// nombre de vie J2
    int ballStrength1 = 1;// la force de la balle pour savoir combien de point de vie elle retire a une
    // brique J1
    int ballStrength2 = 1;// la force de la balle pour savoir combien de point de vie elle retire a une
    // brique J2
    private ListeNiveaux listeNiv = new ListeNiveaux();
    private int niveau = random.nextInt(10);
    private boolean isMouseControl = false;
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean qPressed;
    private boolean dPressed;
    private Etat etatJeu = new Etat(null);
    private Timeline tl;
    private Timeline movementTimeline;
    List<Laser> lasers = new ArrayList<>();
    boolean laserActive = false;
    private Color couleur = Color.WHITE;
    private Client client;
    private boolean estMultijoueur=false;
    private EtatMulti etatMulti;



    public class Laser { // initalisation du laser

        double laserXPos, laserYPos;
        final double laserWidth = 5;
        final double laserHeigth = 20;
        boolean active = true;

        public Laser(double x, double y) {
            this.laserXPos = x;
            this.laserYPos = y;

        }

        public void move() {
            this.laserYPos -= 4;
        }

        public void draw(GraphicsContext gc) {
            if (active) {
                gc.setFill(Color.BLUEVIOLET);
                gc.fillRect(laserXPos - laserWidth / 2, laserYPos, laserWidth, laserHeigth);
            }
        }

        public void checkCollision(Bricks[][] bricks) {
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j].getPresence() && active) {
                        double brickX = j * (brickWidth + 5);
                        double brickY = i * (brickHeight + 5);
                        if (this.laserXPos + laserWidth >= brickX &&
                                this.laserXPos <= brickX + brickWidth &&
                                this.laserYPos <= brickY + brickHeight) {
                            if (bricks[i][j].getColor() != 5) { // vérifie si la brick est incassable
                                if (bricks[i][j].getColor() - ballStrength1 < 0) { // vérifie si la brick doit se casser
                                    bricks[i][j].setPresence(false); // fais disparaître la brick
                                    brickCassePlayer.seek(brickCassePlayer.getStartTime()); // revenir au début du son
                                    brickCassePlayer.play(); // jouer le son de la brique qui se casse
                                } else {
                                    bricks[i][j].setColor(bricks[i][j].getColor() - ballStrength1); // diminue le niveau
                                    // de la brick
                                }
                                score1 += 10;
                            }
                        }
                    }
                }
            }

        }
    }

    public void activeLaser(int joueur) { // fonction qui tire le laser
        double racketXPos = (joueur == 1) ? racketXPos1 : racketXPos2;
        double racketYPos = (joueur == 1) ? racketYPos1 : racketYPos2;
        if (!laserActive) { // si le laser n'a pas déjà été utilisé ou que le temps passé pour l'utiliser
                            // s'est écoulé alors
            laserActive = true;
            lasers.add(new Laser(racketXPos, racketYPos - racketHeight / 2)); // tirer le laser

            // Création de la timeline pour appeler la fonction régulièrement pendant 5
            // secondes
            Timeline laserTimeline = new Timeline(new KeyFrame(Duration.millis(500), e -> {
                lasers.add(new Laser(racketXPos, racketYPos - racketHeight / 2)); // Tirer un laser à chaque "tick" de
                                                                                  // la timeline
            }));

            laserTimeline.setCycleCount(5); // Cela va appeler la fonction 10 fois (toutes les 500ms pendant 5 secondes)
            laserTimeline.setOnFinished(e -> laserActive = false); // Après 5 secondes, rendre le laser inactif
            laserTimeline.play(); // Lancer la timeline
        }
    }

    public void init() {
        ballXSpeed1 = -(listeNiv.getNiveaux(niveau).getSpeed());
        ballYSpeed1 = listeNiv.getNiveaux(niveau).getSpeed();
        ballXSpeed2 = listeNiv.getNiveaux(niveau).getSpeed();
        ballYSpeed2 = listeNiv.getNiveaux(niveau).getSpeed();
        ballXPos1 = width / 2;
        ballYPos1 = height / 2;
        ballXPos2 = width / 2;
        ballYPos2 = height / 2;
        timeLeft = 300;
        racketWidth1 = racketWidthInit;
        racketXPos1 = width / 2;
        racketYPos1 = height - 40;
        racketWidth2 = racketWidthInit;
        racketXPos2 = width / 2;
        racketYPos2 = height - 40;
        vie1 = 3;
        vie2 = 3;
        ballStrength1 = 1;
        ballStrength2 = 1;
        score1 = 0;
        score2 = 0;
        listeNiv.getNiveaux(niveau).genereBricks();
        lasers.clear();
        laserActive = false;
    }

    public void bonus(int joueur) {
        int bonusrand = random.nextInt(5);
        switch (bonusrand) {
            case 0: // ajoute 1 min au timer
                timeLeft += 60;
                break;
            case 1:// ajoute une vie
                if (joueur == 1) {
                    vie1++;
                } else {
                    vie2++;
                }
                break;
            case 2:// augmente la taille de la rackette
                if (joueur == 1) {
                    racketWidth1 += 50;
                } else {
                    racketWidth2 += 50;
                }
                break;
            case 3:// augmente la force de la balle
                if (joueur == 1) {
                    ballStrength1++;
                } else {
                    ballStrength2++;
                }
                break;
            case 4:
                activeLaser(joueur);
                break;
        }
    }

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
    }

    private void run(GraphicsContext gc, Stage stage) {
        // fond noir : ajouter de meilleures graphiques en utilisant les couches.
        gc.drawImage(backgroundImage, 0, 0, width, height);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);

        if (gameStarted) {
            gc.fillText("Score: " + score1, 100, height - 100);
            gc.fillText("Vie restantes: " + (vie1), 100, height - 50);
            gc.fillText("Temps: " + timeLeft, 100, height - 150);
            gc.fillText("Force: " + ballStrength1, 100, height - 200);
            ballXPos1 += ballXSpeed1;
            ballYPos1 += ballYSpeed1;
            gc.setFill(couleur);
            gc.fillOval(ballXPos1, ballYPos1, ballSize, ballSize);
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

            for (Laser laser : lasers) {
                laser.move();
                laser.draw(gc);
                laser.checkCollision(bricks);
            }

            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j].getPresence()) {
                        double brickX = j * (brickWidth + 5);
                        double brickY = i * (brickHeight + 5);

                        if (ballXPos1 + ballSize >= brickX &&
                                ballXPos1 <= brickX + brickWidth &&
                                ballYPos1 + ballSize >= brickY &&
                                ballYPos1 <= brickY + brickHeight) {
                            ballYSpeed1 *= -1;
                            if (bricks[i][j].getColor() != 5) { // vérifie si la brick est incassable
                                if (bricks[i][j].getColor() - ballStrength1 < 0) { // vérifie si la brick doit se casser
                                    bricks[i][j].setPresence(false); // fais disparaître la brick
                                    brickCassePlayer.seek(brickCassePlayer.getStartTime()); // revenir au début du son
                                    brickCassePlayer.play(); // jouer le son de la brique qui se casse
                                    if (bricks[i][j].getBonus()) {
                                        bonus(1);
                                    }
                                } else {
                                    bricks[i][j].setColor(bricks[i][j].getColor() - ballStrength1); // diminue le niveau
                                    // de la brick
                                }
                                score1 += 10;
                            }
                        }
                    }
                }
            }

            if (ballXPos1 <= 0 || ballXPos1 >= width - ballSize) {
                ballXSpeed1 = -ballXSpeed1; // Rebond horizontal
            }

            if (ballYPos1 <= 0) {
                ballYSpeed1 = -ballYSpeed1; // Rebond vertical en haut de l'écran
            }

            // collision raquette
            if (ballYPos1 + ballSize >= racketYPos1 - racketHeight / 2 &&
                    ballXPos1 + ballSize >= racketXPos1 - racketWidth1 / 2 &&
                    ballXPos1 <= racketXPos1 + racketWidth1 / 2) {

                ballYSpeed1 = -ballYSpeed1; // Rebond de la balle
            }
            if (ballYPos1 > height) { // si la balle sors de l'écran par le bas
                if (vie1 >= 0) { // remets une balle s'il reste des vies
                    ballXPos1 = racketXPos1;
                    ballYPos1 = racketYPos1 - 20;
                    ballYSpeed1 = -ballYSpeed1; // faire redémarrer la balle sur la raquette
                    vie1--;
                } else {
                    verifPerdu(stage);
                }
            }

        } else {
            gc.setStroke(Color.WHITE);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Cliquez pour démarrer", width / 2, height / 2);
            init();
        }

        gc.fillRect(racketXPos1 - racketWidth1 / 2, racketYPos1 - racketHeight / 2, racketWidth1, racketHeight);

    }

    private void runMulti(GraphicsContext gc, Stage stage) {
        gc.drawImage(backgroundImage, 0, 0, width, height);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));

        if (gameStarted) {
            // Affichage des scores
            gc.fillText("J1: " + score1, 50, height - 50);
            gc.fillText("Vie: " + (vie1), 50, height - 100);
            gc.fillText("J2: " + score2, width - 150, height - 50);
            gc.fillText("Vie: " + (vie2), width - 150, height - 100);

            // Mise à jour et affichage des balles
            updateBall(gc, 1);
            updateBall(gc, 2);

            // Affichage et gestion des briques
            updateBricks(gc);

            // Affichage des raquettes
            gc.setFill(Color.RED);
            gc.fillRect(racketXPos1 - racketWidth1 / 2, racketYPos1 - racketHeight / 2, racketWidth1, racketHeight);
            gc.setFill(Color.BLUE);
            gc.fillRect(racketXPos2 - racketWidth2 / 2, racketYPos2 - racketHeight / 2, racketWidth2, racketHeight);

            // maj des scores
            etatMulti.setScore("Joueur 1", score1);
            etatMulti.setScore("Joueur 2", score2);
            etatMulti.verifierGagnant();
            // Vérification de la condition de victoire
            checkWinCondition(stage);
        } else {
            // Écran de démarrage
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Cliquez pour démarrer", width / 2, height / 2);
            init();
            racketXPos2 = width - 160;
            racketXPos1 = 160;
        }
    }

   

    private void updateBall(GraphicsContext gc, int playerNum) {
        double ballXPos = (playerNum == 1) ? ballXPos1 : ballXPos2;
        double ballYPos = (playerNum == 1) ? ballYPos1 : ballYPos2;
        double ballXSpeed = (playerNum == 1) ? ballXSpeed1 : ballXSpeed2;
        double ballYSpeed = (playerNum == 1) ? ballYSpeed1 : ballYSpeed2;
        int vie = (playerNum == 1) ? vie1 : vie2;

        ballXPos += ballXSpeed;
        ballYPos += ballYSpeed;

        // Gestion des collisions avec les murs
        if (ballXPos <= 0 || ballXPos >= width - ballSize) {
            ballXSpeed = -ballXSpeed;
        }
        if (ballYPos <= 0) {
            ballYSpeed = -ballYSpeed;
        }

        // Gestion des collisions avec les raquettes
        double racketXPos = (playerNum == 1) ? racketXPos1 : racketXPos2;
        double racketYPos = (playerNum == 1) ? racketYPos1 : racketYPos2;
        double racketWidth = (playerNum == 1) ? racketWidth1 : racketWidth2;
        if (ballYPos + ballSize >= racketYPos - racketHeight / 2 &&
                ballXPos + ballSize >= racketXPos - racketWidth / 2 &&
                ballXPos <= racketXPos + racketWidth / 2) {

            ballYSpeed = -ballYSpeed; // Rebond de la balle
        }

        if (ballYPos > height) {
            if (vie >= 0) { // remets une balle s'il reste des vies
                ballXPos = racketXPos;
                ballYPos = racketYPos - 20;
                ballYSpeed = -ballYSpeed; // faire redémarrer la balle sur la raquette
                vie--;
            }
        }

        // Mise à jour des positions
        if (playerNum == 1) {
            ballXPos1 = ballXPos;
            ballYPos1 = ballYPos;
            ballXSpeed1 = ballXSpeed;
            ballYSpeed1 = ballYSpeed;
            vie1 = vie;
        } else {
            ballXPos2 = ballXPos;
            ballYPos2 = ballYPos;
            ballXSpeed2 = ballXSpeed;
            ballYSpeed2 = ballYSpeed;
            vie2 = vie;
        }

        // Affichage de la balle
        gc.setFill(playerNum == 1 ? Color.RED : Color.BLUE);
        gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);
    }

    private void updateBricks(GraphicsContext gc) {
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j].getPresence()) {
                    double brickX = j * (brickWidth + 5);
                    double brickY = i * (brickHeight + 5);
                    gc.drawImage(bricks[i][j].bricksImage(), brickX, brickY, brickWidth, brickHeight);

                    // Vérification des collisions pour les deux balles
                    checkBallBrickCollision(1, brickX, brickY, i, j);
                    checkBallBrickCollision(2, brickX, brickY, i, j);
                }
            }
        }
    }

    private void checkBallBrickCollision(int playerNum, double brickX, double brickY, int i, int j) {
        double ballXPos = (playerNum == 1) ? ballXPos1 : ballXPos2;
        double ballYPos = (playerNum == 1) ? ballYPos1 : ballYPos2;
        int ballStrength = (playerNum == 1) ? ballStrength1 : ballStrength2;

        if (ballXPos + ballSize >= brickX &&
                ballXPos <= brickX + brickWidth &&
                ballYPos + ballSize >= brickY &&
                ballYPos <= brickY + brickHeight) {

            if (playerNum == 1) {
                ballYSpeed1 *= -1;
            } else {
                ballYSpeed2 *= -1;
            }

            if (bricks[i][j].getColor() != 5) { // vérifie si la brick est cassable
                if (bricks[i][j].getColor() - ballStrength < 0) {
                    bricks[i][j].setPresence(false);
                    brickCassePlayer.seek(brickCassePlayer.getStartTime());
                    brickCassePlayer.play();
                    if (bricks[i][j].getBonus()) {
                        bonus(playerNum);
                    }
                } else {
                    bricks[i][j].setColor(bricks[i][j].getColor() - ballStrength);
                }
                if (playerNum == 1) {
                    score1 += 10;
                } else {
                    score2 += 10;
                }
            }
        }
    }

    public void checkWinCondition(Stage stage) {
        if (timeLeft < 0 || vie1 < 0 || vie2 < 0) {
            gameStarted = false;// arreter le jeu
            tl.stop();// arreter les timelines tl et movementTimeline pour qu'elles n'accelerent pas
            movementTimeline.stop();
            stage.setScene(menuScene);// revenir au menu principal
                
            if (vie2 <= 0 || (timeLeft < 0 && score1 > score2)) {
                System.out.println("Victoire du J1");
            } else {
                System.out.println("Victoire du J2");
            }
        }
    }



    @Override
    public void start(Stage stage) {
        try {
            setupMenuScene(stage);
            setupLevelScene(stage);
            setupSettingsScene(stage);

            // Démarrer l'application avec la scène du menu
            stage.setScene(menuScene);
            stage.setTitle("Casse-brique");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Configuration de la scène de Menu
    public void setupMenuScene(Stage stage) {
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
        startButton.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        exitButton.setStyle(
                "-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        startButton.setPrefWidth(200);
        startButton.setPrefHeight(50);
        exitButton.setPrefWidth(200);
        exitButton.setPrefHeight(50);

        // Action des boutons
        startButton.setOnAction(e -> setupModeSelectionScene(stage)); // Aller à la scène des niveaux
        exitButton.setOnAction(e -> stage.close()); // Fermer l'application

        // Icône de paramètres
        Image settingsIconImage = new Image(getClass().getResource("/new settings.png").toExternalForm());
        ImageView settingsIcon = new ImageView(settingsIconImage);
        settingsIcon.setFitWidth(60); // Taille de l'icône
        settingsIcon.setFitHeight(60);

        Button settingsButton = new Button();
        settingsButton.setGraphic(settingsIcon);
        settingsButton.setStyle("-fx-background-color: transparent; -fx-border-width: 0; -fx-padding: 0;");
        settingsButton.setOnAction(e -> {
            previousScene = stage.getScene();
            stage.setScene(settingsScene); // Aller à la scène des paramètres
        });

        VBox tropheeBox = TableauHighscores.afficherHighscoreMenu();

        // Mise en page du menu
        StackPane menuRoot = new StackPane();
        menuRoot.getChildren().addAll(canvas, titleText, tropheeBox, startButton, exitButton, settingsButton);
        menuRoot.setStyle("-fx-background-color: black;");

        StackPane.setAlignment(titleText, javafx.geometry.Pos.CENTER);
        StackPane.setAlignment(startButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(startButton, new javafx.geometry.Insets(0, 0, 80, 0));
        StackPane.setAlignment(exitButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(exitButton, new javafx.geometry.Insets(0, 0, 20, 0));
        StackPane.setAlignment(settingsButton, javafx.geometry.Pos.TOP_RIGHT); // Positionner le bouton paramètres
        StackPane.setMargin(settingsButton, new javafx.geometry.Insets(10, 10, 0, 0)); // Ajouter un marge

        menuScene = new Scene(menuRoot, width, height);
    }

    private void setupModeSelectionScene(Stage stage) {
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.drawImage(backgroundImage, 0, 0, width, height);

        Font customFont = Font.loadFont(getClass().getResource("/Bangers-Regular.ttf").toExternalForm(), 50);
        Text titleText = new Text("Choisissez le Mode de Jeu");
        titleText.setFont(customFont);
        titleText.setFill(Color.WHITE);

        Button individuelButton = new Button("Individuel");
        Button multijoueurButton = new Button("Multijoueur");
        Button multiReseauButton=new Button("Multijoueur en réseau");
        Button backButton = new Button("Retour");

        multiReseauButton.setStyle(
            "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        individuelButton.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        multijoueurButton.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        backButton.setStyle(
                "-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");

        individuelButton.setPrefWidth(200);
        individuelButton.setPrefHeight(50);
        multijoueurButton.setPrefWidth(200);
        multijoueurButton.setPrefHeight(50);
        multiReseauButton.setPrefWidth(250);
        multiReseauButton.setPrefHeight(50);
        backButton.setPrefWidth(200);
        backButton.setPrefHeight(50);

        // action du bouton "Individuel"
        individuelButton.setOnAction(e -> {
            // passer à la scène de niveau (individuel)
            stage.setScene(levelScene);
        });

        // action du bouton "Multijoueur"
        multijoueurButton.setOnAction(e -> {
            startLevelMulti(0, stage);
        });

        multiReseauButton.setOnAction(e->{
            TextInputDialog dialog = new TextInputDialog("localhost:12345");
            dialog.setTitle("Connexion au serveur");
            dialog.setHeaderText("Entrez l'adresse IP et le port du serveur");
            dialog.setContentText("IP: Port:");
            dialog.showAndWait().ifPresent(result -> {
            String[] parts = result.split(":");
            if (parts.length == 2) {
                String host = parts[0];
                int port = Integer.parseInt(parts[1]);
                startLevelMultiReseau(host, port, stage);
            }
        });      
        });

    
        Image settingsIconImage = new Image(getClass().getResource("/new settings.png").toExternalForm());
        ImageView settingsIcon = new ImageView(settingsIconImage);
        settingsIcon.setFitWidth(60); // Taille de l'icône
        settingsIcon.setFitHeight(60);

        Button settingsButton = new Button();
        settingsButton.setGraphic(settingsIcon);
        settingsButton.setStyle("-fx-background-color: transparent; -fx-border-width: 0; -fx-padding: 0;");
        settingsButton.setOnAction(e -> {
            previousScene = stage.getScene();
            stage.setScene(settingsScene); // Aller à la scène des paramètres
        });

        // bouton "retour" pour revenir au menu principal
        backButton.setOnAction(e -> stage.setScene(menuScene));

        // Utilisation d'un HBox pour espacer les boutons
        HBox buttonBox = new HBox(50); // Espace de 50px entre les boutons
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(individuelButton, multijoueurButton, settingsButton,multiReseauButton);

        // StackPane pour gérer l'alignement global
        
        StackPane modeSelectionRoot = new StackPane();
        modeSelectionRoot.getChildren().addAll(canvas, titleText, buttonBox, backButton, settingsButton);
        modeSelectionRoot.setStyle("-fx-background-color: black;");

        // Alignement et marges des éléments
        StackPane.setAlignment(titleText, javafx.geometry.Pos.TOP_CENTER);
        StackPane.setMargin(titleText, new javafx.geometry.Insets(30, 0, 0, 0));

        StackPane.setAlignment(buttonBox, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(buttonBox, new javafx.geometry.Insets(0, 0, 100, 0));

        StackPane.setAlignment(backButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(backButton, new javafx.geometry.Insets(0, 0, 30, 0));

        StackPane.setAlignment(settingsButton, javafx.geometry.Pos.TOP_RIGHT); // Positionner le bouton paramètres
        StackPane.setMargin(settingsButton, new javafx.geometry.Insets(10, 10, 0, 0)); // Ajouter un marge

        // Créer la scène et l'afficher
        Scene modeSelectionScene = new Scene(modeSelectionRoot, width, height);
        stage.setScene(modeSelectionScene);
    }

    // Configuration de la scène des niveaux
    public void setupLevelScene(Stage stage) {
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

        Image settingsIconImage = new Image(getClass().getResource("/new settings.png").toExternalForm());
        ImageView settingsIcon = new ImageView(settingsIconImage);
        settingsIcon.setFitWidth(60); // Taille de l'icône
        settingsIcon.setFitHeight(60);

        Button settingsButton = new Button();
        settingsButton.setGraphic(settingsIcon);
        settingsButton.setStyle("-fx-background-color: transparent; -fx-border-width: 0; -fx-padding: 0;");
        settingsButton.setOnAction(e -> {
            previousScene = stage.getScene();
            stage.setScene(settingsScene); // Aller à la scène des paramètres
        });
        StackPane.setAlignment(settingsButton, javafx.geometry.Pos.TOP_RIGHT); // Positionner le bouton paramètres
        StackPane.setMargin(settingsButton, new javafx.geometry.Insets(10, 10, 0, 0)); // Ajouter un marge

        Image buttonIconImage = new Image(getClass().getResource("/backIcon.png").toExternalForm());
        ImageView buttonIcon = new ImageView(buttonIconImage);
        buttonIcon.setFitWidth(60);
        buttonIcon.setFitHeight(60);

        Button backButton = new Button();
        backButton.setGraphic(buttonIcon);
        backButton.setStyle("-fx-background-color: transparent; -fx-border-width: 0; -fx-padding: 0;");
        backButton.setOnAction(e -> setupModeSelectionScene(stage)); // Aller à la scène des paramètres
        StackPane.setAlignment(backButton, javafx.geometry.Pos.TOP_LEFT); // Positionner le bouton paramètres
        StackPane.setMargin(backButton, new javafx.geometry.Insets(10, 10, 0, 0)); // Ajouter un marge

        // Déverrouiller les niveaux
        for (int i = 0; i < listeNiv.getSize(); i++) {
            listeNiv.getNiveaux(i).unlocked();
        }

        // Ajouter les boutons pour les niveaux déverrouillés
        for (int i = 0; i < listeNiv.getSize(); i++) {
            if (listeNiv.getNiveaux(i).getLocked()) {
                Button levelButton = new Button("Niveau " + (i + 1));
                levelButton.setStyle(
                        "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 24px; -fx-background-radius: 15;");
                int levelIndex = i;
                levelButton.setOnAction(e -> startLevel(levelIndex, stage)); // Démarrer le niveau
                gridPane.add(levelButton, i % 3, i / 3);
            }
        }

        StackPane.setAlignment(gridPane, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(gridPane, new javafx.geometry.Insets(150, 0, 0, 0));

        levelRoot.getChildren().addAll(canvas, levelText, gridPane, backButton, settingsButton);
        levelScene = new Scene(levelRoot, width, height);
    }

    // Configuration de la scène des paramètres avec le Slider
    private void setupSettingsScene(Stage stage) {
        backgroundImage = new Image(getClass().getResource("/background.jpeg").toExternalForm());
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.drawImage(backgroundImage, 0, 0, width, height);

        Font customFont = Font.loadFont(getClass().getResource("/Bangers-Regular.ttf").toExternalForm(), 70);
        Text settingsText = new Text("Settings");
        settingsText.setFont(customFont);
        settingsText.setFill(Color.WHITE);

        Media backgroundMusic = new Media(getClass().getResource("/background.mp3").toExternalForm());
        mediaPlayer = new MediaPlayer(backgroundMusic);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // boucler la musique
        mediaPlayer.play();

        // Slider de volume
        Slider volumeSlider = new Slider(0, 100, 50); // Valeur initiale à 50
        volumeSlider.setBlockIncrement(10);
        volumeSlider.setMajorTickUnit(10);
        volumeSlider.setMinorTickCount(1);
        volumeSlider.setMaxWidth(300);
        volumeSlider.setStyle("-fx-font-size: 16px;");
        mediaPlayer.volumeProperty().bind(volumeSlider.valueProperty().divide(100));

        // Label pour afficher la valeur du volume
        Text volumeLabel = new Text("Volume: " + (int) volumeSlider.getValue() + "%");
        volumeLabel.setFill(Color.WHITE);
        volumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            volumeLabel.setText("Volume: " + newValue.intValue() + "%");

            if (mediaPlayer.isMute() && newValue.intValue() > 0) {
                mediaPlayer.setMute(false);
                volumeIcon.setImage(unmuteIconImage); // changer l'icone a unmute
            }

            // mettre le volume du media player en fonction de la valeur du slider
            mediaPlayer.setVolume(newValue.doubleValue() / 100);
        });

        // Bouton de retour
        Button backButton = new Button("Back");
        backButton.setStyle(
                "-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        backButton.setPrefWidth(200);
        backButton.setPrefHeight(50);
        backButton.setOnAction(e -> stage.setScene(previousScene)); // Retour au menu

        muteIconImage = new Image(getClass().getResource("/MuteIcon.png").toExternalForm());
        unmuteIconImage = new Image(getClass().getResource("/Unmute Icon.png").toExternalForm());

        volumeIcon = new ImageView(unmuteIconImage);
        volumeIcon.setFitWidth(60);
        volumeIcon.setFitHeight(60);

        Button muteButton = new Button();
        muteButton.setGraphic(volumeIcon);
        muteButton.setStyle("-fx-background-color: transparent; -fx-border-width: 0;");

        muteButton.setOnAction(e -> {
            if (mediaPlayer.isMute()) {
                mediaPlayer.setMute(false);
                volumeIcon.setImage(unmuteIconImage); // Changer l'image à unmute
                volumeSlider.setValue(mediaPlayer.getVolume() * 100);
            } else {
                mediaPlayer.setMute(true);
                volumeIcon.setImage(muteIconImage); // Changer l'image à mute
                volumeSlider.setValue(0);
            }
        });

        // menu déroulant pour choisir la couleur
        Text colorLabel = new Text("Choose Color:");
        colorLabel.setFill(Color.WHITE);
        colorLabel.setFont(Font.font(20));

        // creer une liste de couleurs prédéfinies
        ObservableList<String> colorNames = FXCollections.observableArrayList(
                "Blanc", "Vert", "Bleu", "Jaune", "Violet", "Orange", "Noir", "Rouge");

        Map<String, Color> colorMap = new HashMap<>();
        colorMap.put("Blanc", Color.WHITE);
        colorMap.put("Vert", Color.GREEN);
        colorMap.put("Bleu", Color.BLUE);
        colorMap.put("Jaune", Color.YELLOW);
        colorMap.put("Violet", Color.PURPLE);
        colorMap.put("Orange", Color.ORANGE);
        colorMap.put("Noir", Color.BLACK);
        colorMap.put("Rouge", Color.RED);

        // creer un ComboBox pour afficher la liste des couleurs
        ComboBox<String> colorComboBox = new ComboBox<>(colorNames);
        colorComboBox.setValue(colorNames.get(0)); // valeur par défaut
        colorComboBox.setMaxWidth(150);

        // recuperer la couleur
        colorComboBox.setOnAction(e -> {
            String selectedColorName = colorComboBox.getValue();
            Color selectedColor = colorMap.get(selectedColorName);
            couleur = selectedColor;
            colorLabel.setFill(selectedColor);
        });

        // layout pour la couleur
        VBox colorLayout = new VBox(10);
        colorLayout.setAlignment(Pos.CENTER);
        colorLayout.getChildren().addAll(colorLabel, colorComboBox);

        Text controlModeLabel = new Text("Control Mode:");
        controlModeLabel.setFill(Color.WHITE);
        controlModeLabel.setFont(Font.font(20));

        RadioButton keyboardOption = new RadioButton("Keyboard");
        RadioButton mouseOption = new RadioButton("Mouse");
        keyboardOption.setFont(Font.font(16));
        mouseOption.setFont(Font.font(16));
        keyboardOption.setTextFill(Color.WHITE);
        mouseOption.setTextFill(Color.WHITE);

        ToggleGroup controlModeGroup = new ToggleGroup();
        keyboardOption.setToggleGroup(controlModeGroup);
        mouseOption.setToggleGroup(controlModeGroup);

        // Initialisation du mode de contrôle par défaut
        keyboardOption.setSelected(true); // Défaut : clavier
        controlModeGroup.selectedToggleProperty().addListener((observable, oldToggle, newToggle) -> {
            if (newToggle == keyboardOption) {
                isMouseControl = false;
                System.out.println("Mode de contrôle: Clavier");
                // Définir le mode de contrôle pour le clavier
            } else if (newToggle == mouseOption) {
                isMouseControl = true;
                System.out.println("Mode de contrôle: Souris");
                // Définir le mode de contrôle pour la souris
            }
        });

        VBox controlModeLayout = new VBox(10);
        controlModeLayout.setAlignment(Pos.CENTER);
        controlModeLayout.getChildren().addAll(controlModeLabel, keyboardOption, mouseOption);

        // Mise en page de la scène de paramètres
        VBox settingsLayout = new VBox(20);
        settingsLayout.setAlignment(Pos.CENTER);
        settingsLayout.getChildren().addAll(settingsText, volumeSlider, volumeLabel, muteButton, controlModeLayout,
                colorLayout,
                backButton);

        StackPane settingsRoot = new StackPane();
        settingsRoot.getChildren().addAll(canvas, settingsLayout);
        settingsRoot.setStyle("-fx-background-color: black;");

        StackPane.setAlignment(settingsText, javafx.geometry.Pos.TOP_CENTER);
        StackPane.setMargin(settingsText, new javafx.geometry.Insets(30, 0, 0, 0));
        StackPane.setAlignment(settingsLayout, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(settingsLayout, new javafx.geometry.Insets(50, 0, 0, 0));

        settingsScene = new Scene(settingsRoot, width, height);
    }

    // Méthode pour démarrer un niveau
    private void startLevel(int levelNumber, Stage stage) {
        niveau = levelNumber;
        leftPressed = false;
        rightPressed = false;
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc, stage)));
        tl.setCycleCount(Timeline.INDEFINITE);
        Scene gameScene = new Scene(new StackPane(canvas));

        // cree le chrono label
        Label chronoLabel = new Label();
        chronoLabel.setFont(Font.font(25));
        chronoLabel.setTextFill(Color.WHITE);
        chronoLabel.setLayoutX(width - 100);
        chronoLabel.setLayoutY(height - 50);
        // dmr le chrono
        startChronometer(chronoLabel);

        if (isMouseControl) {
            canvas.setOnMouseMoved(e -> racketXPos1 = e.getX());
        } else {
            // Ajout d'un gestionnaire pour les contrôles clavier

            gameScene.setOnKeyPressed(e -> {
                switch (e.getCode()) {
                    case LEFT -> leftPressed = true;
                    case RIGHT -> rightPressed = true;
                }
            });

            gameScene.setOnKeyReleased(e -> {
                switch (e.getCode()) {
                    case LEFT -> leftPressed = false;
                    case RIGHT -> rightPressed = false;
                }
            });
        }

        // Déplacement fluide basé sur l'état des touches
        movementTimeline = new Timeline(new KeyFrame(Duration.millis(10), e -> {
            if (leftPressed) {
                racketXPos1 = Math.max(0, racketXPos1 - 5); // Ajustez la vitesse ici
            }
            if (rightPressed) {
                racketXPos1 = Math.min(width - racketWidth1, racketXPos1 + 5); // Ajustez la vitesse ici
            }
        }));
        movementTimeline.setCycleCount(Timeline.INDEFINITE);

        canvas.setOnMouseClicked(e -> gameStarted = true);
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        stage.setScene(gameScene);
        bricks = listeNiv.getNiveaux(niveau).getBricks();
        stage.show();

        movementTimeline.play();
        tl.play();
    }

    private void startLevelMulti(int levelNumber, Stage stage) {
        niveau = levelNumber;
        leftPressed = false;
        rightPressed = false;
        qPressed = false;
        dPressed = false;

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        tl = new Timeline(new KeyFrame(Duration.millis(10), e -> runMulti(gc, stage)));
        tl.setCycleCount(Timeline.INDEFINITE);
        Scene gameScene = new Scene(new StackPane(canvas));

        // cree le chrono label
        Label chronoLabel = new Label();
        chronoLabel.setFont(Font.font(25));
        chronoLabel.setTextFill(Color.WHITE);
        chronoLabel.setLayoutX(width - 100);
        chronoLabel.setLayoutY(height - 50);
        // dmr le chrono
        startChronometer(chronoLabel);

        gameScene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case LEFT -> leftPressed = true;
                case RIGHT -> rightPressed = true;
                case D -> dPressed = true;
                case Q -> qPressed = true;
            }
        });
        gameScene.setOnKeyReleased(e -> {
            switch (e.getCode()) {
                case LEFT -> leftPressed = false;
                case RIGHT -> rightPressed = false;
                case D -> dPressed = false;
                case Q -> qPressed = false;
            }
        });

        // Déplacement fluide basé sur l'état des touches
        movementTimeline = new Timeline(new KeyFrame(Duration.millis(10), e -> {
            if (leftPressed) {
                racketXPos1 = Math.max(0, racketXPos1 - 5); // Ajustez la vitesse ici
            }
            if (rightPressed) {
                racketXPos1 = Math.min(width - racketWidth1, racketXPos1 + 5); // Ajustez la vitesse ici
            }
            if (qPressed) {
                racketXPos2 = Math.max(0, racketXPos2 - 5);
            }
            if (dPressed) {
                racketXPos2 = Math.min(width - racketWidth2, racketXPos2 + 5);
            }
        }));
        movementTimeline.setCycleCount(Timeline.INDEFINITE);

        canvas.setOnMouseClicked(e -> gameStarted = true);
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        stage.setScene(gameScene);
        bricks = listeNiv.getNiveaux(niveau).getBricks();
        stage.show();

        movementTimeline.play();
        tl.play();
    }

    void verifPassage() {
        if (listeNiv.getNiveaux(niveau).finished()) {
            niveau++;
            gameStarted = false;

            if (niveau > 10) {
                niveau = 1; // ou le niveau mystere
            }
            etatJeu.setGagne(true);
        }
    }
    void verifPerdu(Stage stage) {
        if (vie1 <= 0 || timeLeft <= 0) {
            etatJeu.setPerdu(true);
            sauveScoreJeu();
            gameStarted = false;
            tl.stop();
            movementTimeline.stop();
            stage.setScene(menuScene);
        }
    }

    private void sauveScoreJeu() {
        List<Integer> listeScores = Score.ajoutScores();
        listeScores.add(score1);
        Score.sauveScores(listeScores);
        System.out.println("Score obtenu : " + score1);
    }

    private void runMultiReseau(GraphicsContext gc, Stage stage) {
        try {
            if (estMultijoueur && gameStarted) {
                // dessiner 
                gc.clearRect(0, 0, width, height);
                gc.drawImage(backgroundImage, 0, 0, width, height);
                
                // stats et score
                gc.setFill(Color.WHITE);
                gc.setFont(Font.font(25));
                gc.fillText("J1: " + score1, 50, height - 50);
                gc.fillText("Vie: " + vie1, 50, height - 100);
                gc.fillText("J2: " + score2, width - 150, height - 50);
                gc.fillText("Vie: " + vie2, width - 150, height - 100);
                
                // Dessiner les bricks
                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        if (bricks[i][j].getPresence()) {
                            double brickX = j * (brickWidth + 5);
                            double brickY = i * (brickHeight + 5);
                            
                            // dessiner la brique
                            gc.drawImage(bricks[i][j].bricksImage(), brickX, brickY, brickWidth, brickHeight);
                            
                            //verifier si la balle 1 touche la brique
                            if (ballXPos1 + ballSize >= brickX &&
                                ballXPos1 <= brickX + brickWidth &&
                                ballYPos1 + ballSize >= brickY &&
                                ballYPos1 <= brickY + brickHeight) {
                                
                                // envoyer la collision a la serveur
                                client.envoyerAction("action:collision:1:" + i + ":" + j, numJoueur);
                            }
                            
                            if (ballXPos2 + ballSize >= brickX &&
                                ballXPos2 <= brickX + brickWidth &&
                                ballYPos2 + ballSize >= brickY &&
                                ballYPos2 <= brickY + brickHeight) {
                                
                                // envoyer la collision a la serveur
                                client.envoyerAction("action:collision:2:" + i + ":" + j, numJoueur);
                            }
                        }
                    }
                }
                
                // dessiner les balles
                gc.setFill(Color.RED);
                gc.fillOval(ballXPos1, ballYPos1, ballSize, ballSize);
                gc.setFill(Color.BLUE);
                gc.fillOval(ballXPos2, ballYPos2, ballSize, ballSize);
                
                // dessiner les raquettes
                gc.setFill(Color.RED);
                gc.fillRect(racketXPos1 - racketWidth1 / 2, racketYPos1 - racketHeight / 2, racketWidth1, racketHeight);
                gc.setFill(Color.BLUE);
                gc.fillRect(racketXPos2 - racketWidth2 / 2, racketYPos2 - racketHeight / 2, racketWidth2, racketHeight);
                
                // Player 1 touches
                if (numJoueur == 1) {
                    if (leftPressed && racketXPos1 > 0) {
                        deplacerRaquette(racketXPos1 - 5);
                    }
                    if (rightPressed && racketXPos1 < width - racketWidth1) {
                        deplacerRaquette(racketXPos1 + 5);
                    }
                }
                // Player 2 touches
                else if (numJoueur == 2) {
                    if (qPressed && racketXPos2 > 0) {
                        deplacerRaquette(racketXPos2 - 5);
                    }
                    if (dPressed && racketXPos2 < width - racketWidth2) {
                        deplacerRaquette(racketXPos2 + 5);
                    }
                }

                // Check racket collisions
                // Ball 1 with Racket 1
                if (ballYPos1 + ballSize >= racketYPos1 - racketHeight / 2 &&
                    ballXPos1 + ballSize >= racketXPos1 - racketWidth1 / 2 &&
                    ballXPos1 <= racketXPos1 + racketWidth1 / 2) {
                    
                    client.envoyerAction("action:racketCollision:1", numJoueur);
                }

                // Ball 2 with Racket 2
                if (ballYPos2 + ballSize >= racketYPos2 - racketHeight / 2 &&
                    ballXPos2 + ballSize >= racketXPos2 - racketWidth2 / 2 &&
                    ballXPos2 <= racketXPos2 + racketWidth2 / 2) {
                    
                    client.envoyerAction("action:racketCollision:2", numJoueur);
                }

                // Update ball positions
                ballXPos1 += ballXSpeed1;
                ballYPos1 += ballYSpeed1;
                ballXPos2 += ballXSpeed2;
                ballYPos2 += ballYSpeed2;
                
                // Check wall collisions
                if (ballXPos1 <= 0 || ballXPos1 >= width - ballSize) {
                    ballXSpeed1 = -ballXSpeed1;
                }
                if (ballYPos1 <= 0) {
                    ballYSpeed1 = -ballYSpeed1;
                }
                if (ballXPos2 <= 0 || ballXPos2 >= width - ballSize) {
                    ballXSpeed2 = -ballXSpeed2;
                }
                if (ballYPos2 <= 0) {
                    ballYSpeed2 = -ballYSpeed2;
                }

                // Check brick collisions for both balls
                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        if (bricks[i][j].getPresence()) {
                            double brickX = j * (brickWidth + 5);
                            double brickY = i * (brickHeight + 5);
                            
                            // Ball 1 collision
                            if (ballXPos1 + ballSize >= brickX &&
                                ballXPos1 <= brickX + brickWidth &&
                                ballYPos1 + ballSize >= brickY &&
                                ballYPos1 <= brickY + brickHeight) {
                                
                                ballYSpeed1 *= -1; 
                                
                                if (bricks[i][j].getColor() != 5) { 
                                    if (bricks[i][j].getColor() - ballStrength1 <= 0) {
                                        bricks[i][j].setPresence(false);
                                        brickCassePlayer.seek(brickCassePlayer.getStartTime());
                                        brickCassePlayer.play();
                                        if (bricks[i][j].getBonus()) {
                                            bonus(1);
                                        }
                                        score1 += 10;
                                    } else {
                                        bricks[i][j].setColor(bricks[i][j].getColor() - ballStrength1);
                                    }
                                    client.envoyerAction("brickHit:" + i + ":" + j + ":1:" + score1, numJoueur);
                                }
                            }
                            
                            // Ball 2 collision
                            if (ballXPos2 + ballSize >= brickX &&
                                ballXPos2 <= brickX + brickWidth &&
                                ballYPos2 + ballSize >= brickY &&
                                ballYPos2 <= brickY + brickHeight) {
                                
                                ballYSpeed2 *= -1;
                                if (bricks[i][j].getColor() != 5) {
                                    if (bricks[i][j].getColor() - ballStrength2 <= 0) {
                                        bricks[i][j].setPresence(false);
                                        brickCassePlayer.seek(brickCassePlayer.getStartTime());
                                        brickCassePlayer.play();
                                        if (bricks[i][j].getBonus()) {
                                            bonus(2);
                                        }
                                        score2 += 10;
                                    } else {
                                        bricks[i][j].setColor(bricks[i][j].getColor() - ballStrength2);
                                    }
                                    client.envoyerAction("brickHit:" + i + ":" + j + ":2:" + score2, numJoueur);
                                }
                            }
                        }
                    }
                }

                // Send updated game state to server
                envoyerEtatJeu();
            }
        } catch (Exception e) {
            System.err.println("Error in runMultiReseau: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void updateBrickState(int row, int col, int color, boolean presence) {
        if (row >= 0 && row < brickRows && col >= 0 && col < brickCols) {
            bricks[row][col].setColor(color);
            bricks[row][col].setPresence(presence);
        }
    }
    
    private void envoyerEtatJeu() {
        String etat = String.format("etatJeu:%f:%f:%f:%f:%d:%d:%d:%d",
            racketXPos1, racketXPos2, ballXPos1, ballYPos1, score1, score2, vie1, vie2);
        client.envoyerAction(etat, numJoueur);
    }

    

    private void dessinerJeu(GraphicsContext gc) {
        gc.clearRect(0, 0, width, height);
        gc.drawImage(backgroundImage, 0, 0, width, height);
        
        // Affichage des scores
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.fillText("J1: " + score1, 50, height - 50);
        gc.fillText("Vie: " + (vie1 ), 50, height - 100);
        gc.fillText("J2: " + score2, width - 150, height - 50);
        gc.fillText("Vie: " + (vie2), width - 150, height - 100);
        
        // Dessiner les raquettes
        gc.setFill(Color.RED);
        gc.fillRect(racketXPos1 - racketWidth1 / 2, racketYPos1 - racketHeight / 2, racketWidth1, racketHeight);
        gc.setFill(Color.BLUE);
        gc.fillRect(racketXPos2 - racketWidth2 / 2, racketYPos2 - racketHeight / 2, racketWidth2, racketHeight);
        
        // Dessiner les balles avec leurs couleurs respectives
        gc.setFill(Color.RED);  // Balle du joueur 1
        gc.fillOval(ballXPos1, ballYPos1, ballSize, ballSize);
        gc.setFill(Color.BLUE); // Balle du joueur 2
        gc.fillOval(ballXPos2, ballYPos2, ballSize, ballSize);
        
        // Dessiner les briques
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j].getPresence()) {
                    double brickX = j * (brickWidth + 5);
                    double brickY = i * (brickHeight + 5);
                    gc.drawImage(bricks[i][j].bricksImage(), brickX, brickY, brickWidth, brickHeight);
                }
            }
        }
    }
    
    

    public void mettreAJourDepuisEtat(double racketX1, double racketX2, 
                                     double ballX1, double ballY1, 
                                     double ballX2, double ballY2,
                                     int score1, int score2,
                                     int vie1, int vie2,
                                     int ballStrength1, int ballStrength2,
                                     int timeLeft, int niveau) {
        // Mettre a jour toutes les variables d'etat du jeu
        this.racketXPos1 = racketX1;
        this.racketXPos2 = racketX2;
        this.ballXPos1 = ballX1;
        this.ballYPos1 = ballY1;
        this.ballXPos2 = ballX2;
        this.ballYPos2 = ballY2;
        this.score1 = score1;
        this.score2 = score2;
        this.vie1 = vie1;
        this.vie2 = vie2;
        this.ballStrength1 = ballStrength1;
        this.ballStrength2 = ballStrength2;
        this.timeLeft = timeLeft;
        this.niveau = niveau;
    }

    
    private void deplacerRaquette(double nouvelleX) {
        if (numJoueur == 1) {
            racketXPos1 = nouvelleX;
        } else {
            racketXPos2 = nouvelleX;
        }
        if (estMultijoueur) {
            envoyerActionJoueur("deplacerRaquette:" + nouvelleX);
        }
    }

    private void envoyerActionJoueur(String action) {
        if (estMultijoueur) {
            client.envoyerAction(action, numJoueur);
        }
    }

    private void connecterAuServeur(String host, int port) {
        try {
            client = new Client(host, port, this);
            estMultijoueur = true;
            client.envoyerAction("demander numéro joueur", 0);
            String reponse = client.recevoirEtatJeu();
            numJoueur = Integer.parseInt(reponse.split(":")[1]);
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    private void startLevelMultiReseau(String host, int port, Stage stage) {
        try {
            client = new Client(host, port, this);
            estMultijoueur = true;
            
            niveau = 0; 
            leftPressed = false;
            rightPressed = false;
            qPressed = false;
            dPressed = false;
    
            bricks = new Bricks[brickRows][brickCols];
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    bricks[i][j] = new Bricks(0, true);
                }
            }

            Canvas canvas = new Canvas(width, height);
            GraphicsContext gc = canvas.getGraphicsContext2D();
            
            tl = new Timeline(new KeyFrame(Duration.millis(10), e -> runMultiReseau(gc, stage)));
            tl.setCycleCount(Timeline.INDEFINITE);
            
            Scene gameScene = new Scene(new StackPane(canvas));
            
            gameScene.setOnKeyPressed(e -> {
                switch (e.getCode()) {
                    case Q -> {
                        if (numJoueur == 1) leftPressed = true;
                        else if (numJoueur == 2) qPressed = true;
                    }
                    case D -> {
                        if (numJoueur == 1) rightPressed = true;
                        else if (numJoueur == 2) dPressed = true;
                    }
                }
            });
            
            gameScene.setOnKeyReleased(e -> {
                switch (e.getCode()) {
                    case Q -> {
                        if (numJoueur == 1) leftPressed = false;
                        else if (numJoueur == 2) qPressed = false;
                    }
                    case D -> {
                        if (numJoueur == 1) rightPressed = false;
                        else if (numJoueur == 2) dPressed = false;
                    }
                }
            });
    
            Label chronoLabel = new Label();
            chronoLabel.setFont(Font.font(25));
            chronoLabel.setTextFill(Color.WHITE);
            chronoLabel.setLayoutX(width - 100);
            chronoLabel.setLayoutY(height - 50);
            startChronometer(chronoLabel);
    
            stage.setWidth(width);
            stage.setHeight(height);
            stage.setTitle("Breakout - Multijoueur en réseau");
            stage.setScene(gameScene);
            
            bricks = listeNiv.getNiveaux(niveau).getBricks();
            
            stage.show();
            client.envoyerAction("ready", numJoueur); // Send ready signal
            tl.play();
            
            gameStarted = true;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void setGameStarted(boolean gameStarted) {
        this.gameStarted = gameStarted;
    }

    public void setNumJoueur(int numJoueur) {
        this.numJoueur = numJoueur;
    }

    public static void main(String[] args) {
        launch(args);
    }
}