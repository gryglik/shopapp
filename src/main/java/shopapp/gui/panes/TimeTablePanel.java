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
    protected Button changeToDailyButton;
    protected Button changeToMonthlyButton;
    protected Label dateLabel;
    protected Button nextDateButton;
    protected Button prevDateButton;
    protected VBox calendarBox;
    protected VBox mainVBox = new VBox();

    public TimeTablePanel(Stage stage, Employee emp) {
        super(stage);
        employee = emp;

        titleLabel = new Label("");
        titleLabel.getStyleClass().add("title");

        // buttons
        changeToDailyButton = new Button("Dzienny");
        changeToMonthlyButton = new Button("Miesięczny");

        HBox buttonBox = new HBox(10);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        buttonBox.getChildren().addAll(spacer, changeToDailyButton, changeToMonthlyButton);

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

        AnchorPane.setTopAnchor(mainVBox, 0.0);
        AnchorPane.setBottomAnchor(mainVBox, 0.0);
        AnchorPane.setLeftAnchor(mainVBox, 0.0);
        AnchorPane.setRightAnchor(mainVBox, 0.0);

        Separator separator = new Separator();
        Separator separator1 = new Separator();
        mainVBox.getChildren().addAll(titleLabel, separator, buttonBox, separator1, dateBox);
        mainVBox.getStyleClass().add("vbox");

        pane.getChildren().addAll(mainVBox);
    }
}
