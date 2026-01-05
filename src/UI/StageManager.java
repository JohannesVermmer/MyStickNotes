package UI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class StageManager {
    private static Stage stage;

    public static void setStage(Stage primaryStage) {
        stage = primaryStage;
    }

    public static void trocaCena(String fxmlView) throws IOException {
        Parent root = FXMLLoader.load(
                StageManager.class.getResource(fxmlView)
        );
        stage.setScene(new Scene(root));

    }
}
