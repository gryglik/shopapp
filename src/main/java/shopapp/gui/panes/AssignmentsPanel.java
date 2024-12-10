package shopapp.gui.panes;

import javafx.geometry.Pos;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.stage.Stage;
import lombok.Getter;

@Getter
public class AssignmentsPanel extends WelcomePanel {
  private final AnchorPane pane;
  private final Button newOrderButton;
  private final Button checkStateButton;
  private final Button problemButton;
  private final Button manageButton;
  private final Button addItemButton;

  public AssignmentsPanel(Stage stage) {
    super(stage);
    pane = new AnchorPane();
    pane.getStyleClass().add("assignments-panel");
    AnchorPane.setTopAnchor(pane, 50.0);
    AnchorPane.setBottomAnchor(pane, 0.0);
    AnchorPane.setLeftAnchor(pane, 80.0);
    AnchorPane.setRightAnchor(pane, 0.0);

    VBox content = new VBox(20);
    content.setAlignment(Pos.TOP_LEFT);

    // content-buttons
    newOrderButton = new Button("Nowe Zamówienie");
    newOrderButton.getStyleClass().add("assignments-panel-button");
    AnchorPane.setTopAnchor(newOrderButton, 10.0);
    content.getChildren().add(newOrderButton);

    // Separator 1
    Separator separator1 = new Separator();
    separator1.getStyleClass().add("separator");
    AnchorPane.setTopAnchor(separator1, 50.0);
    AnchorPane.setLeftAnchor(separator1, 0.0);
    AnchorPane.setRightAnchor(separator1, 10.0);
    pane.getChildren().add(separator1);

    // checkStateButton
    checkStateButton = new Button("Sprawdź Status");
    checkStateButton.getStyleClass().add("assignments-panel-button");
    AnchorPane.setTopAnchor(checkStateButton, 60.0);
    content.getChildren().add(checkStateButton);

    // Separator 2
    Separator separator2 = new Separator();
    separator2.getStyleClass().add("separator");
    AnchorPane.setTopAnchor(separator2, 100.0);
    AnchorPane.setLeftAnchor(separator2, 0.0);
    AnchorPane.setRightAnchor(separator2, 10.0);
    pane.getChildren().add(separator2);

    // problemButton
    problemButton = new Button("Zgłoś problem");
    problemButton.getStyleClass().add("assignments-panel-button");
    AnchorPane.setTopAnchor(problemButton, 110.0);
    content.getChildren().add(problemButton);

    // Separator 3
    Separator separator3 = new Separator();
    separator3.getStyleClass().add("separator");
    AnchorPane.setTopAnchor(separator3, 150.0);
    AnchorPane.setLeftAnchor(separator3, 0.0);
    AnchorPane.setRightAnchor(separator3, 10.0);
    pane.getChildren().add(separator3);

    manageButton = new Button("Zarządzaj");
    manageButton.getStyleClass().add("assignments-panel-button");
    AnchorPane.setTopAnchor(manageButton, 160.0);
    content.getChildren().add(manageButton);

    Separator separator4 = new Separator();
    separator4.getStyleClass().add("separator");
    AnchorPane.setTopAnchor(separator4, 200.0);
    AnchorPane.setLeftAnchor(separator4, 0.0);
    AnchorPane.setRightAnchor(separator4, 10.0);
    pane.getChildren().add(separator4);

    addItemButton = new Button("Dodaj do magazynu");
    addItemButton.getStyleClass().add("assignments-panel-button");
    AnchorPane.setTopAnchor(addItemButton, 210.0);
    content.getChildren().add(addItemButton);

    pane.getChildren().addAll(content);
  }
}
