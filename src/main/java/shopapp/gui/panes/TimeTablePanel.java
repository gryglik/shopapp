package shopapp.gui.panes;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;

@Getter
public class TimeTablePanel extends WelcomePanel {
    protected Employee employee;
    protected Label titleLabel;
    protected Button editTimeTableButton;
    protected Button changeToDailyButton;
    protected Button changeToMonthlyButton;
    protected Label dateLabel;
    protected Button nextDateButton;
    protected Button prevDateButton;
    protected VBox calendarBox;

    public TimeTablePanel(Stage stage, Employee emp) {
        super(stage);
        employee = emp;

        titleLabel = new Label("");
        titleLabel.getStyleClass().add("title");

        // buttons
        editTimeTableButton = new Button("Edytuj");
        changeToDailyButton = new Button("Dzienny");
        changeToMonthlyButton = new Button("Miesięczny");

        HBox buttonBox = new HBox(10);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        buttonBox.getChildren().addAll(editTimeTableButton, spacer, changeToDailyButton, changeToMonthlyButton);

        // dateBox
        dateLabel = new Label();
        dateLabel.getStyleClass().add("time-table-label");

        nextDateButton = new Button(">");
        nextDateButton.getStyleClass().add("time-table-button");

        prevDateButton = new Button("<");
        prevDateButton.getStyleClass().add("time-table-button");

        HBox dateBox = new HBox();
        dateBox.setAlignment(Pos.CENTER);
        dateBox.getChildren().addAll(prevDateButton, dateLabel, nextDateButton);

        VBox vbox = new VBox();
        AnchorPane.setTopAnchor(vbox, 0.0);
        AnchorPane.setBottomAnchor(vbox, 0.0);
        AnchorPane.setLeftAnchor(vbox, 0.0);
        AnchorPane.setRightAnchor(vbox, 0.0);

        Separator separator = new Separator();
        Separator separator1 = new Separator();
        Separator separator2 = new Separator();
        vbox.getChildren().addAll(titleLabel, separator, buttonBox, separator1, dateBox, separator2);
        vbox.getStyleClass().add("vbox");

        pane.getChildren().addAll(vbox);
    }
}
