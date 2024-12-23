package org.openjfx;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import javafx.scene.layout.VBox;


class TableauHighscoresTest {

    private Stage stage;

    @BeforeEach
    void setUp() {
        Platform.startup(() -> {
            stage = new Stage();
        });
    }

    @AfterEach
    void tearDown() {
        Platform.runLater(() -> { // ferme la scene pares chaque test
            if (stage != null) {
                stage.close();
            }
        });
    }

    @Test
    void testAfficheHighscores() {
        Platform.runLater(() -> {
            TableauHighscores.afficherHighscoreMenu();
            Scene scene = stage.getScene();
            assertTrue(scene.lookup(".text").isVisible(), "Le titre 'HIGHSCORES' doit être visible");

           
        });
    }

    @Test
    void testCreationPodium() {
        Platform.runLater(() -> {
            StackPane podium = TableauHighscores.creationPodium(1, 100, null);
            assertNotNull(podium, "le podium est bien cree");
            assertEquals(1, podium.getChildren().size(), "doit y avoir podium ds stackpane");
        });
    }

    @Test
    void testAfficherHighscoreMenu() {
        // Tester l'affichage du menu des high scores
        Platform.runLater(() -> {
            VBox tropheeBox = TableauHighscores.afficherHighscoreMenu();
            assertNotNull(tropheeBox, "menu score devrait etre affiche");
            assertTrue(tropheeBox.getChildren().size() > 0, "le bouton trophe devrait etre affiche ");
        });
    }
}
