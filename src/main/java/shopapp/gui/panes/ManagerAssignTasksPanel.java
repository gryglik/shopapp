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
// import lombok.Getter;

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
        ChoiceBox<String> choiceBox = new ChoiceBox<>();
        choiceBox.getItems().addAll("Opcja 1", "Opcja 2", "Opcja 3");

        Label taskNameLabel = new Label("Nazwa zadania:");
        ChoiceBox<String> taskType = new ChoiceBox<>();
        taskType.getItems().addAll("clean", "first floor", "delivery");

        Label dateLabel = new Label("Data:");
        DatePicker datePicker = new DatePicker();
        // Button confirmButton = new Button("Zatwierdź datę");
        // LocalDate selectedDate = datePicker.getValue();

        Label startHourLabel = new Label("Godzina:");
        ChoiceBox<String> startHourChoiceBox = new ChoiceBox<>();
        startHourChoiceBox.getItems().addAll("6:00", "7:00", "8:00");

        Label timeOfTaskLabel = new Label("Czas trwania:");
        ChoiceBox<String> timeOfTaskChoiceBox = new ChoiceBox<>();
        timeOfTaskChoiceBox.getItems().addAll("1h", "2h", "3h", "4h", "5h");


        Button assignButton = new Button("Dodaj");
        gridPane.setHalignment(assignButton, HPos.LEFT);

        // // Dodanie elementów do GridPane
        gridPane.add(titleBox, 0, 0, 2, 1);
        gridPane.add(employeeIdLabel, 0, 1);
        gridPane.add(choiceBox, 1, 1);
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