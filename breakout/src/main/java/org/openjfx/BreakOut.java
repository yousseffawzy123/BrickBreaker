package org.openjfx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.input.MouseEvent;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;
    private Image backgroundImage;
    private Scene menuScene, levelScene, settingsScene;
    private ListeNiveaux listeNiv = new ListeNiveaux(); // Liste des niveaux
    private int niveau = 0; // Niveau actuel
    private MediaPlayer mediaPlayer;
    private Image muteIconImage;
    private Image unmuteIconImage;
    private ImageView volumeIcon; 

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

        // Action des boutons
        startButton.setOnAction(e -> stage.setScene(levelScene)); // Aller à la scène des niveaux
        exitButton.setOnAction(e -> stage.close()); // Fermer l'application

        // Icône de paramètres
        Image settingsIconImage = new Image(getClass().getResource("/new settings.png").toExternalForm()); 
        ImageView settingsIcon = new ImageView(settingsIconImage);
        settingsIcon.setFitWidth(60);  // Taille de l'icône
        settingsIcon.setFitHeight(60);

        Button settingsButton = new Button();
        settingsButton.setGraphic(settingsIcon);
        settingsButton.setStyle("-fx-background-color: transparent; -fx-border-width: 0; -fx-padding: 0;");
        settingsButton.setOnAction(e -> stage.setScene(settingsScene)); // Aller à la scène des paramètres

        // Mise en page du menu
        StackPane menuRoot = new StackPane();
        menuRoot.getChildren().addAll(canvas, titleText, startButton, exitButton, settingsButton);
        menuRoot.setStyle("-fx-background-color: black;");

        StackPane.setAlignment(titleText, javafx.geometry.Pos.CENTER);
        StackPane.setAlignment(startButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(startButton, new javafx.geometry.Insets(0, 0, 80, 0));
        StackPane.setAlignment(exitButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(exitButton, new javafx.geometry.Insets(0, 0, 20, 0));
        StackPane.setAlignment(settingsButton, javafx.geometry.Pos.TOP_RIGHT);  // Positionner le bouton paramètres
        StackPane.setMargin(settingsButton, new javafx.geometry.Insets(10, 10, 0, 0)); // Ajouter un marge

        menuScene = new Scene(menuRoot, width, height);
    }

    // Configuration de la scène des niveaux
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


         Image settingsIconImage = new Image(getClass().getResource("/new settings.png").toExternalForm()); 
        ImageView settingsIcon = new ImageView(settingsIconImage);
        settingsIcon.setFitWidth(60);  // Taille de l'icône
        settingsIcon.setFitHeight(60);

        Button settingsButton = new Button();
        settingsButton.setGraphic(settingsIcon);
        settingsButton.setStyle("-fx-background-color: transparent; -fx-border-width: 0; -fx-padding: 0;");
        settingsButton.setOnAction(e -> stage.setScene(settingsScene)); // Aller à la scène des paramètres
        StackPane.setAlignment(settingsButton, javafx.geometry.Pos.TOP_RIGHT);  // Positionner le bouton paramètres
        StackPane.setMargin(settingsButton, new javafx.geometry.Insets(10, 10, 0, 0)); // Ajouter un marge
        
        
        Image buttonIconImage = new Image(getClass().getResource("/backIcon.png").toExternalForm());
        ImageView buttonIcon = new ImageView(buttonIconImage);
        buttonIcon.setFitWidth(60);
        buttonIcon.setFitHeight(60);

        Button backButton = new Button();
        backButton.setGraphic(buttonIcon);
        backButton.setStyle("-fx-background-color: transparent; -fx-border-width: 0; -fx-padding: 0;");
        backButton.setOnAction(e -> stage.setScene(menuScene)); // Aller à la scène des paramètres
        StackPane.setAlignment(backButton, javafx.geometry.Pos.TOP_LEFT);  // Positionner le bouton paramètres
        StackPane.setMargin(backButton, new javafx.geometry.Insets(10, 10, 0, 0)); // Ajouter un marge
        


        // Déverrouiller les niveaux
        for (int i = 0; i < listeNiv.getSize(); i++) {
            listeNiv.getNiveaux(i).unlocked();
        }

        // Ajouter les boutons pour les niveaux déverrouillés
        for (int i = 0; i < listeNiv.getSize(); i++) {
            if (listeNiv.getNiveaux(i).getLocked()) {
                Button levelButton = new Button("Niveau " + (i + 1));
                levelButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 24px; -fx-background-radius: 15;");
                int levelIndex = i;
                levelButton.setOnAction(e -> startLevel(levelIndex + 1, stage)); // Démarrer le niveau
                gridPane.add(levelButton, i % 3, i / 3);
            }
        }

        StackPane.setAlignment(gridPane, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(gridPane, new javafx.geometry.Insets(150, 0, 0, 0));

        levelRoot.getChildren().addAll(canvas, levelText, gridPane,backButton,settingsButton);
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
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Loop the music
        mediaPlayer.play();
       

        // Slider de volume
        Slider volumeSlider = new Slider(0, 100, 50);  // Valeur initiale à 50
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
             volumeIcon.setImage(unmuteIconImage); // Update the icon to unmute
        }

    // Set the media player's volume according to the slider
            mediaPlayer.setVolume(newValue.doubleValue() / 100);
        });

        // Bouton de retour
        Button backButton = new Button("Back");
        backButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 15;");
        backButton.setPrefWidth(200);
        backButton.setPrefHeight(50);
        backButton.setOnAction(e -> stage.setScene(menuScene)); // Retour au menu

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

        // Mise en page de la scène de paramètres
        VBox settingsLayout = new VBox(20);
        settingsLayout.setAlignment(Pos.CENTER);
        settingsLayout.getChildren().addAll(settingsText, volumeSlider, volumeLabel,muteButton, backButton);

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
        System.out.println("Niveau " + levelNumber + " lancé !");
        // Ajouter ici la logique pour démarrer le niveau, par exemple afficher les briques et la raquette
    }

    public static void main(String[] args) {
        launch(args);
    }
}
