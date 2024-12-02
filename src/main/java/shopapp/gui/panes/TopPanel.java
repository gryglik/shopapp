package shopapp.gui.panes;

import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class TopPanel {
    private final AnchorPane pane;
    private final Button menuButton;

    public TopPanel(Stage stage) {
      pane = new AnchorPane();

      // Setup
      pane.setPrefHeight(50);
      pane.getStyleClass().add("top-panel");
      AnchorPane.setLeftAnchor(pane, 0.0);
      AnchorPane.setRightAnchor(pane, 0.0);
      AnchorPane.setTopAnchor(pane, 0.0);

      // Menu button
      menuButton = new Button("☰");
      menuButton.getStyleClass().add("button");

      AnchorPane.setTopAnchor(menuButton, 4.0);
      AnchorPane.setLeftAnchor(menuButton, 5.0);

      pane.getChildren().add(menuButton);
    }

    public AnchorPane getPane() {
      return pane;
    }

    public Button getMenuButton() {
      return menuButton;
    }
}
