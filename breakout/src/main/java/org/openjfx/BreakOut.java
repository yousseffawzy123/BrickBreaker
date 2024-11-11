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
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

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
    private Image backgroundImage;
    private Scene menuScene, levelScene;
    
    // Gestionnaire des niveaux pour suivre les niveaux débloqués
    private List<Boolean> unlockedLevels = new ArrayList<>();
    
    @Override
    public void start(Stage stage) {
        try {
            // Initialisation des niveaux débloqués (par exemple, le niveau 1 est toujours débloqué, 
            // le niveau 2 est débloqué après avoir terminé le niveau 1)
            unlockedLevels.add(true);  // Le niveau 1 est débloqué par défaut
            unlockedLevels.add(false); // Le niveau 2 est verrouillé 
            unlockedLevels.add(false); // Le niveau 3 est verrouillé
            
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

            // Création de la scène des niveaux
            StackPane levelRoot = new StackPane();
            levelRoot.setStyle("-fx-background-color: black;");
            
            Text levelText = new Text("Sommaire des Niveaux");
            levelText.setFont(Font.font(30));
            levelText.setFill(Color.WHITE);
            levelRoot.getChildren().add(levelText);

            // Créer les boutons des niveaux dynamiquement en fonction des niveaux débloqués
            StackPane levelButtonsPane = new StackPane();
            levelButtonsPane.setStyle("-fx-background-color: black;");
            for (int i = 0; i < unlockedLevels.size(); i++) {
                if (unlockedLevels.get(i)) {
                    Button levelButton = new Button("Niveau " + (i + 1));
                    levelButton.setStyle("-fx-text-fill: purple;");
                    int levelIndex = i; // Nécessaire pour référencer correctement à l'intérieur du lambda
                    levelButton.setOnAction(e -> startLevel(levelIndex + 1, stage));
                    levelButtonsPane.getChildren().add(levelButton);
                    StackPane.setMargin(levelButton, new javafx.geometry.Insets(0, 0, 30 * (i + 1), 0)); // Espacer les boutons
                }
            }

            levelRoot.getChildren().add(levelButtonsPane);
            levelScene = new Scene(levelRoot, width, height);

            // Affichage de la scène du menu principal au démarrage
            stage.setScene(menuScene);
            stage.setTitle("Casse-brique");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Méthode pour simuler le démarrage d'un niveau et débloquer le niveau suivant
    private void startLevel(int levelNumber, Stage stage) {
        System.out.println("Démarrage du Niveau " + levelNumber);
        // Simuler que le joueur a terminé le niveau
        if (levelNumber < unlockedLevels.size()) {
            unlockedLevels.set(levelNumber, true); // Débloquer le niveau suivant
        }

        // Après avoir terminé un niveau, revenir à la scène de sélection des niveaux
        stage.setScene(levelScene);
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
                gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
            }
            // collision raquette
            if (ballYPos + ballSize >= racketYPos - racketHeight / 2 &&
                ballXPos + ballSize >= racketXPos - racketWidth / 2 &&
                ballXPos <= racketXPos + racketWidth / 2) {
    
                ballYSpeed = -ballYSpeed; // Rebond de la balle
            }
            if (ballYPos > racketYPos)
                {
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

    public static void main(String[] args) {
        launch(args);
    }
}