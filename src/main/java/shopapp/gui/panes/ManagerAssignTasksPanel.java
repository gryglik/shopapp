package shopapp.gui.panes;

import java.time.LocalDate;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.stage.Stage;
import javafx.collections.ObservableList;
import javafx.util.StringConverter;

import shopapp.model.Task;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import shopapp.service.AssignedTaskService;
import shopapp.service.EmployeeService;
import shopapp.service.TaskService;
import shopapp.exception.AssignTaskOverladException;
import shopapp.gui.dialogs.ErrorDialog;

public class ManagerAssignTasksPanel extends WelcomePanel {
  private static final String SUCCESS_MESSAGE = "Sukces: Zadanie zostało dodane.";
  private static final String ERROR_TITLE = "Error";
  private static final String INVALID_DATA_MESSAGE = "Nie można przypisać zadania.";
  private static final String UNEXPECTED_ERROR_MESSAGE = "Wystąpił nieoczekiwany problem.";

  private GridPane gridPane;
  private VBox titleBox;
  private ChoiceBox<Employee> chooseEmployeeBox;
  private Label employeeIdLabel;
  private ChoiceBox<Task> taskType;
  private Label taskNameLabel;
  private Label dateLabel;
  private DatePicker datePicker;
  private ChoiceBox<Integer> startHourChoiceBox;
  private Label startHourLabel;
  private ObservableList<Integer> hours;
  private Label timeOfTaskLabel;
  private ChoiceBox<Integer> timeOfTaskChoiceBox;
  private Button assignNewTaskButton;
  private Label successLabel;

    public ManagerAssignTasksPanel(Stage stage) {
        super(stage);
        pane.getStyleClass().add("manager-administration-panel");

        createGridPane();
        createTitleBox();
        createEmployeeBox();
        employeeIdLabel = new Label("Imię i nazwisko pracownika:");
        createTaskBox();
        taskNameLabel = new Label("Nazwa zadania:");
        dateLabel = new Label("Data:");
        datePicker = new DatePicker();
        startHourLabel = new Label("Godzina rozpoczęcia:");
        createStartHours();
        createTimeOfTaskBox();
        timeOfTaskLabel = new Label("Czas trwania:");
        assignNewTaskButton = new Button("Dodaj");
        addActionToAssignNewTaskButton();
        successLabel = new Label(SUCCESS_MESSAGE);
        successLabel.setVisible(false);

        addAllElementsToGridPane();

        VBox vbox = new VBox();
        AnchorPane.setTopAnchor(vbox, 0.0);
        AnchorPane.setBottomAnchor(vbox, 0.0);
        AnchorPane.setLeftAnchor(vbox, 0.0);
        AnchorPane.setRightAnchor(vbox, 0.0);
        vbox.getChildren().add(gridPane);
        vbox.getStyleClass().add("vbox");

        pane.getChildren().add(vbox);
}

    private void createGridPane(){
      gridPane = new GridPane();
      gridPane.setPadding(new Insets(10));
      gridPane.setHgap(30);
      gridPane.setVgap(10);

      // Ustawienie rozciągania kolumn
      ColumnConstraints col1 = new ColumnConstraints();
      col1.setPercentWidth(30); // Pierwsza kolumna zajmuje 30% szerokości
      ColumnConstraints col2 = new ColumnConstraints();
      col2.setPercentWidth(70);
      col2.setHgrow(Priority.ALWAYS); // Rozciąganie drugiej kolumny
      gridPane.getColumnConstraints().addAll(col1, col2);
    }

  public void createTitleBox(){
    titleBox = new VBox(10);
    Label titleLabel = new Label("Dodaj zadania");
    titleLabel.getStyleClass().add("title");
    Separator titleSeparator = new Separator();
    titleBox.getChildren().addAll(titleLabel, titleSeparator);
  }

  public void createEmployeeBox(){
    EmployeeService emplRep = new EmployeeService();
    ObservableList<Employee> employees = FXCollections.observableArrayList(emplRep.getAllEmployees());
    chooseEmployeeBox = new ChoiceBox<>(employees);
  }

  private void createTaskBox(){
    TaskService taskService = new TaskService();
    ObservableList<Task> tasks = FXCollections.observableArrayList(taskService.getAllTasks());
    taskType = new ChoiceBox<>(tasks);
  }

  private void createStartHours(){
    startHourChoiceBox = new ChoiceBox<>();
    hours = FXCollections.observableArrayList();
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
  }

