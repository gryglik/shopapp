
package shopapp.gui.panes;

import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import javafx.geometry.Pos;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import shopapp.service.AssignedTaskService;
import javafx.scene.control.Label;


public class BasicCalendar {
  public GridPane calendarGrid;
  private LocalDate today;

  public BasicCalendar(){
    today = LocalDate.now();
    calendarGrid = new GridPane();
    loadCalendar(today);
  }


  private void loadCalendar(LocalDate date) {
    calendarGrid.getChildren().clear();
    calendarGrid.getColumnConstraints().clear();
    calendarGrid.getRowConstraints().clear();

    createColumns();
    createRows();
    createDays(date);

  }

  private void createColumns(){
    for (int i = 0; i < 7; i++) {
      ColumnConstraints column = new ColumnConstraints();
      column.setPercentWidth(100.0 / 7); // Każda kolumna zajmuje 1/7 szerokości
      column.setHgrow(Priority.ALWAYS); // Rozciąganie w poziomies
      calendarGrid.getColumnConstraints().add(column);
    }

    String[] weekdays = {"Pon", "Wt", "Śr", "Czw", "Pt", "Sb", "Nd"};
    for (int i = 0; i < 7; i++) {
        Label weekdayLabel = new Label(weekdays[i]);
        weekdayLabel.setStyle("-fx-background-color: lightgray; -fx-border-color: black;"); // Szare z obramowaniem
        weekdayLabel.setMaxWidth(Double.MAX_VALUE);
        weekdayLabel.setMaxHeight(Double.MAX_VALUE);
        weekdayLabel.setAlignment(Pos.CENTER); // Wyśrodkowanie tekstu
        calendarGrid.add(weekdayLabel, i, 0);
    }
  }

  private void createRows(){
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
  }

  private void createDays(LocalDate date){
    Integer dayInt = date.getDayOfMonth();
    Month month = date.getMonth();
    int year = date.getYear();
    int daysInMonth = month.length(date.isLeapYear());
    LocalDate firstDayOfMonth = date.withDayOfMonth(1);

    // ustawianie dni pracujących
    // AssignedTaskService assignedTaskService = new AssignedTaskService();
    // List<AssignedTask> assignedTask = assignedTaskService.getAssignedTasksByEmployeeAndMonth(employee, date);

    int row = 1;
    int col = firstDayOfMonth.getDayOfWeek().getValue()- 1 % 7 ; // Dzień tygodnia (0 = Poniedziałek)
    for (int day = 1; day <= daysInMonth; day++) {
        Label dayLabel = new Label(String.valueOf(day));
        dayLabel.setMaxWidth(Double.MAX_VALUE);
        dayLabel.setMaxHeight(Double.MAX_VALUE);
        dayLabel.setAlignment(Pos.CENTER); // Wyśrodkowanie tekstu

        if (day == dayInt){
          dayLabel.setStyle("-fx-background-color: red;-fx-border-color: black;"); // Zielony z obramowaniem
        }

        calendarGrid.add(dayLabel, col, row);

        col++;
        if (col == 7) {
            col = 0;
            row++;
        }
    }
  }


  public String getMonthAndYearText(){
    return today.getMonth().toString() + " " + today.getYear();
  }
}
