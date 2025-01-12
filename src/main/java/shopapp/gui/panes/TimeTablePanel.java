package shopapp.gui.panes;

import java.time.LocalDate;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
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
    protected GridPane gridPane;
    protected VBox calendarBox;


    public TimeTablePanel(Stage stage, String date) {
        super(stage);

        pane.getStyleClass().add("daily-work-schedue-panel");

        gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        // Rozciąganie GridPane w AnchorPane
        AnchorPane.setTopAnchor(gridPane, 0.0);
        AnchorPane.setBottomAnchor(gridPane, 0.0);
        AnchorPane.setLeftAnchor(gridPane, 0.0);
        AnchorPane.setRightAnchor(gridPane, 0.0);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(15);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(20);
        ColumnConstraints col3 = new ColumnConstraints();
        col3.setPercentWidth(50);
        col3.setHgrow(Priority.ALWAYS); // Rozciąganie drugiej kolumny
        ColumnConstraints col4 = new ColumnConstraints();
        col4.setPercentWidth(20);
        ColumnConstraints col5 = new ColumnConstraints();
        col5.setPercentWidth(15);
        gridPane.getColumnConstraints().addAll(col1, col2, col3, col4, col5);

        // Label z tytułem
        VBox titleBox = new VBox(10);
        titleLabel = new Label("");
        titleLabel.getStyleClass().add("daily-work-schedue-panel-title-label");
        Separator titleSeparator = new Separator();
        titleBox.getChildren().addAll(titleLabel, titleSeparator);


        // Buttons
        editTimeTableButton = new Button("Edytuj");
        editTimeTableButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");

        changeToDailyButton = new Button("Dzienny");
        changeToDailyButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");

        changeToMonthlyButton = new Button("Miesięczny");
        changeToMonthlyButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");

        Separator buttonSeparator = new Separator();


        // Label z datą
        HBox dateBox = new HBox(10);
        dateLabel = new Label(this.today.toString());
        dateLabel.getStyleClass().add("daily-work-schedue-panel-date-label");
        // dateLabel.setAlignment(Pos.CENTER);

        nextDateButton = new Button(">");
        nextDateButton.getStyleClass().add("daily-work-schedue-panel-next-date-button");

        prevDateButton = new Button("<");
        prevDateButton.getStyleClass().add("daily-work-schedue-panel-next-date-button");

        dateBox.setAlignment(Pos.CENTER);
        dateBox.getChildren().addAll(prevDateButton, dateLabel, nextDateButton);

        // Separator data
        Separator dateSeparator = new Separator();

        // VBox calendarBox = new VBox(10);
        // calendarBox.setAlignment(Pos.CENTER);

        gridPane.add(titleBox, 0, 0, 5, 1);
        gridPane.add(editTimeTableButton, 0, 1);
        gridPane.add(changeToDailyButton, 3, 1);
        gridPane.add(changeToMonthlyButton, 4, 1);
        gridPane.add(buttonSeparator, 0, 2, 5, 1);
        gridPane.add(dateBox, 0, 3, 5, 1);
        gridPane.add(dateSeparator, 0, 4, 5, 1);
        // gridPane.add(calendarBox, 0, 5, 5, 1);

        // GridPane.setHgrow(calendarBox, Priority.ALWAYS);
        // GridPane.setVgrow(calendarBox, Priority.ALWAYS);

        pane.getChildren().addAll(gridPane);
    }


}



// VBox contentBox = new VBox(10);
// contentBox.setFillWidth(true);
// AnchorPane.setTopAnchor(contentBox, 0.0);
// AnchorPane.setBottomAnchor(contentBox, 0.0);
// AnchorPane.setLeftAnchor(contentBox, 0.0);
// AnchorPane.setRightAnchor(contentBox, 0.0);

// // Label z tytułem
// VBox titleBox = new VBox(10);
// titleLabel = new Label();
// titleLabel.getStyleClass().add("daily-work-schedue-panel-title-label");
// Separator titleSeparator = new Separator();
// contentBox.getChildren().add(titleSeparator);
// titleBox.getChildren().addAll(titleLabel, titleSeparator);
// contentBox.getChildren().add(titleBox);
// // AnchorPane.setTopAnchor(titleLabel, 10.0);
// // AnchorPane.setLeftAnchor(titleLabel, 10.0);

// // Separator pod tytułem
// // Separator titleSeparator = new Separator();
// // contentBox.getChildren().add(titleSeparator);
// // AnchorPane.setTopAnchor(titleSeparator, 40.0);
// // AnchorPane.setLeftAnchor(titleSeparator, 0.0);
// // AnchorPane.setRightAnchor(titleSeparator, 0.0);