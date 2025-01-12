package shopapp.gui.panes;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import lombok.Getter;

import java.time.LocalDate;
import java.time.Month;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import shopapp.model.Task;
import shopapp.repository.PublicVariables;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;

@Getter
public class MonthlyScheduePanel extends TimeTablePanel {
    private final TableView<Task> table = new TableView<>();
    // private String today = "styczeń";
    private LocalDate currentDate = LocalDate.now();
    private GridPane calendarGrid = new GridPane();
    private DatePicker monthPicker = new DatePicker();
    private Label monthLabel = new Label();


    public MonthlyScheduePanel(Stage stage, String date) {
        super(stage, date);

        pane.getStyleClass().add("daily-work-schedue-panel");

        // Label z tytułem
        titleLabel.setText("Grafik miesięczny");

        // LocalDate currentDate = LocalDate.now();  // Start with the current date
        // GridPane calendarGrid = new GridPane();
        // DatePicker monthPicker = new DatePicker();
        // Label monthLabel = new Label();

        // Ustawienie DatePicker
        monthPicker.setValue(currentDate);
        monthPicker.setPromptText("Wybierz miesiąc");

        monthPicker.valueProperty().addListener((observable, oldValue, newValue) -> {
            currentDate = newValue.withDayOfMonth(1);
            loadCalendarForMonth(currentDate);
        });

        // Layout: dodanie picker-a i kalendarza
        pane.getChildren().add(monthPicker);
        AnchorPane.setTopAnchor(monthPicker, 10.0);
        AnchorPane.setLeftAnchor(monthPicker, 10.0);
        AnchorPane.setRightAnchor(monthPicker, 10.0);

        // Label do wyświetlania nazwy miesiąca
        pane.getChildren().add(monthLabel);
        AnchorPane.setTopAnchor(monthLabel, 50.0);
        AnchorPane.setLeftAnchor(monthLabel, 10.0);
        monthLabel.setText(currentDate.getMonth().toString() + " " + currentDate.getYear());

        // Kalendarz
        pane.getChildren().add(calendarGrid);
        AnchorPane.setTopAnchor(calendarGrid, 150.0);
        AnchorPane.setLeftAnchor(calendarGrid, 10.0);
        AnchorPane.setRightAnchor(calendarGrid, 10.0);


        // Załaduj kalendarz dla bieżącego miesiąca
        loadCalendarForMonth(currentDate);
    }

    private void loadCalendarForMonth(LocalDate date) {
        calendarGrid.getChildren().clear(); // Czyszczenie poprzedniego miesiąca

        Month month = date.getMonth();
        int year = date.getYear();
        int daysInMonth = month.length(date.isLeapYear());
        LocalDate firstDayOfMonth = date.withDayOfMonth(1);

        // Ustawienie tytułów dni tygodnia
        String[] weekdays = {"Pon", "Wt", "Śr", "Czw", "Pt", "Sb", "Nd"};
        for (int i = 0; i < 7; i++) {
            Label weekdayLabel = new Label(weekdays[i]);
            calendarGrid.add(weekdayLabel, i, 0);
        }

        // Ustawienie dni miesiąca w odpowiednich komórkach
        int row = 1;
        int col = firstDayOfMonth.getDayOfWeek().getValue() % 7;  // Pierwszy dzień miesiąca
        for (int day = 1; day <= daysInMonth; day++) {
            // Button dayButton = new Button(String.valueOf(day));
            // dayButton.setStyle("-fx-pref-width: 40px; -fx-pref-height: 40px;");
            // dayButton.setOnAction(event -> handleDayClick(day));


            // calendarGrid.addAll(col, row);
            Label dayLabel = new Label(String.valueOf(day));
            calendarGrid.add(dayLabel, col, row);

            col++;
            if (col == 7) {  // Przechodzimy do następnego wiersza
                col = 0;
                row++;
            }
        }

        // Aktualizacja labelki z miesiącem
        monthLabel.setText(month.toString() + " " + year);
    }
}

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