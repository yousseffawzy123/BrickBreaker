package org.openjfx;

import java.util.ArrayList;
import java.util.Random;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import javafx.scene.text.Text;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.scene.input.KeyCode; 
import java.util.List;
import javafx.animation.PauseTransition;
import javafx.util.Duration;


public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;
    private int racketWidthInit = 50; // largeur raquette initale
    private int racketWidth = racketWidthInit; // largeur raquette
    private int racketHeight = 10; // longueur de la raquette
    private double racketXPos = width / 2.;
    private double racketYPos = height - 40;
    private double ballXPos = width / 2;
    private double ballYPos = height / 2;
    private int score = 0;
    private int ballYSpeed = 1 + score / 10;
    private int ballXSpeed = 1 + score / 10;
    private int ballSize = 10;
    private boolean gameStarted = false;
    private final int brickRows = 5;// rangee de brique
    private final int brickCols = 12; // colonne
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private Bricks[][] bricks = new Bricks[brickRows][brickCols];
    private Random random = new Random();
    private Media brickCasse = new Media(getClass().getResource("/sons/brickbreak.mp3").toString()); // variable pour
    // jouer un
    // bruitage
    private MediaPlayer brickCassePlayer = new MediaPlayer(brickCasse);
    private ListeNiveaux listNiv = new ListeNiveaux();// ArrayList contenant les 11 niveaux
    private int niveau = random.nextInt(10);// niveau actuel
    private int timeLeft = 300;// temps restant
    private int vie = 2;// nombre de vie
    private int ballStrength = 1;// la force de la balle pour savoir combien de point de vie elle retire a une
    // brique
    private Scene menuScene, levelScene;
    private Image backgroundImage = new Image(getClass().getResource("/background.jpeg").toExternalForm());
    private List<Laser> lasers = new ArrayList<>();
    private boolean laserActive = false;



    public void init() {
        timeLeft = 300;
        racketWidth = racketWidthInit;
        vie = 2;
        ballStrength = 1;
        lasers.clear();
        laserActive = false;

    }
    public class Laser{ // initalisation du laser

        double laserXPos, laserYPos;
        final double laserWidth = 5;
        final double laserHeigth = 20;
        boolean active = true;

        public Laser(double x, double y){
            this.laserXPos = x;
            this.laserYPos = y;
        
        }
        public void move(){
            this.laserYPos -= 4;
        }

        public void draw(GraphicsContext gc){
            if(active){
                gc.setFill(Color.BLUEVIOLET);
                gc.fillRect(laserXPos - laserWidth/2 , laserYPos, laserWidth, laserHeigth);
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
                            bricks[i][j].setPresence(false); 
                            active = false;
                            brickCassePlayer.seek(brickCassePlayer.getStartTime());
                            brickCassePlayer.play();
                            score += 10;
                        }
                    }
                }
            }
        }

    }
    public void bonus() {
        int bonusrand = random.nextInt(5);
        switch (bonusrand) {
            case 0: // ajoute 1 min au timer
                timeLeft += 60;
                break;
            case 1:// ajoute une vie
                vie++;
                break;
            case 2:// augmente la taille de la rackette
                racketWidth += 10;
                break;
            case 3:// augmente la force de la balle
                ballStrength++;
                break;
        }
    }

    private void run(GraphicsContext gc) {
        // black background: TODO add better graphics using layers.
        gc.drawImage(backgroundImage, 0, 0, width, height);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);

        if (gameStarted) {
            gc.fillText("Score: " + score, 100, height - 100);
            gc.fillText("Vie restantes : " + (vie + 1), 100, height - 50);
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

            for (Laser laser: lasers){
                laser.move();
                laser.draw(gc);
                laser.checkCollision(bricks);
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
                                if (bricks[i][j].getColor() - ballStrength < 0) { // vérifie si la brick doit se casser
                                    bricks[i][j].setPresence(false); // fais disparaître la brick
                                    brickCassePlayer.seek(brickCassePlayer.getStartTime()); // revenir au début du son
                                    brickCassePlayer.play(); // jouer le son de la brique qui se casse
                                    if (bricks[i][j].getBonus()) {
                                        bonus();
                                    }
                                } else {
                                    bricks[i][j].setColor(bricks[i][j].getColor() - ballStrength); // diminue le niveau
                                    // de la brick
                                }
                                score += 10;
                            }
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
                if (vie > 0) { // remets une balle s'il reste des vies
                    ballXPos = width / 2;
                    ballYPos = height / 2;
                    vie--;
                } else {
                    gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
                    vie = 2;
                }
            }
            // collision raquette
            if (ballYPos + ballSize >= racketYPos - racketHeight / 2 &&
                    ballXPos + ballSize >= racketXPos - racketWidth / 2 &&
                    ballXPos <= racketXPos + racketWidth / 2) {

                ballYSpeed = -ballYSpeed; // Rebond de la balle
            }
            if (ballYPos > racketYPos) { // si la balle sors de l'écran par le bas
                if (vie > 0) { // vérifie s'il reste des vies
                    ballXPos = width / 2;
                    ballYPos = height / 2;
                    vie--;
                } else {
                    gameStarted = false;
                    listNiv.getNiveaux(niveau).genereBricks(); // regénère un niveau
                    score = 0;
                }
            }

            if (listNiv.getNiveaux(niveau).finished()) {

            }
        } else {
            gc.setStroke(Color.WHITE);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Cliquez pour démarrer", width / 2, height / 2);
            ballXPos = width / 2;
            ballYPos = height / 2;
            init();
        }

        gc.fillRect(racketXPos - racketWidth / 2, racketYPos - racketHeight / 2, racketWidth, racketHeight);

    }

    public void activeLaser(){ // fonction qui tire le laser
        if (!laserActive){ // si le laser n'a pas deja etait utilisé ou que le temps passé pour l'utilisé s'est découlé alors
            laserActive = true;
            lasers.add(new Laser(racketXPos,racketYPos - racketHeight/2)); //tirer laser
            PauseTransition pause = new PauseTransition(Duration.seconds(5.5)); // methode pour faire un delay
            pause.setOnFinished(e-> laserActive = false);
            pause.play();
        } 
        
    }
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

        // bouton "Jouer" modifié pour ouvrir une nouvelle scène de sélection de mode de jeu
        startButton.setOnAction(e -> setupModeSelectionScene(stage));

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
        Button backButton = new Button("Retour");

        individuelButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        multijoueurButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        backButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");

        individuelButton.setPrefWidth(200);
        individuelButton.setPrefHeight(50);
        multijoueurButton.setPrefWidth(200);
        multijoueurButton.setPrefHeight(50);
        backButton.setPrefWidth(200);
        backButton.setPrefHeight(50);

        // action du bouton "Individuel"
        individuelButton.setOnAction(e -> {
            // passer à la scène de niveau (individuel)
            stage.setScene(levelScene);
        });

        // action du bouton "Multijoueur"
        multijoueurButton.setOnAction(e -> {
            System.out.println("Mode Multijoueur - En développement");
        });

        // bouton "retour" pour revenir au menu principal
        backButton.setOnAction(e -> stage.setScene(menuScene));

        // Utilisation d'un HBox pour espacer les boutons
        HBox buttonBox = new HBox(50);  // Espace de 50px entre les boutons
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(individuelButton, multijoueurButton);

        // StackPane pour gérer l'alignement global
        StackPane modeSelectionRoot = new StackPane();
        modeSelectionRoot.getChildren().addAll(canvas, titleText, buttonBox, backButton);
        modeSelectionRoot.setStyle("-fx-background-color: black;");

        // Alignement et marges des éléments
        StackPane.setAlignment(titleText, javafx.geometry.Pos.TOP_CENTER);
        StackPane.setMargin(titleText, new javafx.geometry.Insets(30, 0, 0, 0));

        StackPane.setAlignment(buttonBox, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(buttonBox, new javafx.geometry.Insets(0, 0, 100, 0));

        StackPane.setAlignment(backButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(backButton, new javafx.geometry.Insets(0, 0, 30, 0));

        // Créer la scène et l'afficher
        Scene modeSelectionScene = new Scene(modeSelectionRoot, width, height);
        stage.setScene(modeSelectionScene);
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

        for (int i = 0; i < listNiv.getSize(); i++) {
            listNiv.getNiveaux(i).unlocked();
        }

        for (int i = 0; i < listNiv.getSize(); i++) {
            if (listNiv.getNiveaux(i).getLocked()) {
                Button levelButton = new Button("Niveau " + (i + 1));
                levelButton.setStyle(
                        "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 24px; -fx-background-radius: 15;");
                int levelIndex = i;
                levelButton.setOnAction(e -> startLevel(levelIndex, stage));
                gridPane.add(levelButton, i % 3, i / 3);
            }
        }

        StackPane.setAlignment(gridPane, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(gridPane, new javafx.geometry.Insets(150, 0, 0, 0));
        Button backButton = new Button("Retour");
        backButton.setStyle(
                "-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 24px; -fx-background-radius: 15;");
        backButton.setOnAction(e -> stage.setScene(menuScene));  // Changer de scène vers le menu

        StackPane.setAlignment(backButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(backButton, new javafx.geometry.Insets(0, 0, 30, 0)); // Positionner le bouton en bas

        levelRoot.getChildren().addAll(canvas, levelText, gridPane, backButton);
        levelScene = new Scene(levelRoot, width, height);
    }


    private void startLevel(int levelNumber, Stage stage) {
        niveau = levelNumber;
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);
        canvas.setOnMouseMoved(e -> racketXPos = e.getX());
        canvas.setOnMouseClicked(e -> { gameStarted = true; activeLaser();});   //tir le laser quand on appuie sur la souris

        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        stage.setScene(new Scene(new StackPane(canvas)));
        bricks = listNiv.getNiveaux(niveau).getBricks();
        stage.show();
        tl.play();

    }

    public static void main(String[] args) {
        launch();
    }

}