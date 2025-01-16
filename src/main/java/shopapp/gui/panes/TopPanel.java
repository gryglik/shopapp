package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.gui.MainWindow;

@Getter
public class TopPanel {
  private final AnchorPane pane;
  private final TextField searchBar;

  public TopPanel(Stage stage) {
    pane = new AnchorPane();

    pane.setPrefHeight(60);
    pane.getStyleClass().add("top-panel");
    AnchorPane.setLeftAnchor(pane, 80.0);
    AnchorPane.setRightAnchor(pane, 0.0);
    AnchorPane.setTopAnchor(pane, 0.0);

    HBox hbox = new HBox();
    AnchorPane.setTopAnchor(hbox, 0.0);
    AnchorPane.setBottomAnchor(hbox, 0.0);
    AnchorPane.setLeftAnchor(hbox, 0.0);
    AnchorPane.setRightAnchor(hbox, 0.0);

    searchBar = new TextField();
    searchBar.getStyleClass().addAll("top-panel-text-field", "top-panel-item");
    searchBar.setPromptText("Wyszukaj produkt");

    Label userLabel = new Label(MainWindow.getEmployee().getFirstName() + " " + MainWindow.getEmployee().getLastName() + " 😊");
    userLabel.getStyleClass().addAll("top-panel-item", "top-panel-label");

    String positionName = MainWindow.getEmployee().getPosition().getName();
    Label positionLabel = new Label(positionName);
    switch (positionName) {
      case "Menadzer" ->
          positionLabel.setStyle("-fx-background-color: #edc9d6;");
      case ("Sprzedawca") -> positionLabel.setStyle("-fx-background-color: #c4e1cb;");
      case ("Magazynier") -> positionLabel.setStyle("-fx-background-color: #dfd2ef;");
      default -> positionLabel.setStyle("-fx-background-color: #e4d1c6;");
    }
    positionLabel.getStyleClass().add("top-panel-label");

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    hbox.getChildren().addAll(userLabel, positionLabel, spacer, searchBar);
    hbox.getStyleClass().add("top-panel-vbox");
    pane.getChildren().addAll(hbox);
  }
}
