package shopapp.gui.panes;

import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;

@Getter
public class MonthlySchedulePanel extends TimeTablePanel {
    private final MonthlyCalendar calendar;

    public MonthlySchedulePanel(Stage stage, Employee emp) {
        super(stage, emp);

        pane.getStyleClass().add("daily-work-schedule-panel");
        calendar = new MonthlyCalendar(emp);
        titleLabel.setText("Grafik miesięczny");
        dateLabel.setText(calendar.getMonthAndYearText());

        nextDateButton.setOnAction(event -> {
            calendar.setNextDay();
            dateLabel.setText(calendar.getMonthAndYearText());
        });

        prevDateButton.setOnAction(event -> {
            calendar.setPreviousDay();
            dateLabel.setText(calendar.getMonthAndYearText());
        });
        VBox.setVgrow(calendar.calendarGrid, Priority.ALWAYS);
        mainVBox.getChildren().add(calendar.calendarGrid);
    }

    public void refresh(){
      calendar.refresh();
    }
}