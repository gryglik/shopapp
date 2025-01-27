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


public class MonthlyCalendar {
  public GridPane calendarGrid;
  private LocalDate today;
  private Employee employee;

  public MonthlyCalendar(Employee emp){
    employee = emp;
    today = LocalDate.now();
    calendarGrid = new GridPane();
    loadMonthCalendar(today, employee);
  }

  public void refresh(){
    loadMonthCalendar(today, employee);
  }

  public void setNextDay(){
    today = today.plusMonths(1);
    loadMonthCalendar(today, employee);
  }

  public void setPreviousDay(){
    today = today.minusMonths(1);
    loadMonthCalendar(today, employee);
  }

  private void loadMonthCalendar(LocalDate date, Employee employee) {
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
    Month month = date.getMonth();
    int year = date.getYear();
    int daysInMonth = month.length(date.isLeapYear());
    LocalDate firstDayOfMonth = date.withDayOfMonth(1);

    // ustawianie dni pracujących
    AssignedTaskService assignedTaskService = new AssignedTaskService();
    List<AssignedTask> assignedTask = assignedTaskService.getAssignedTasksByEmployeeAndMonth(employee, date);

    int row = 1;
    int col = firstDayOfMonth.getDayOfWeek().getValue()- 1 % 7 ; // Dzień tygodnia (0 = Poniedziałek)
    for (int day = 1; day <= daysInMonth; day++) {
        Label dayLabel = new Label(String.valueOf(day));
        dayLabel.setMaxWidth(Double.MAX_VALUE);
        dayLabel.setMaxHeight(Double.MAX_VALUE);
        dayLabel.setAlignment(Pos.CENTER); // Wyśrodkowanie tekstu

        LocalDate thatDay = LocalDate.of(year, month, day);
        Integer startHour = 25;
        Integer endHour = 0;
        for (AssignedTask task : assignedTask) {
            LocalDate taskDate = task.getDateStart();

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
