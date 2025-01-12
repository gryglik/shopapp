package shopapp.gui.panes;

import java.time.LocalDate;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;

@Getter
public class TimeTablePanel extends WelcomePanel {
    // private String today = "10-12-2024";
    protected static String timeTableType = "daily";

    protected LocalDate today = LocalDate.now();
    protected Employee employee;

    protected Label titleLabel;
    protected Button editTimeTableButton;
    protected Button changeToDailyButton;
    protected Button changeToMonthlyButton;
    protected Label dateLabel;
    protected Button nextDateButton;
    protected Button prevDateButton;


    // public void setTimeTableType(String timeTableType) {
    //     TimeTablePanel.timeTableType = timeTableType;
    // }

    // public String getTimeTableType() {
    //     return TimeTablePanel.timeTableType;
    // }

    public TimeTablePanel(Stage stage, String date) {
        super(stage);

        pane.getStyleClass().add("daily-work-schedue-panel");

        // Label z tytułem
        titleLabel = new Label();
        titleLabel.getStyleClass().add("daily-work-schedue-panel-title-label");
        AnchorPane.setTopAnchor(titleLabel, 10.0);
        AnchorPane.setLeftAnchor(titleLabel, 10.0);

        // Separator pod tytułem
        Separator titleSeparator = new Separator();
        AnchorPane.setTopAnchor(titleSeparator, 40.0);
        AnchorPane.setLeftAnchor(titleSeparator, 0.0);
        AnchorPane.setRightAnchor(titleSeparator, 0.0);

        // Przycisk edit
        editTimeTableButton = new Button("Edytuj");
        editTimeTableButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");
        AnchorPane.setTopAnchor(editTimeTableButton, 50.0);
        AnchorPane.setLeftAnchor(editTimeTableButton, 10.0);

        changeToDailyButton = new Button("Dzienny");
        changeToDailyButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");
        AnchorPane.setTopAnchor(changeToDailyButton, 50.0);
        AnchorPane.setRightAnchor(changeToDailyButton, 130.0);

        changeToMonthlyButton = new Button("Miesięczny");
        changeToMonthlyButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");
        AnchorPane.setTopAnchor(changeToMonthlyButton, 50.0);
        AnchorPane.setRightAnchor(changeToMonthlyButton, 10.0);

        // Separator pod przyciskiem
        Separator buttonSeparator = new Separator();
        AnchorPane.setTopAnchor(buttonSeparator, 90.0);
        AnchorPane.setLeftAnchor(buttonSeparator, 0.0);
        AnchorPane.setRightAnchor(buttonSeparator, 0.0);

        // Label z datą
        dateLabel = new Label(this.today.toString());
        dateLabel.getStyleClass().add("daily-work-schedue-panel-date-label");
        AnchorPane.setTopAnchor(dateLabel, 105.0);
        AnchorPane.setLeftAnchor(dateLabel, 0.0);
        AnchorPane.setRightAnchor(dateLabel, 20.0);
        dateLabel.setAlignment(Pos.CENTER);

        //nextDateButton
        nextDateButton = new Button(">");
        nextDateButton.getStyleClass().add("daily-work-schedue-panel-next-date-button");
        AnchorPane.setTopAnchor(nextDateButton, 100.0);
        AnchorPane.setLeftAnchor(nextDateButton, 400.0);
        AnchorPane.setRightAnchor(nextDateButton, 290.0);

        prevDateButton = new Button("<");
        prevDateButton.getStyleClass().add("daily-work-schedue-panel-next-date-button");
        AnchorPane.setTopAnchor(prevDateButton, 100.0);
        AnchorPane.setLeftAnchor(prevDateButton, 250.0);
        AnchorPane.setRightAnchor(prevDateButton, 400.0);

        // Separator data
        Separator dateSeparator = new Separator();
        AnchorPane.setTopAnchor(dateSeparator, 140.0);
        AnchorPane.setLeftAnchor(dateSeparator, 0.0);
        AnchorPane.setRightAnchor(dateSeparator, 0.0);

        pane.getChildren().addAll(titleLabel, titleSeparator, editTimeTableButton, changeToDailyButton, changeToMonthlyButton, buttonSeparator, dateLabel, nextDateButton, prevDateButton, dateSeparator);
    }


}
