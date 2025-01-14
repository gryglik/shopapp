package shopapp.gui.panes;

import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;


@Getter
public class DailyTimeTablePanel extends TimeTablePanel {
    private DailySchedue dailySchedue;

  public DailyTimeTablePanel(Stage stage, Employee employee) {
    super(stage, employee);

    pane.getStyleClass().add("daily-work-schedue-panel");

    titleLabel.setText("Grafik dzienny");
    dailySchedue = new DailySchedue(employee);
    dateLabel.setText(dailySchedue.getToday());

    nextDateButton.setOnAction(event -> {
        dailySchedue.setNextDate();
        dateLabel.setText(dailySchedue.getToday());
    });

    prevDateButton.setOnAction(event -> {
        dailySchedue.setPreviousDate();
        dateLabel.setText(dailySchedue.getToday());
    });

    AnchorPane.setTopAnchor(dailySchedue.table, 150.0);
    AnchorPane.setLeftAnchor(dailySchedue.table, 10.0);
    AnchorPane.setRightAnchor(dailySchedue.table, 10.0);

    pane.getChildren().addAll(dailySchedue.table);
  }
}
