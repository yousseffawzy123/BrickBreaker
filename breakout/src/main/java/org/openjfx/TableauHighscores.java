package org.openjfx;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TableauHighscores {

    public static void afficheHighscores() { // affiche le tableau

        Image fondImg= new Image(TableauHighscores.class.getResource("/background.jpeg").toExternalForm());
        Font policeCustom = Font.loadFont(TableauHighscores.class.getResource("/Bangers-Regular.ttf").toExternalForm(),30);
        List<Integer> scores = Score.ajoutScores();

        Collections.sort(scores, Collections.reverseOrder()); // tri décroissant
        Stage highscoreStage = new Stage();
        highscoreStage.setTitle("HIGHSCORES");


        StackPane rootPane = new StackPane();

        // Créer un ImageView pour afficher l'image de fond
        ImageView backgroundView = new ImageView(fondImg);
        backgroundView.setFitWidth(300); // Largeur de la scène
        backgroundView.setFitHeight(400); // Hauteur de la scène 

        Text titre = new Text("HIGHSCORES");
        titre.setFont(policeCustom);
        titre.setFill(Color.BLACK);

        VBox podiumBox = new VBox(10);
        podiumBox.setAlignment(Pos.BOTTOM_CENTER);

        int podium = Math.min(scores.size(), 3); // seulement les 3 plus grands pr faire un podium

        System.out.println("HIGHSCORES");
        for (int i = 0; i < podium; i++) {
            podiumBox.getChildren().add(creationPodium(i + 1, scores.get(i), policeCustom));
        }

        Button suppScores = new Button();
        suppScores.setStyle("-fx-background-color: transparent;");
        suppScores.setOnAction(e -> {
            Score.sauveScores(new ArrayList<>());
            highscoreStage.close();

        });

        try {
            Image imgSupp = new Image(TableauHighscores.class.getResource("/images/supp.png").toExternalForm());
            ImageView supprimerView = new ImageView(imgSupp);
            supprimerView.setFitWidth(30);
            supprimerView.setFitHeight(30);
            suppScores.setGraphic(supprimerView);
        } catch (NullPointerException e) {
            System.err.println("Erreur : l'image 'supprimer.png' n'a pas été trouvée." + e.getMessage());
        }

        StackPane.setAlignment(suppScores, Pos.BOTTOM_RIGHT); // croix en bas à droite

        StackPane suppScoresBouton = new StackPane();
        suppScoresBouton.getChildren().add(suppScores);
        suppScoresBouton.setAlignment(Pos.BOTTOM_RIGHT); // bouton en bas droite du SP

        VBox contBox = new VBox(20); // conteneur vertical pr pod et titre
        contBox.setAlignment(Pos.CENTER);
        contBox.getChildren().addAll(titre, podiumBox);


        rootPane.getChildren().addAll(backgroundView,contBox, suppScoresBouton);

        Scene highscoreScene = new Scene(rootPane, 300, 400);
        highscoreStage.setScene(highscoreScene);
        highscoreStage.show();
    }

    private static StackPane creationPodium(int pos, int score, Font policeCustom) {
        double largeur = 100 - (pos - 1) * 20;
        double hauteur = 50 + (3 - pos) * 20;

        Rectangle podiumMarche = new Rectangle(largeur, hauteur);
        podiumMarche.setArcWidth(10);
        podiumMarche.setArcHeight(10);

        switch (pos) {
            case 1 -> podiumMarche.setFill(Color.GOLD);
            case 2 -> podiumMarche.setFill(Color.SILVER);
            case 3 -> podiumMarche.setFill(Color.rgb(205, 127, 50));
            default -> podiumMarche.setFill(Color.GRAY);
        }

        Text scoreTexte = new Text(score + "");
        scoreTexte.setFont(policeCustom);
        scoreTexte.setFill(Color.BLACK);

        StackPane podiumPile = new StackPane();
        podiumPile.setAlignment(Pos.CENTER);
        podiumPile.getChildren().addAll(podiumMarche, scoreTexte);

        return podiumPile;
    }

    public static VBox afficherHighscoreMenu() { // affiche sur le menu icône trophée
        VBox tropheeBox = new VBox(10);
        tropheeBox.setPadding(new Insets(10));
        tropheeBox.setAlignment(Pos.TOP_LEFT);

        Button trophee = new Button();
        trophee.setStyle("-fx-background-color: transparent;");

        try {
            Image imgTrophee = new Image(
                    TableauHighscores.class.getResource("/images/trophy-star.png").toExternalForm());
            ImageView tropheeView = new ImageView(imgTrophee);
            tropheeView.setFitWidth(50);
            tropheeView.setFitHeight(50);
            trophee.setGraphic(tropheeView);
        } catch (NullPointerException e) {
            System.err.println("Erreur : l'image 'trophy-star.png' n'a pas été trouvée." + e.getMessage());
        }

        trophee.setOnAction(e -> afficheHighscores());
        tropheeBox.getChildren().add(trophee);
        return tropheeBox;
    }

    public static void main(String[] args) {
        afficheHighscores();
    }

}
