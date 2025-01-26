package shopapp.gui.panes;

import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;

@Getter
public class MonthlySchedulePanel extends TimeTablePanel {
    private final MonthlyCalendar calendar;

    public MonthlySchedulePanel(Stage stage, Employee emp) {
        super(stage, emp);

        pane.getStyleClass().add("daily-work-schedue-panel");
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

        AnchorPane.setTopAnchor(calendar.calendarGrid, 150.0);
        AnchorPane.setLeftAnchor(calendar.calendarGrid, 10.0);
        AnchorPane.setRightAnchor(calendar.calendarGrid, 10.0);
        AnchorPane.setBottomAnchor(calendar.calendarGrid, 10.0);
        pane.getChildren().add(calendar.calendarGrid);
    }

    public void refresh(){
      calendar.refresh();
    }
}