package shopapp.gui.panes;

import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;


@Getter
public class DailyTimeTablePanel extends TimeTablePanel {
  private final DailySchedule dailySchedule;

  public DailyTimeTablePanel(Stage stage, Employee employee) {
    super(stage, employee);

    pane.getStyleClass().add("daily-work-schedue-panel");

    titleLabel.setText("Grafik dzienny");
    dailySchedule = new DailySchedule(employee);
    dateLabel.setText(dailySchedule.getToday());

    nextDateButton.setOnAction(event -> {
        dailySchedule.setNextDate();
        dateLabel.setText(dailySchedule.getToday());
    });

    prevDateButton.setOnAction(event -> {
        dailySchedule.setPreviousDate();
        dateLabel.setText(dailySchedule.getToday());
    });

    AnchorPane.setTopAnchor(dailySchedule.table, 150.0);
    AnchorPane.setLeftAnchor(dailySchedule.table, 10.0);
    AnchorPane.setRightAnchor(dailySchedule.table, 10.0);

    pane.getChildren().addAll(dailySchedule.table);
  }

  public void refresh(){

    dailySchedule.refresh();
  }
}
