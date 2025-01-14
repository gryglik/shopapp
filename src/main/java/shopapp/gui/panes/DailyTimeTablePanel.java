package shopapp.gui.panes;

import java.time.LocalDate;
import java.util.List;


import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import shopapp.service.AssignedTaskService;
import shopapp.service.EmployeeService;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import shopapp.gui.panes.DailySchedue;;

@Getter
public class DailyTimeTablePanel extends TimeTablePanel {
    // private TableView<AssignedTask> table = new TableView<>();
    // private TableView<AssignedTask> table;
    private DailySchedue dailySchedue;
    // private LocalDate today = LocalDate.now();

  public DailyTimeTablePanel(Stage stage, Employee emp) {
    super(stage, emp);
      dailySchedue = new DailySchedue(today, emp);
      // table = dailySchedue.table;
        pane.getStyleClass().add("daily-work-schedue-panel");

        titleLabel.setText("Grafik dzienny");
        today = LocalDate.now();
        dateLabel.setText(today.toString());
        dailySchedue.table.setPlaceholder(new Label("Brak grafiku na ten dzień"));

        nextDateButton.setOnAction(event -> {
            today = today.plusDays(1);
            dailySchedue.loadProperDayToTable(today, employee);
            dailySchedue.table.getColumns().forEach(column -> dailySchedue.configureColumnStyle((TableColumn<AssignedTask, String>) column));
            dateLabel.setText(today.toString());
        });

        prevDateButton.setOnAction(event -> {
            today = today.minusDays(1);
            dailySchedue.loadProperDayToTable(today, employee);
            dailySchedue.table.getColumns().forEach(column -> dailySchedue.configureColumnStyle((TableColumn<AssignedTask, String>) column));
            dateLabel.setText(today.toString());
        });

    // dailySchedue.configureTable();
    AnchorPane.setTopAnchor(dailySchedue.table, 150.0);
    AnchorPane.setLeftAnchor(dailySchedue.table, 10.0);
    AnchorPane.setRightAnchor(dailySchedue.table, 10.0);

    pane.getChildren().addAll(dailySchedue.table);
  }

  // private void configureTable() {
  //   createColumns();

  //   //Wyłączenie edytowania tabeli i ustawnieni jej rozmiaru
  //   table.setEditable(false);
  //   table.setSelectionModel(null);
  //   table.setContextMenu(null);
  //   table.setPrefHeight(70);
  //   table.setFixedCellSize(40);

  //   loadProperDayToTable(today, employee);
  // }
    // private void loadProperDayToTable(LocalDate date, Employee employee){
    //   try{
    //     // String todayDate = date.toString();
    //     AssignedTaskService assignedTaskService = new AssignedTaskService();
    //     List<AssignedTask> assignedTask = assignedTaskService.getAssignedTasksByEmployeeAndDate(employee, date);
    //     ObservableList<AssignedTask> filteredList = FXCollections.observableArrayList(assignedTask);
    //     table.setItems(filteredList);

    //   } catch (Exception e) {
    //     System.out.println("Błąd przy ładowaniu grafiku: " + e.getMessage());
    //     e.printStackTrace();
    //   }
    // }


    // private void createColumns(){

    //     for (int i = 6; i <= 22; i++) {
    //         String hour = String.valueOf(i);
    //         Integer currentHour = i;
    //         TableColumn<AssignedTask, String> hourCol = new TableColumn<>(hour);

    //         // Ustawienie fabryki wartości dla komórki
    //         hourCol.setCellValueFactory(cellData -> {
    //           ObservableList<AssignedTask> tasks = table.getItems();

    //           // Iteracja po wszystkich zadaniach w tabeli
    //           for (AssignedTask task : tasks) {
    //               if (currentHour >= task.getStartHour() &&
    //               currentHour < task.getStartHour() + task.getHours()) {
    //                   return new SimpleStringProperty(task.getTask().getName());
    //               }
    //           }
    //           return new SimpleStringProperty(""); // Jeśli brak zadania dla tej godziny
    //         });

    //         configureColumnStyle(hourCol);
    //         table.getColumns().add(hourCol);
    //     }

    //     table.widthProperty().addListener((observable, oldValue, newValue) -> {
    //         double tableWidth = newValue.doubleValue() - 18.0;
    //         int columnCount = table.getColumns().size();
    //         double columnWidth = tableWidth / columnCount;
    //         table.getColumns().forEach(column -> {
    //           column.setPrefWidth(columnWidth);
    //           column.setResizable(false);
    //         }
    //         );
    //     });

    //     // Wyłaczenie edytowania kolumn
    //     table.getColumns().forEach(col -> col.setReorderable(false));
    //     table.getColumns().forEach(col -> col.setSortable(false));
    // }

    // private void configureColumnStyle(TableColumn<AssignedTask, String> column) {
    //     column.setCellFactory(col -> new TableCell<AssignedTask, String>() {
    //         @Override
    //         protected void updateItem(String item, boolean empty) {
    //             super.updateItem(item, empty);

    //             if (empty || item == null || item.isEmpty()) {
    //                 setText(null);
    //                 setStyle("");
    //             } else {
    //                 setText(item);
    //                 setStyle("-fx-font-weight: bold; -fx-alignment: center;");

    //                 String cssClass;
    //                 switch (item) {
    //                     case "A":
    //                         cssClass = "taskA";
    //                         break;
    //                     case "B":
    //                         cssClass = "taskB";
    //                         break;
    //                     case "C":
    //                         cssClass = "taskC";
    //                         break;
    //                     default:
    //                         cssClass = "defaultTask";
    //                         break;
    //                 }
    //                 getStyleClass().add(cssClass);
    //             }
    //         }
    //     });
    // }
}
