package shopapp.gui.panes;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Stage;
import lombok.Getter;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.ArrayList;
import java.util.Calendar;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import shopapp.model.Task;
import shopapp.repository.PublicVariables;
import shopapp.service.AssignedTaskService;
import shopapp.service.EmployeeService;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;

@Getter
public class MonthlyScheduePanel extends TimeTablePanel {
    private MonthlyCalendar calendar;

    public MonthlyScheduePanel(Stage stage, Employee emp) {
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






}