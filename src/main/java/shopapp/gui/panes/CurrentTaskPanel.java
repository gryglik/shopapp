package shopapp.gui.panes;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;

@Getter
public class CurrentTaskPanel {
    private final AnchorPane pane;
    // private final Button menuButton;
    // private final TextField textField;

    public CurrentTaskPanel(Stage stage) {
      pane = new AnchorPane();

      // Setup
      pane.setPrefHeight(100);
      pane.getStyleClass().add("current-task-panel");
      AnchorPane.setLeftAnchor(pane, 0.0);
      AnchorPane.setRightAnchor(pane, 0.0);
      AnchorPane.setTopAnchor(pane, 60.0);

      // Menu button
    //   menuButton = new Button("☰");
    //   menuButton.getStyleClass().add("button");

    //   AnchorPane.setTopAnchor(menuButton, 4.0);
    //   AnchorPane.setRightAnchor(menuButton, 5.0);

      // text-field
    //   textField = new TextField();
    //   textField.setPrefWidth(350);
    //   textField.getStyleClass().addAll("top-panel-text-field", "top-panel-item");
    //   textField.setPromptText("katalog produktów");

    //   AnchorPane.setTopAnchor(textField, 9.0);
    //   AnchorPane.setRightAnchor(textField, 50.0);

      // user-label
      Label currentTaskLabel = new Label("Home");
      currentTaskLabel.getStyleClass().addAll( "current-task-panel-text-field");

      AnchorPane.setTopAnchor(currentTaskLabel, 9.0);
      AnchorPane.setLeftAnchor(currentTaskLabel, 90.0);

      Separator separator = new Separator();
      separator.getStyleClass().add("separator");
      AnchorPane.setTopAnchor(separator, 30.0); // Ustawienie separatora poniżej label
      AnchorPane.setLeftAnchor(separator, 0.0);
      AnchorPane.setRightAnchor(separator, 0.0); // Separator rozciąga się na całą szerokość
    //   content.getChildren().add(separator1);

      pane.getChildren().addAll(currentTaskLabel, separator);
    }
}

