package shopapp.gui.panes;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.gui.MainWindow;

@Getter
public class TopPanel {
    private final AnchorPane pane;
    private final TextField textField;

    public TopPanel(Stage stage) {
      pane = new AnchorPane();

      // Setup
      pane.setPrefHeight(50);
      pane.getStyleClass().add("top-panel");
      AnchorPane.setLeftAnchor(pane, 0.0);
      AnchorPane.setRightAnchor(pane, 0.0);
      AnchorPane.setTopAnchor(pane, 0.0);

      // text-field
      textField = new TextField();
      textField.setPrefWidth(350);
      textField.getStyleClass().addAll("top-panel-text-field", "top-panel-item");
      textField.setPromptText("katalog produktów");
      //to_do when searching - panel with results showed

      AnchorPane.setTopAnchor(textField, 9.0);
      AnchorPane.setRightAnchor(textField, 10.0);

      // user-label
      Label userLabel = new Label(MainWindow.getEmployee().getFirstName() + " " + MainWindow.getEmployee().getLastName() + " 😊");
      userLabel.getStyleClass().addAll("top-panel-item", "top-panel-user-label");

      AnchorPane.setTopAnchor(userLabel, 9.0);
      AnchorPane.setLeftAnchor(userLabel, 90.0);

      pane.getChildren().addAll(textField, userLabel);
    }
}
