package shopapp.gui.panes;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import shopapp.model.Task;
import shopapp.repository.PublicVariables;
import javafx.scene.control.TableCell;

@Getter
public class MonthlyScheduePanel extends TimeTablePanel {
    private final TableView<Task> table = new TableView<>();
    // private String today = "styczeń";

    public MonthlyScheduePanel(Stage stage, String date) {
        super(stage, date);

        pane.getStyleClass().add("daily-work-schedue-panel");

        // Label z tytułem
        titleLabel.setText("Grafik miesięczny");
    //     // changeTimeTableButton.setText("Grafik dzienny");

    //     // nextDateButton.setOnAction(event -> {
    //     //     // do zmiany po połączeniu z bd
    //     //     today = "luty";
    //     //     loadProperDayToTable(today);
    //     //     table.getColumns().forEach(column -> configureColumnStyle((TableColumn<Task, String>) column));
    //     //     dateLabel.setText(this.today);
    //     // });

    //     // prevDateButton.setOnAction(event -> {
    //     //     // Zmień datę na "11-12-2024"
    //     //     today = "styczeń";
    //     //     loadProperDayToTable(today);
    //     //     table.getColumns().forEach(column -> configureColumnStyle((TableColumn<Task, String>) column));
    //     //     dateLabel.setText(this.today);
    //     //     // updateColumns();
    //     // });


    //     configureTable();
    //     AnchorPane.setTopAnchor(table, 150.0);
    //     AnchorPane.setLeftAnchor(table, 10.0);
    //     AnchorPane.setRightAnchor(table, 10.0);

    //     pane.getChildren().addAll(table);
    // }

    // private void configureTable() {
    //     createColumns();

    //     //Wyłączenie edytowania tabeli i ustawnieni jej rozmiaru
    //     table.setEditable(false);
    //     table.setSelectionModel(null);
    //     table.setContextMenu(null);
    //     table.setPrefHeight(70);
    //     table.setFixedCellSize(40);

    //     loadProperDayToTable(today);
    //     System.out.println("MONTHLY ZROBIONE");
    // }

    // private void loadProperDayToTable(String date){
    //     ObservableList<Task> filteredList = FXCollections.observableArrayList();
    //     for (Task task : PublicVariables.hoursTasksList) {
    //         if (task.getDate().equals(date)) {
    //             filteredList.add(task);
    //         }
    //     }
    //     table.setItems(filteredList);
    // }


    // private void createColumns(){

    //     for (int i = 6; i <= 22; i++) {
    //         String hour = String.valueOf(i);
    //         TableColumn<Task, String> hourCol = new TableColumn<>(hour);
    //         hourCol.setCellValueFactory(new PropertyValueFactory<>("hour" + hour));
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

    // private void configureColumnStyle(TableColumn<Task, String> column) {
    //     column.setCellFactory(col -> new TableCell<Task, String>() {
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
}
