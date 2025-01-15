package org.openjfx;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.Start;
import org.testfx.util.WaitForAsyncUtils;
import static org.junit.jupiter.api.Assertions.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

class TableauHighscoresTest {

    private Stage stage;

    @Start
    private void start(Stage stage) {
        this.stage = stage;
    }

    @Test
    void testAfficheHighscores() {
        Platform.runLater(() -> {
            TableauHighscores.afficheHighscores();
            Stage highscoreStage = getTopModalStage();
            assertNotNull(highscoreStage, "La fenêtre des highscores devrait être ouverte");
            Scene scene = highscoreStage.getScene();
            assertNotNull(scene, "La scène devrait être créée");
            assertTrue(scene.getRoot().lookup("Text") != null, "Le titre 'HIGHSCORES' devrait être visible");
        });
        //att que la tache javafx se termine
        WaitForAsyncUtils.waitForFxEvents();
    }

    private Stage getTopModalStage() {
        for (Window window : Stage.getWindows()) {
            if (window instanceof Stage stage && stage.isShowing()
                    && stage.getModality() == Modality.APPLICATION_MODAL) {
                return stage;
            }
        }
        return null;
    }

    @Test
    void testCreationPodium() {
        Platform.runLater(() -> {
            Font policeCustom = Font
                    .loadFont(TableauHighscores.class.getResource("/Bangers-Regular.ttf").toExternalForm(), 30);
            StackPane podium = TableauHighscores.creationPodium(1, 100, policeCustom);
            assertNotNull(podium, "Le podium devrait être créé");
            assertEquals(2, podium.getChildren().size(), "Le podium devrait contenir 2 éléments (Rectangle et Text)");
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    void testAfficherHighscoreMenu() {
        VBox tropheeBox = TableauHighscores.afficherHighscoreMenu();
        assertNotNull(tropheeBox, "menu score devrait etre affiche");
        assertTrue(tropheeBox.getChildren().size() > 0, "le bouton trophe devrait etre affiche ");
    }

}
