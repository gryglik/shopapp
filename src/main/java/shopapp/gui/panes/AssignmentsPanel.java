package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;

@Getter
public class AssignmentsPanel extends WelcomePanel {
  // TODO: make attributes final
  private GridPane gridPane;
  private Button addTaskButton;
  private Button newOrderButton;
  private Button checkStateButton;
  private Button warehouseButton;
  private Button manageButton;
  private Button addItemButton;
  // private MonthlyCalendar calendar;
  private BasicCalendar calendar;


  public AssignmentsPanel(Stage stage, Employee employee) {
    super(stage);
    pane.getStyleClass().add("assignments-panel");

    gridPane = new GridPane();
    gridPane.setHgap(10); // Odstęp między kolumnami
    gridPane.setVgap(10);
    AnchorPane.setTopAnchor(gridPane, 20.0);
    AnchorPane.setBottomAnchor(gridPane, 0.0);
    AnchorPane.setLeftAnchor(gridPane, 0.0);
    AnchorPane.setRightAnchor(gridPane, 20.0);

    ColumnConstraints col1 = new ColumnConstraints();
    col1.setPercentWidth(40);
    col1.setHgrow(Priority.ALWAYS);
    ColumnConstraints col2 = new ColumnConstraints();
    col2.setPercentWidth(15);
    ColumnConstraints col3 = new ColumnConstraints();
    col3.setPercentWidth(45);
    gridPane.getColumnConstraints().addAll(col1, col2, col3);

    for (int i = 0; i < 5; i++) {
      RowConstraints row = new RowConstraints();
      row.setPercentHeight(10);
      row.setVgrow(Priority.ALWAYS); // Rozciąganie wiersza
      gridPane.getRowConstraints().add(row);
  }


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

    // addTaskButton
    VBox addTaskBox = new VBox();
    addTaskButton = new Button("Dodaj zadanie");
    addTaskButton.getStyleClass().add("assignments-panel-button");
    Separator separator6 = new Separator();
    separator6.getStyleClass().add("separator");
    addTaskBox.getChildren().addAll(addTaskButton, separator6);

    VBox calendarBox = new VBox();
    // calendar = new MonthlyCalendar(employee);
    calendar = new BasicCalendar();
    VBox innerCalendarBox = new VBox();
    Label calendarLabel = new Label(calendar.getMonthAndYearText());
    innerCalendarBox.getChildren().add(calendar.calendarGrid);
    innerCalendarBox.setPadding(new Insets(20));
    calendarBox.setSpacing(10);  // Odstęp między Label a kalendarzem
    calendarBox.setAlignment(Pos.TOP_CENTER);
    calendarBox.getChildren().addAll(calendarLabel, innerCalendarBox);


    gridPane.add(newOrderBox, 0, 0);
    gridPane.add(checkStateBox, 0, 1);
    gridPane.add(warehouseBox, 0, 2);
    gridPane.add(addItemBox, 0, 3);
    gridPane.add(manageBox, 0, 4);
    gridPane.add(addTaskBox, 0, 5);
    // gridPane.add(calendarLabel, 2, 0);

    gridPane.add(calendarBox, 2, 2);
    // gridPane.setRowSpan(calendarBox, 2);
    // gridPane.add(calendar.calendarGrid, 2, 2);
    // GridPane.setHalignment(calendar.calendarGrid, HPos.CENTER);

    pane.getChildren().add(gridPane);
  }
}

// @Getter
// public class AssignmentsPanel extends WelcomePanel {
//   private final Button newOrderButton;
//   private final Button checkStateButton;
//   private final Button warehouseButton;
//   private final Button manageButton;
//   private final Button addItemButton;

//   public AssignmentsPanel(Stage stage, Employee employee) {
//     super(stage);
//     pane.getStyleClass().add("assignments-panel");

//     HBox horizontal = new HBox();
//     VBox content = new VBox(15);
//     VBox content2 = new VBox(15);
//     content.setAlignment(Pos.TOP_LEFT);
//     content.setPadding(new Insets(15));

//         // content-buttons
//     VBox newOrderBox = new VBox();
//     newOrderButton = new Button("Nowe Zamówienie");
//     newOrderButton.getStyleClass().add("assignments-panel-button");
//     // content.getChildren().add(newOrderButton);
//     Separator separator1 = new Separator();
//     separator1.getStyleClass().add("separator");
//     newOrderBox.getChildren().addAll(newOrderButton, separator1);


//     // checkStateButton
//     VBox checkStateBox = new VBox();
//     checkStateButton = new Button("Sprawdź Status");
//     checkStateButton.getStyleClass().add("assignments-panel-button");
//     // content.getChildren().add(checkStateButton);
//     Separator separator2 = new Separator();
//     separator2.getStyleClass().add("separator");
//     checkStateBox.getChildren().addAll(checkStateButton, separator2);

//     // warehouseButton
//     VBox warehouseBox = new VBox();
//     warehouseButton = new Button("Magazyn");
//     warehouseButton.getStyleClass().add("assignments-panel-button");
//     // content.getChildren().add(warehouseButton);
//     Separator separator3 = new Separator();
//     separator3.getStyleClass().add("separator");
//     warehouseBox.getChildren().addAll(warehouseButton, separator3);

//     // manageButton
//     VBox manageBox = new VBox();
//     manageButton = new Button("Zarządzaj");
//     manageButton.getStyleClass().add("assignments-panel-button");
//     // content.getChildren().add(manageButton);
//     Separator separator4 = new Separator();
//     separator4.getStyleClass().add("separator");
//     manageBox.getChildren().addAll(manageButton, separator4);

//     // addItemButton
//     VBox addItemBox = new VBox();
//     addItemButton = new Button("Dodaj do magazynu");
//     addItemButton.getStyleClass().add("assignments-panel-button");
//     Separator separator5 = new Separator();
//     separator5.getStyleClass().add("separator");
//     addItemBox.getChildren().addAll(addItemButton, separator5);



//     VBox calendarBox = new VBox();
//     MonthlyCalendar calendar = new MonthlyCalendar(employee);
//     VBox innerCalendarBox = new VBox();
//     Label calendarLabel = new Label(calendar.getMonthAndYearText());
//     innerCalendarBox.getChildren().add(calendar.calendarGrid);
//     innerCalendarBox.setPadding(new Insets(20));
//     calendarBox.setSpacing(10);  // Odstęp między Label a kalendarzem
//     calendarBox.setAlignment(Pos.TOP_CENTER);
//     calendarBox.getChildren().addAll(calendarLabel, innerCalendarBox);

//     content.getChildren().addAll(newOrderBox, checkStateBox, warehouseBox, manageBox, addItemBox);
//     content2.getChildren().add(calendarBox);
//     horizontal.getChildren().addAll(content, content2);
//     HBox.setHgrow(content, Priority.ALWAYS);

//     pane.getChildren().add(horizontal);
//   }
// }
