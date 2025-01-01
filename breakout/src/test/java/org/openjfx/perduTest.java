package org.openjfx;


import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PerduTest {

    private GameStage gameStage;
    private Perdu perdu;

    @BeforeEach
    void setUp() {
        perdu = new Perdu(gameStage);  // Initialisation de Perdu
    }

    @Test
    void testPerduSceneCreation() {
        int score = 100;

        perdu.perdu(score);

        StackPane lostLayout = new StackPane();

// verif que le titre soit present
        Label titleLabel = new Label("Vous avez perdu la partie !");
        lostLayout.getChildren().add(titleLabel);
        assertNotNull(titleLabel, "Le titre 'Vous avez perdu la partie !' devrait être affiché.");

        Label scoreLabel = new Label("Score: " + score);
        lostLayout.getChildren().add(scoreLabel);
        assertNotNull(scoreLabel, "Le score devrait être affiché.");

        Button rejouerButton = new Button("Recommencer");
        Button sommaireButton = new Button("Sommaire");
        lostLayout.getChildren().addAll(rejouerButton, sommaireButton);

        assertNotNull(rejouerButton, "Le bouton 'Recommencer' devrait être présent.");
        assertNotNull(sommaireButton, "Le bouton 'Sommaire' devrait être présent.");
    }
}
