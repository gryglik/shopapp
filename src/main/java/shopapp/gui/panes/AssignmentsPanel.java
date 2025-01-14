package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.stage.Stage;
import lombok.Getter;

@Getter
public class AssignmentsPanel extends WelcomePanel {
  private GridPane gridPane;
  private Button newOrderButton;
  private Button checkStateButton;
  private Button warehouseButton;
  private Button manageButton;
  private Button addItemButton;


  public AssignmentsPanel(Stage stage) {
    super(stage);
    pane.getStyleClass().add("assignments-panel");

    gridPane = new GridPane();
    AnchorPane.setTopAnchor(gridPane, 20.0);
    AnchorPane.setBottomAnchor(gridPane, 0.0);
    AnchorPane.setLeftAnchor(gridPane, 0.0);
    AnchorPane.setRightAnchor(gridPane, 0.0);

    ColumnConstraints col1 = new ColumnConstraints();
    col1.setPercentWidth(30); // Pierwsza kolumna zajmuje 30% szerokości
    ColumnConstraints col2 = new ColumnConstraints();
    col2.setPercentWidth(70);
    col2.setHgrow(Priority.ALWAYS); // Rozciąganie drugiej kolumny
    gridPane.getColumnConstraints().addAll(col1, col2);

    for (int i = 0; i < 5; i++) {
      RowConstraints row = new RowConstraints();
      row.setPercentHeight(10);
      row.setVgrow(Priority.ALWAYS); // Rozciąganie wiersza
      gridPane.getRowConstraints().add(row);
  }

    // VBox content = new VBox(15);
    // content.setAlignment(Pos.TOP_LEFT);
    // content.setPadding(new Insets(15));


    // content-buttons
    VBox newOrderBox = new VBox();
    newOrderButton = new Button("Nowe Zamówienie");
    newOrderButton.getStyleClass().add("assignments-panel-button");
    // content.getChildren().add(newOrderButton);
    Separator separator1 = new Separator();
    separator1.getStyleClass().add("separator");
    newOrderBox.getChildren().addAll(newOrderButton, separator1);


    // checkStateButton
    VBox checkStateBox = new VBox();
    checkStateButton = new Button("Sprawdź Status");
    checkStateButton.getStyleClass().add("assignments-panel-button");
    // content.getChildren().add(checkStateButton);
    Separator separator2 = new Separator();
    separator2.getStyleClass().add("separator");
    checkStateBox.getChildren().addAll(checkStateButton, separator2);

    // warehouseButton
    VBox warehouseBox = new VBox();
    warehouseButton = new Button("Magazyn");
    warehouseButton.getStyleClass().add("assignments-panel-button");
    // content.getChildren().add(warehouseButton);
    Separator separator3 = new Separator();
    separator3.getStyleClass().add("separator");
    warehouseBox.getChildren().addAll(warehouseButton, separator3);

    // manageButton
    VBox manageBox = new VBox();
    manageButton = new Button("Zarządzaj");
    manageButton.getStyleClass().add("assignments-panel-button");
    // content.getChildren().add(manageButton);
    Separator separator4 = new Separator();
    separator4.getStyleClass().add("separator");
    manageBox.getChildren().addAll(manageButton, separator4);

    // addItemButton
    VBox addItemBox = new VBox();
    addItemButton = new Button("Dodaj do magazynu");
    addItemButton.getStyleClass().add("assignments-panel-button");
    Separator separator5 = new Separator();
    separator5.getStyleClass().add("separator");
    addItemBox.getChildren().addAll(addItemButton, separator5);


    gridPane.add(newOrderBox, 0, 0);
    gridPane.add(checkStateBox, 0, 1);
    gridPane.add(warehouseBox, 0, 2);
    gridPane.add(manageBox, 0, 3);
    gridPane.add(addItemBox, 0, 4);

    pane.getChildren().add(gridPane);
  }
}
