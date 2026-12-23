
package hust.soict.computerengineering.painter.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    @FXML
    private RadioButton penRadio;

    @FXML
    private RadioButton eraserRadio;

    @FXML
    private void drawingAreaMouseDragged(MouseEvent event) {

        Circle circle = new Circle(
                event.getX(),
                event.getY(),
                5
        );

        if (eraserRadio.isSelected()) {
            circle.setFill(Color.WHITE);
        } else {
            circle.setFill(Color.BLACK);
        }

        drawingAreaPane.getChildren().add(circle);
    }

    @FXML
    private void clearButtonPressed() {
        drawingAreaPane.getChildren().clear();
    }
}
