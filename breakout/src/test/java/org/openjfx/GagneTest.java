package org.openjfx;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.testfx.util.WaitForAsyncUtils;

class GagneTest {

    @Test
    void testGagne() {
        Platform.runLater(() -> {
            GameStage mockGameStage = new GameStage(1, 0, 0, 1, 1, false, false);
            Gagne gagne = new Gagne(mockGameStage);
            gagne.gagne(100);

            Stage winStage = getTopStage();
            assertNotNull(winStage, "La fenêtre de victoire devrait être créée");
            assertTrue(winStage.isShowing(), "La fenêtre de victoire devrait être affichée");
            assertEquals("Vous avez remporté cette partie !", winStage.getTitle(),
                    "Le titre de la fenêtre devrait être correct");
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    // pour obtenir la fenetre la plus recente
    private Stage getTopStage() {
        for (Window window : Window.getWindows()) {
            if (window instanceof Stage) {
                Stage stage = (Stage) window;
                if (stage.isShowing()) {
                    return stage;
                }
            }
        }
        return null;
    }
}
