package shopapp.gui.panes;

import java.time.LocalDate;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
// import lombok.Getter;
import shopapp.model.Employee;
import shopapp.repository.EmployeeRepository;
import shopapp.service.EmployeeService;
import shopapp.service.TaskService;

public class ManagerAssignTasksPanel extends WelcomePanel {
    public ManagerAssignTasksPanel(Stage stage) {
        super(stage);
        pane.getStyleClass().add("manager-administration-panel");

        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(30);
        gridPane.setVgap(10);

        // Rozciąganie GridPane w AnchorPane
        AnchorPane.setTopAnchor(gridPane, 0.0);
        AnchorPane.setBottomAnchor(gridPane, 0.0);
        AnchorPane.setLeftAnchor(gridPane, 0.0);
        AnchorPane.setRightAnchor(gridPane, 0.0);

        // Ustawienie rozciągania kolumn
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(30); // Pierwsza kolumna zajmuje 30% szerokości
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(70);
        col2.setHgrow(Priority.ALWAYS); // Rozciąganie drugiej kolumny
        gridPane.getColumnConstraints().addAll(col1, col2);

        // VBox z tytułem
        VBox titleBox = new VBox(10);
        Label titleLabel = new Label("Assign Tasks");
        Separator titleSeparator = new Separator();
        titleBox.getChildren().addAll(titleLabel, titleSeparator);

        // Elementy formularza
        Label employeeIdLabel = new Label("ID pracownika:");
        ChoiceBox<String> chooseEmployeeBox = new ChoiceBox<>();
        EmployeeService emplRep = new EmployeeService();
        List<Employee> employees = emplRep.getAllEmployees();
        for (Employee employee : employees) {
            chooseEmployeeBox.getItems().add(employee.getFirstName().toString() + " " + employee.getLastName().toString());
        }
        // choiceBox.getItems().addAll("Opcja 1", "Opcja 2", "Opcja 3");



        Label taskNameLabel = new Label("Nazwa zadania:");
        ChoiceBox<String> taskType = new ChoiceBox<>();
        TaskService taskService = new TaskService();
        List<shopapp.model.Task> tasks = taskService.getAllTasks();
        for (shopapp.model.Task task : tasks) {
            taskType.getItems().add(task.getName().toString());
        }
        // taskType.getItems().addAll("clean", "first floor", "delivery");

        Label dateLabel = new Label("Data:");
        DatePicker datePicker = new DatePicker();
        // Button confirmButton = new Button("Zatwierdź datę");
        // LocalDate selectedDate = datePicker.getValue();

        Label startHourLabel = new Label("Godzina:");
        ChoiceBox<String> startHourChoiceBox = new ChoiceBox<>();
        List<Integer> hours = new ArrayList<>();
        for (int i = 6; i < 22; i++) {
            hours.add(i);
            startHourChoiceBox.getItems().add(i + ":00");
        }
        // startHourChoiceBox.getItems().addAll("6:00", "7:00", "8:00");
        String selectedHour = startHourChoiceBox.getValue();
        if (selectedHour == null) {
            selectedHour = "20:00";
        }
        if (selectedHour.charAt(1) == ':') {
            selectedHour = selectedHour.substring(0, 1);
        }
        else {
            selectedHour = selectedHour.substring(0, 2);
        }
        Integer convertedSelectedHour = Integer.valueOf(selectedHour);


        Label timeOfTaskLabel = new Label("Czas trwania:");
        ChoiceBox<String> timeOfTaskChoiceBox = new ChoiceBox<>();
        for (int i = 1; i < 12; i++) {
          // timeOfTaskChoiceBox.getItems().addAll("1h", "2h", "3h", "4h", "5h");
          if (i + convertedSelectedHour < 22) {
            timeOfTaskChoiceBox.getItems().add(i + "h");
          }

        }

        Button assignButton = new Button("Dodaj");
        gridPane.setHalignment(assignButton, HPos.LEFT);

        // // Dodanie elementów do GridPane
        gridPane.add(titleBox, 0, 0, 2, 1);
        gridPane.add(employeeIdLabel, 0, 1);
        gridPane.add(chooseEmployeeBox, 1, 1);
        gridPane.add(taskNameLabel, 0, 2);
        gridPane.add(taskType, 1, 2);
        gridPane.add(dateLabel, 0, 3);
        gridPane.add(datePicker, 1, 3);
        // gridPane.add(confirmButton, 1, 5);
        gridPane.add(startHourLabel, 0, 4);
        gridPane.add(startHourChoiceBox, 1, 4);
        gridPane.add(timeOfTaskLabel, 0, 5);
        gridPane.add(timeOfTaskChoiceBox, 1, 5);

        gridPane.add(assignButton, 1, 7);

        pane.getChildren().add(gridPane);
}
}