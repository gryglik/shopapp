package shopapp.gui.panes;

import java.time.LocalDate;

import javafx.collections.FXCollections;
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
import javafx.collections.ObservableList;
import javafx.util.StringConverter;


import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

// import lombok.Getter;
import shopapp.model.Task;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import shopapp.service.AssignedTaskService;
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

        // employee
        EmployeeService emplRep = new EmployeeService();
        ObservableList<Employee> employees = FXCollections.observableArrayList(emplRep.getAllEmployees());

        Label employeeIdLabel = new Label("ID pracownika:");
        ChoiceBox<Employee> chooseEmployeeBox = new ChoiceBox<>(employees);



        // task
        TaskService taskService = new TaskService();
        ObservableList<Task> tasks = FXCollections.observableArrayList(taskService.getAllTasks());
        Label taskNameLabel = new Label("Nazwa zadania:");
        ChoiceBox<Task> taskType = new ChoiceBox<>(tasks);


        // data
        Label dateLabel = new Label("Data:");
        DatePicker datePicker = new DatePicker();

        // godzina rozpoczęcia
        Label startHourLabel = new Label("Godzina:");
        ChoiceBox<Integer> startHourChoiceBox = new ChoiceBox<>();

        ObservableList<Integer> hours = FXCollections.observableArrayList();
        for (int i = 6; i < 21; i++) {
            hours.add(i);
          }
          startHourChoiceBox.setItems(hours);

        startHourChoiceBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Integer hour) {
              if (hour == null){
                return "";
              }
                return hour + ":00";
            }

            @Override
            public Integer fromString(String string) {
                return Integer.parseInt(string.replace(":00", ""));
            }
        });

        // czas trwania
        Label timeOfTaskLabel = new Label("Czas trwania:");
        ChoiceBox<Integer> timeOfTaskChoiceBox = new ChoiceBox<>();

        startHourChoiceBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
          if (newVal != null) {
            Integer selectedHour2 = startHourChoiceBox.getValue();
            timeOfTaskChoiceBox.getItems().clear();
            for (int i = 1; i < 11; i++) {
              if (i + selectedHour2 < 22) {
                timeOfTaskChoiceBox.getItems().add(i);
              }
            }
          }
        });

        timeOfTaskChoiceBox.setConverter(new StringConverter<>() {
          @Override
          public String toString(Integer hour) {
            if (hour == null){
              return "";
            }
              return hour + "h";
          }

          @Override
          public Integer fromString(String string) {
              return Integer.parseInt(string.replace("h", ""));
          }
      });



        Button assignNewTaskButton = new Button("Dodaj");
        assignNewTaskButton.setOnAction(event -> {
          Employee selectedEmployee = chooseEmployeeBox.getValue();
          Task selectedTask = taskType.getValue();
          LocalDate selectedDateStart = datePicker.getValue();
          Integer selectedStartHour = startHourChoiceBox.getValue();
          Integer selectedHours = timeOfTaskChoiceBox.getValue();
          AssignedTask newAssignedTask = new AssignedTask(null, selectedEmployee, selectedTask, selectedDateStart, selectedStartHour, selectedHours);

          AssignedTaskService assignedTaskService = new AssignedTaskService();
          assignedTaskService.create(newAssignedTask);
        });

        // gridPane.setHalignment(createButton, HPos.LEFT);

        // // Dodanie elementów do GridPane
        gridPane.add(titleBox, 0, 0, 2, 1);
        gridPane.add(employeeIdLabel, 0, 1);
        gridPane.add(chooseEmployeeBox, 1, 1);
        gridPane.add(taskNameLabel, 0, 2);
        gridPane.add(taskType, 1, 2);
        gridPane.add(dateLabel, 0, 3);
        gridPane.add(datePicker, 1, 3);
        gridPane.add(startHourLabel, 0, 4);
        gridPane.add(startHourChoiceBox, 1, 4);
        gridPane.add(timeOfTaskLabel, 0, 5);
        gridPane.add(timeOfTaskChoiceBox, 1, 5);

        gridPane.add(assignNewTaskButton, 1, 7);

        pane.getChildren().add(gridPane);
}
}