// package shopapp.gui.panes;

// import javafx.animation.TranslateTransition;
// import javafx.geometry.Pos;
// import javafx.scene.layout.AnchorPane;
// import javafx.scene.layout.VBox;
// import javafx.util.Duration;
// import javafx.scene.control.Button;
// import javafx.scene.control.Separator;
// import lombok.Getter;

// @Getter
// public class TaskPanel {
//   private final AnchorPane pane;
//   private final Button assignmentsButton;
//   private final Button timeTableButton;
//   private final Button warehouseButton;
//   private final Button manageButton;

//   public TaskPanel() {
//     pane = new AnchorPane();
//     // pane.setPrefWidth(200);
//     AnchorPane.setTopAnchor(pane, 70.0);
//     AnchorPane.setBottomAnchor(pane, 0.0);
//     AnchorPane.setLeftAnchor(pane, 100.0);
//     pane.getStyleClass().add("task-panel");
//     // pane.setTranslateX(-200);

//     // content
//     VBox content = new VBox(7);
//     content.setAlignment(Pos.TOP_LEFT);

//     // content-buttons
//     assignmentsButton = new Button("Nowe Zamówienie");
//     assignmentsButton.getStyleClass().add("side-panel-button");
//     content.getChildren().add(assignmentsButton);

//     Separator separator1 = new Separator();
//     separator1.getStyleClass().add("separator");
//     content.getChildren().add(separator1);


//     timeTableButton = new Button("Sprawdź Status");
//     timeTableButton.getStyleClass().add("side-panel-button");
//     content.getChildren().add(timeTableButton);

//     Separator separator2 = new Separator();
//     separator2.getStyleClass().add("separator");
//     content.getChildren().add(separator2);

//     warehouseButton = new Button("Zarządzaj");
//     warehouseButton.getStyleClass().add("side-panel-button");
//     content.getChildren().add(warehouseButton);

//     Separator separator3 = new Separator();
//     separator3.getStyleClass().add("separator");
//     content.getChildren().add(separator3);

//     manageButton = new Button("Zarządzaj");
//     manageButton.getStyleClass().add("side-panel-button");
//     content.getChildren().add(manageButton);

//     // AnchorPane.setTopAnchor(content, 75.0);
//     // AnchorPane.setBottomAnchor(content, 0.0);
//     // AnchorPane.setLeftAnchor(content, 14.0);
//     // AnchorPane.setRightAnchor(content, 10.0);

//     pane.getChildren().add(content);
//   }
// }

package shopapp.gui.panes;

import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.stage.Stage;
import lombok.Getter;

@Getter
public class TaskPanel {
  private final AnchorPane pane;
  private final Button newOrderButton;
  private final Button checkStateButton;
  private final Button problemButton;
  private final Button manageButton;

  public TaskPanel(Stage stage) {
    pane = new AnchorPane();
    AnchorPane.setTopAnchor(pane, 70.0);
    AnchorPane.setBottomAnchor(pane, 0.0);
    AnchorPane.setLeftAnchor(pane, 100.0);
    AnchorPane.setRightAnchor(pane, 0.0);
    pane.getStyleClass().add("task-panel");

    // content
    VBox content = new VBox(20);
    content.setAlignment(Pos.TOP_LEFT);

    // content-buttons
    newOrderButton = new Button("Nowe Zamówienie");
    newOrderButton.getStyleClass().add("side-panel-button");
    AnchorPane.setTopAnchor(newOrderButton, 10.0);
    content.getChildren().add(newOrderButton);

    // Separator 1
    Separator separator1 = new Separator();
    separator1.getStyleClass().add("separator");
    AnchorPane.setTopAnchor(separator1, 50.0); // Ustaw pozycję względem góry
    AnchorPane.setLeftAnchor(separator1, 0.0);
    AnchorPane.setRightAnchor(separator1, 10.0);
    pane.getChildren().add(separator1);

    checkStateButton = new Button("Sprawdź Status");
    checkStateButton.getStyleClass().add("side-panel-button");
    AnchorPane.setTopAnchor(checkStateButton, 60.0);
    content.getChildren().add(checkStateButton);

    // Separator 2
    Separator separator2 = new Separator();
    separator2.getStyleClass().add("separator");
    AnchorPane.setTopAnchor(separator2, 100.0);
    AnchorPane.setLeftAnchor(separator2, 0.0);
    AnchorPane.setRightAnchor(separator2, 10.0);
    pane.getChildren().add(separator2);

    problemButton = new Button("Zgłoś problem");
    problemButton.getStyleClass().add("side-panel-button");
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
    manageButton.getStyleClass().add("side-panel-button");
    AnchorPane.setTopAnchor(manageButton, 160.0);
    content.getChildren().add(manageButton);

    // Adding buttons to the AnchorPane
    pane.getChildren().addAll(content);
  }
}
