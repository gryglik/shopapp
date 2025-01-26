
package shopapp.gui.panes;

import java.time.LocalDate;
import java.time.Month;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;


public class BasicCalendar {
  public GridPane calendarGrid;
  private LocalDate today;

  public BasicCalendar() {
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

  private void createColumns() {
    for (int i = 0; i < 7; i++) {
      ColumnConstraints column = new ColumnConstraints();
      column.setPercentWidth(100.0 / 7); // Each column gets an equal width
      column.setHgrow(Priority.ALWAYS); // Allow columns to grow horizontally
      calendarGrid.getColumnConstraints().add(column);
    }

    String[] weekdays = {"Pon", "Wt", "Śr", "Cz", "Pt", "Sb", "Nd"};
    for (int i = 0; i < weekdays.length; i++) {
      Label weekdayLabel = new Label(weekdays[i]);
      weekdayLabel.getStyleClass().add("basic-calendar-label-weekday");
      weekdayLabel.setMaxWidth(Double.MAX_VALUE);
      weekdayLabel.setMaxHeight(Double.MAX_VALUE);
      weekdayLabel.setAlignment(Pos.CENTER); // Center text
      //weekdayLabel.setStyle("-fx-font-weight: bold;");
      calendarGrid.add(weekdayLabel, i, 0);
    }
  }

  private void createRows() {
    // Add row for weekdays (header row)
    RowConstraints headerRow = new RowConstraints();
    headerRow.setPercentHeight(10); // Header row takes 10% of height
    headerRow.setVgrow(Priority.ALWAYS); // Allow row to grow vertically
    calendarGrid.getRowConstraints().add(headerRow);

    // Add rows for calendar days (maximum of 6 rows)
    for (int i = 0; i < 6; i++) {
      RowConstraints row = new RowConstraints();
      row.setPercentHeight(90.0 / 6); // Remaining 90% divided among 6 rows
      row.setVgrow(Priority.ALWAYS); // Allow rows to grow vertically
      calendarGrid.getRowConstraints().add(row);
    }
  }

  private void createDays(LocalDate date) {
    int currentDay = date.getDayOfMonth();
    Month month = date.getMonth();
    int daysInMonth = month.length(date.isLeapYear());
    LocalDate firstDayOfMonth = date.withDayOfMonth(1);

    int row = 1;
    int col = (firstDayOfMonth.getDayOfWeek().getValue() - 1) % 7; // Adjust for Monday as the first day

    for (int day = 1; day <= daysInMonth; day++) {
      Label dayLabel = new Label(String.valueOf(day));
      dayLabel.setMaxWidth(Double.MAX_VALUE);
      dayLabel.setMaxHeight(Double.MAX_VALUE);
      dayLabel.setAlignment(Pos.CENTER);

      // Highlight today's date
      if (day == currentDay) {
        dayLabel.getStyleClass().add("basic-calendar-label-today");
        dayLabel.setStyle("-fx-background-color: lightblue; -fx-border-color: black; ");
      }

      calendarGrid.add(dayLabel, col, row);

      col++;
      if (col == 7) { // Move to next row after 7 columns
        col = 0;
        row++;
      }
    }
  }

  public String getMonthAndYearText() {
    return today.getMonth().toString() + " " + today.getYear();
  }
}