package shopapp.gui.panes;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Stage;
import lombok.Getter;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import shopapp.model.Task;
import shopapp.repository.PublicVariables;
import shopapp.service.AssignedTaskService;
import shopapp.service.EmployeeService;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;

@Getter
public class MonthlyScheduePanel extends TimeTablePanel {
    private final TableView<Task> table = new TableView<>();
    // private String today = "styczeń";
    // private LocalDate currentDate = LocalDate.now();
    private GridPane calendarGrid = new GridPane();
    private DatePicker monthPicker = new DatePicker();
    private Label monthLabel = new Label();


    public MonthlyScheduePanel(Stage stage, String date) {
        super(stage, date);

        pane.getStyleClass().add("daily-work-schedue-panel");
        titleLabel.setText("Grafik miesięczny");
        dateLabel.setText(this.today.getMonth().toString() + this.today.getYear());

        EmployeeService employeeService = new EmployeeService();
        Integer empployeeId = 1;
        employee = employeeService.getEmployeeByID(empployeeId);

        nextDateButton.setOnAction(event -> {
            today = today.plusMonths(1);
            loadCalendarForMonth(today, employee);
            // table.getColumns().forEach(column -> configureColumnStyle((TableColumn<AssignedTask, String>) column));
            dateLabel.setText(this.today.getMonth().toString() + this.today.getYear());
        });

        prevDateButton.setOnAction(event -> {
            today = today.minusMonths(1);
            loadCalendarForMonth(today, employee);
            // table.getColumns().forEach(column -> configureColumnStyle((TableColumn<AssignedTask, String>) column));
            dateLabel.setText(this.today.getMonth().toString() + this.today.getYear());
        });

        // Kalendarz
        loadCalendarForMonth(today, employee);
        AnchorPane.setTopAnchor(calendarGrid, 150.0);
        AnchorPane.setLeftAnchor(calendarGrid, 10.0);
        AnchorPane.setRightAnchor(calendarGrid, 10.0);
        AnchorPane.setBottomAnchor(calendarGrid, 10.0);
        pane.getChildren().add(calendarGrid);
    }

    private void loadCalendarForMonth(LocalDate date, Employee employee) {
    // Czyszczenie poprzedniego kalendarza
    calendarGrid.getChildren().clear();
    calendarGrid.getColumnConstraints().clear();
    calendarGrid.getRowConstraints().clear();

    // Dodanie kolumn z równomiernym rozłożeniem przestrzeni
    for (int i = 0; i < 7; i++) {
        ColumnConstraints column = new ColumnConstraints();
        column.setPercentWidth(100.0 / 7); // Każda kolumna zajmuje 1/7 szerokości
        column.setHgrow(Priority.ALWAYS); // Rozciąganie w poziomies
        calendarGrid.getColumnConstraints().add(column);
    }

    // Dodanie wiersza dla dni tygodnia
    RowConstraints headerRow = new RowConstraints();
    headerRow.setPercentHeight(10); // Nagłówki zajmują 10% wysokości
    headerRow.setVgrow(Priority.ALWAYS); // Rozciąganie w pionie
    calendarGrid.getRowConstraints().add(headerRow);

    // Dodanie wierszy dla dni miesiąca
    for (int i = 0; i < 6; i++) { // Maksymalnie 6 wierszy (dla 42 dni)
        RowConstraints row = new RowConstraints();
        row.setPercentHeight(90.0 / 6); // Pozostałe 90% wysokości dzielone na 6 wierszy
        row.setVgrow(Priority.ALWAYS); // Rozciąganie w pionie
        calendarGrid.getRowConstraints().add(row);
    }

    // Ustawienie tytułów dni tygodnia
    String[] weekdays = {"Pon", "Wt", "Śr", "Czw", "Pt", "Sb", "Nd"};
    for (int i = 0; i < 7; i++) {
        Label weekdayLabel = new Label(weekdays[i]);
        weekdayLabel.setStyle("-fx-background-color: lightgray; -fx-border-color: black;"); // Szare z obramowaniem
        weekdayLabel.setMaxWidth(Double.MAX_VALUE);
        weekdayLabel.setMaxHeight(Double.MAX_VALUE);
        weekdayLabel.setAlignment(Pos.CENTER); // Wyśrodkowanie tekstu
        calendarGrid.add(weekdayLabel, i, 0);
    }

    // Ustawienie dni miesiąca w odpowiednich komórkach
    Month month = date.getMonth();
    int year = date.getYear();
    int daysInMonth = month.length(date.isLeapYear());
    LocalDate firstDayOfMonth = date.withDayOfMonth(1);

    // ustawianie dni pracujących
    String todayDate = date.toString();
    AssignedTaskService assignedTaskService = new AssignedTaskService();
    List<AssignedTask> assignedTask = assignedTaskService.getAssignedTasksByEmployeeAndMonth(employee, todayDate);

    // List<Integer> assignedDays = new ArrayList<>();
    // for (AssignedTask task : assignedTask) {
    //     LocalDate taskDate = LocalDate.parse(task.getDateStart());
    //     Integer day = taskDate.getDayOfMonth();
    //     assignedDays.add(day);
    // }

    // System.out.println("Przypisane dni: ");

    int row = 1; // Pierwszy wiersz na dni miesiąca
    int col = firstDayOfMonth.getDayOfWeek().getValue()- 1 % 7 ; // Dzień tygodnia (0 = Poniedziałek)
    for (int day = 1; day <= daysInMonth; day++) {
        Label dayLabel = new Label(String.valueOf(day));
        dayLabel.setMaxWidth(Double.MAX_VALUE);
        dayLabel.setMaxHeight(Double.MAX_VALUE);
        dayLabel.setAlignment(Pos.CENTER); // Wyśrodkowanie tekstu

        // if ((row + col) % 2 == 0) {
        //   dayLabel.setStyle("-fx-background-color: lightblue;-fx-border-color: black;"); // Niebieski z obramowaniem
        // } else {
        //     dayLabel.setStyle("-fx-background-color: white;-fx-border-color: black;"); // Biały z obramowaniem
        // }

        // for (Integer assignedDay : assignedDays) {
        //     if (day == assignedDay) {
        //         dayLabel.setText(day + "\n" + "8:00 - 16:00");
        //         dayLabel.setStyle("-fx-background-color: lightgreen;-fx-border-color: black;"); // Zielony z obramowaniem
        //     }
        // }

        LocalDate thatDay = LocalDate.of(year, month, day);
        Integer startHour = 25;
        Integer endHour = 0;
        for (AssignedTask task : assignedTask) {
            LocalDate taskDate = LocalDate.parse(task.getDateStart());

            if (thatDay.equals(taskDate)) {
                startHour = Math.min(task.getStartHour(), startHour);
                endHour += task.getHours();

            }
        }
        if (startHour != 25) {
          dayLabel.setText(day + "\n" + "praca\n" + startHour + ":00 - " + (startHour + endHour) + ":00");
          dayLabel.setStyle("-fx-background-color: lightgreen;-fx-border-color: black;"); // Zielony z obramowaniem
          }

        calendarGrid.add(dayLabel, col, row);

        col++;
        if (col == 7) { // Nowy wiersz po 7 dniach
            col = 0;
            row++;
        }
    }
}
}