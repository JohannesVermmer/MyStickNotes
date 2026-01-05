package UI;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.scene.shape.Rectangle;


public abstract class BaseWindowController {

    protected Stage stage;

    public void genericStyleWindow(Stage stage, Parent root) {
        this.stage = stage;

        //Remove todas as decorações do sistema
        stage.initStyle(StageStyle.UNDECORATED);
        stage.initStyle(StageStyle.TRANSPARENT);

        // Cena transparente
        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);
        stage.setScene(scene);

        // Cantos arredondados
        Rectangle clip = new Rectangle();
        clip.setArcWidth(20);
        clip.setArcHeight(20);

        clip.widthProperty().bind(root.layoutBoundsProperty().map(b -> b.getWidth()));
        clip.heightProperty().bind(root.layoutBoundsProperty().map(b -> b.getHeight()));

        root.setClip(clip);
    }

    protected void habilitarDrag(Parent dragArea) {
        final double[] offsetX = new double[1];
        final double[] offsetY = new double[1];

        dragArea.setOnMousePressed(e -> {
            offsetX[0] = e.getSceneX();
            offsetY[0] = e.getSceneY();
        });

        dragArea.setOnMouseDragged(e -> {
            stage.setX(e.getScreenX() - offsetX[0]);
            stage.setY(e.getScreenY() - offsetY[0]);
        });
    }


    public void close() {
        stage.close();
    }
}