  private void createTimeOfTaskBox(){
    timeOfTaskChoiceBox = new ChoiceBox<>();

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
  }

  private void addActionToAssignNewTaskButton(){
    assignNewTaskButton.setOnAction(event -> {
      try{
        Employee selectedEmployee = chooseEmployeeBox.getValue();
        Task selectedTask = taskType.getValue();
        LocalDate selectedDateStart = datePicker.getValue();
        Integer selectedStartHour = startHourChoiceBox.getValue();
        Integer selectedHours = timeOfTaskChoiceBox.getValue();
        AssignedTask newAssignedTask = new AssignedTask(null, selectedEmployee, selectedTask, selectedDateStart, selectedStartHour, selectedHours);


        AssignedTaskService assignedTaskService = new AssignedTaskService();
        List<AssignedTask> thatDayTasks = assignedTaskService.getAssignedTasksByEmployeeAndDate(selectedEmployee, selectedDateStart);
        if (thatDayTasks.size() > 0){
          Integer thatDayEndHour = selectedStartHour + selectedHours;
          for (AssignedTask task: thatDayTasks){
            if ((task.getStartHour() >= thatDayEndHour) ||
                (task.getStartHour() + task.getHours() <= selectedStartHour)
            ){}
            else{
              throw new AssignTaskOverladException("Pracownik ma już w tym czasie przypisane zadanie");
            }
          }
        }

        assignedTaskService.create(newAssignedTask);
        showSuccess(successLabel);
      } catch (AssignTaskOverladException ex) {
        ErrorDialog.showErrorDialog(ERROR_TITLE, INVALID_DATA_MESSAGE, "Błąd: " + ex.getMessage());
      } catch (Exception ex) {
        ErrorDialog.showErrorDialog(ERROR_TITLE, INVALID_DATA_MESSAGE, "Błąd: " + UNEXPECTED_ERROR_MESSAGE);
      }

    });
  }

  private void showSuccess(Label successLabel) {
    successLabel.setVisible(true);
    successLabel.setStyle("-fx-text-fill: #285c28;");
    new Thread(() -> {
      try {
        Thread.sleep(2500);
      } catch (InterruptedException ex) {
        ex.printStackTrace();
      }
      successLabel.setVisible(false);
    }).start();
  }

  private void addAllElementsToGridPane(){

      gridPane.add(titleBox, 0, 0, 2, 1);
      GridPane.setHgrow(titleBox, Priority.ALWAYS);  // Rozciąganie w poziomie

      gridPane.add(employeeIdLabel, 0, 1);
      gridPane.add(chooseEmployeeBox, 1, 1);
      chooseEmployeeBox.setPrefWidth(400);
      // GridPane.setHalignment(chooseEmployeeBox, HPos.LEFT);
      // GridPane.setHgrow(chooseEmployeeBox, Priority.ALWAYS);  // Rozciąganie w poziomie

      gridPane.add(taskNameLabel, 0, 2);
      gridPane.add(taskType, 1, 2);
      taskType.setPrefWidth(400);
      // GridPane.setHgrow(taskType, Priority.ALWAYS);  // Rozciąganie w poziomie

      gridPane.add(dateLabel, 0, 3);
      gridPane.add(datePicker, 1, 3);
      datePicker.setPrefWidth(400);
      // GridPane.setHgrow(datePicker, Priority.ALWAYS);  // Rozciąganie w poziomie

      gridPane.add(startHourLabel, 0, 4);
      gridPane.add(startHourChoiceBox, 1, 4);
      startHourChoiceBox.setPrefWidth(400);
      // GridPane.setHgrow(startHourChoiceBox, Priority.ALWAYS);  // Rozciąganie w poziomie

      gridPane.add(timeOfTaskLabel, 0, 5);
      gridPane.add(timeOfTaskChoiceBox, 1, 5);
      timeOfTaskChoiceBox.setPrefWidth(400);
      // GridPane.setHgrow(timeOfTaskChoiceBox, Priority.ALWAYS);  // Rozciąganie w poziomie

      gridPane.add(assignNewTaskButton, 1, 6);
      gridPane.setPrefWidth(400);

      gridPane.add(successLabel, 1, 7);
      // GridPane.setHgrow(assignNewTaskButton, Priority.ALWAYS);  // Rozciąganie w poziomie
  }
}