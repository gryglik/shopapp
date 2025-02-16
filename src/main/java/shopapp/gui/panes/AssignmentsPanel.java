package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;

@Getter
public class AssignmentsPanel extends WelcomePanel {
  private final Button addTaskButton;
  private final Button newOrderButton;
  private final Button checkStateButton;
  private final Button warehouseButton;
  private final Button manageButton;
  private final Button addItemButton;
  private final BasicCalendar calendar;


  public AssignmentsPanel(Stage stage, Employee employee) {
    super(stage);
    pane.getStyleClass().add("assignments-panel");

    // Buttons
    manageButton = new Button("Zarządzaj");
    manageButton.getStyleClass().add("assignments-panel-button");

    addTaskButton = new Button("Dodaj zadanie");
    addTaskButton.getStyleClass().add("assignments-panel-button");

    newOrderButton = new Button("Nowe zamówienie");
    newOrderButton.getStyleClass().add("assignments-panel-button");

    checkStateButton = new Button("Sprawdź status");
    checkStateButton.getStyleClass().add("assignments-panel-button");

    warehouseButton = new Button("Magazyn");
    warehouseButton.getStyleClass().add("assignments-panel-button");

    addItemButton = new Button("Dodaj do magazynu");
    addItemButton.getStyleClass().add("assignments-panel-button");

    VBox buttonBox = new VBox();
    buttonBox.getStyleClass().add("vbox");

    Separator separator = new Separator();
    Separator separator2 = new Separator();
    Separator separator3 = new Separator();
    Separator separator4 = new Separator();
    Separator separator5 = new Separator();

    String positionName = employee.getPosition().getName();

    switch (positionName) {
      case "Menadzer" ->
          buttonBox.getChildren().addAll(manageButton, separator, addTaskButton, separator2, newOrderButton,
              separator3, checkStateButton, separator4, warehouseButton, separator5, addItemButton);
      case ("Sprzedawca") -> buttonBox.getChildren().addAll(newOrderButton, separator, checkStateButton);
      case ("Magazynier") -> buttonBox.getChildren().addAll(warehouseButton, separator, addItemButton);
      default -> buttonBox.getChildren().addAll(newOrderButton, separator, manageButton, separator2, addTaskButton);
    }

    VBox calendarBox = new VBox();
    calendarBox.getStyleClass().add("vbox");
    calendar = new BasicCalendar();
    VBox innerCalendarBox = new VBox();
    Label calendarLabel = new Label(calendar.getMonthAndYearText());
    innerCalendarBox.getChildren().add(calendar.calendarGrid);
    innerCalendarBox.setPadding(new Insets(20));
    calendarBox.setAlignment(Pos.TOP_CENTER);
    calendarBox.getChildren().addAll(calendarLabel, innerCalendarBox);

    Region spacer = new Region();
    HBox.setHgrow(calendarBox, Priority.ALWAYS);
    HBox.setHgrow(spacer, Priority.ALWAYS);

    HBox dual = new HBox();
    AnchorPane.setTopAnchor(dual, 0.0);
    AnchorPane.setBottomAnchor(dual, 0.0);
    AnchorPane.setLeftAnchor(dual, 0.0);
    AnchorPane.setRightAnchor(dual, 0.0);
    dual.getChildren().addAll(buttonBox, spacer, calendarBox);

    pane.getChildren().add(dual);
  }
}