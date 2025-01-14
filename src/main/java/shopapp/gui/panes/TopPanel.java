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
    private final TextField searchBar;

    public TopPanel(Stage stage) {
      pane = new AnchorPane();

      pane.setPrefHeight(50);
      pane.getStyleClass().add("top-panel");
      AnchorPane.setLeftAnchor(pane, 0.0);
      AnchorPane.setRightAnchor(pane, 0.0);
      AnchorPane.setTopAnchor(pane, 0.0);

      searchBar = new TextField();
      searchBar.setPrefWidth(350);
      searchBar.getStyleClass().addAll("top-panel-text-field", "top-panel-item");
      searchBar.setPromptText("katalog produktów");

      AnchorPane.setTopAnchor(searchBar, 9.0);
      AnchorPane.setRightAnchor(searchBar, 10.0);

      Label userLabel = new Label(MainWindow.getEmployee().getPosition().getName().toUpperCase() + ": " + MainWindow.getEmployee().getFirstName() + " " + MainWindow.getEmployee().getLastName() + " 😊");
      userLabel.getStyleClass().addAll("top-panel-item", "top-panel-user-label");

      AnchorPane.setTopAnchor(userLabel, 9.0);
      AnchorPane.setLeftAnchor(userLabel, 90.0);

      pane.getChildren().addAll(searchBar, userLabel);
    }
}
