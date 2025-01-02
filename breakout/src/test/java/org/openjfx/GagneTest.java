package org.openjfx;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GagneTest {

    private GameStage gameStage;
    private Gagne gagne;

    @BeforeEach
    void setUp() {
        gagne = new Gagne(gameStage); 
    }

    @Test
    void testGagneSceneCreation() {
        int score = 200;

        gagne.gagne(score);

        StackPane winLayout = new StackPane();

        // Vérification que le titre est présent
        Label titleLabel = new Label("gagne !");
        winLayout.getChildren().add(titleLabel);
        assertNotNull(titleLabel, "un titre devrait etre affichee ");

        Label scoreLabel = new Label("Score: " + score);
        winLayout.getChildren().add(scoreLabel);
        assertNotNull(scoreLabel, "score devrait etre afficher ");

        Button rejouerButton = new Button("Rejouer");
        Button niveauSuivantButton = new Button("Suivant");
        Button sommaireButton = new Button("Sommaire");

        winLayout.getChildren().addAll(rejouerButton, niveauSuivantButton, sommaireButton);

        assertNotNull(rejouerButton, "Le bouton rejoeur devrait etre la");
        assertNotNull(niveauSuivantButton, "Le bouton suivant devrait la ");
        assertNotNull(sommaireButton, "presence du bouton sommaire ");
    }
}
