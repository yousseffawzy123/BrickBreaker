import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Settings {
    private Scene settingsScene;
    private Slider volumeSlider; // Le curseur pour ajuster le volume
    private Text volumeLabel; // Label affichant le volume
    private Button backButton; // Bouton pour revenir au menu

    public Settings(Stage stage) {
        setupSettingsScene(stage); // Initialise la scène de paramètres
    }

    // Configure la scène des paramètres
    private void setupSettingsScene(Stage stage) {
        // Créer un conteneur pour la scène
        StackPane settingsRoot = new StackPane();
        settingsRoot.setStyle("-fx-background-color: black;");

        // Ajouter le titre de la page de paramètres
        Font customFont = Font.loadFont(getClass().getResource("/Bangers-Regular.ttf").toExternalForm(), 70);
        Text settingsText = new Text("Page de Paramètres");
        settingsText.setFont(customFont);
        settingsText.setFill(Color.WHITE);
        StackPane.setAlignment(settingsText, javafx.geometry.Pos.TOP_CENTER);
        StackPane.setMargin(settingsText, new javafx.geometry.Insets(30, 0, 0, 0));

        // Créer le slider pour le volume
        volumeSlider = new Slider();
        volumeSlider.setMin(0); // Minimum 0 (volume éteint)
        volumeSlider.setMax(1); // Maximum 1 (volume max)
        volumeSlider.setValue(0.5); // Valeur initiale à 50% du volume
        volumeSlider.setBlockIncrement(0.1); // Incréments de 0.1
        volumeSlider.setStyle("-fx-control-inner-background: #333; -fx-base: #333;");
        
        // Ajouter un label pour afficher la valeur du volume
        volumeLabel = new Text("Volume: 50%");
        volumeLabel.setFill(Color.WHITE);
        volumeLabel.setFont(Font.font("Arial", 20));

        // Mettre à jour le label du volume en fonction du slider
        volumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            int volume = (int) (newValue.doubleValue() * 100); // Convertir la valeur en pourcentage
            volumeLabel.setText("Volume: " + volume + "%");
            // Ici, vous pouvez ajouter la logique pour modifier le volume du jeu ou du son
        });

        // Créer un bouton "Retour" pour revenir au menu
        backButton = new Button("Retour");
        backButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 18px;");
        backButton.setOnAction(e -> stage.setScene(stage.getScene())); // Revenir à la scène principale

        // Positionner le slider et le bouton sur l'écran
        StackPane.setAlignment(volumeSlider, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(volumeSlider, new javafx.geometry.Insets(100, 0, 0, 0));
        StackPane.setAlignment(volumeLabel, javafx.geometry.Pos.CENTER);
        StackPane.setMargin(volumeLabel, new javafx.geometry.Insets(50, 0, 0, 0));
        StackPane.setAlignment(backButton, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(backButton, new javafx.geometry.Insets(0, 0, 30, 0));

        // Ajouter les éléments à la scène
        settingsRoot.getChildren().addAll(settingsText, volumeSlider, volumeLabel, backButton);

        // Créer la scène des paramètres
        settingsScene = new Scene(settingsRoot, 1024, 768);
    }

    // Getter pour la scène settings
    public Scene getSettingsScene() {
        return settingsScene;
    }
}
