package shopapp.gui.panes;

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
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
// import lombok.Getter;
import shopapp.model.Employee;
import shopapp.service.EmployeeService;

public class ManagerAdministrationPanel extends WelcomePanel {
    public ManagerAdministrationPanel(Stage stage) {
        super(stage);
        pane.getStyleClass().add("manager-administration-panel");

        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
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
        col2.setPercentWidth(70); // Druga kolumna zajmuje 70% szerokości
        col2.setHgrow(Priority.ALWAYS); // Rozciąganie drugiej kolumny
        gridPane.getColumnConstraints().addAll(col1, col2);

        // VBox z tytułem
        VBox titleBox = new VBox(10);
        Label titleLabel = new Label("Panel administracyjny");
        Separator titleSeparator = new Separator();
        titleBox.getChildren().addAll(titleLabel, titleSeparator);

        // Elementy formularza
        Label employeeIdLabel = new Label("ID pracownika:");
        TextField employeeIdField = new TextField();
        employeeIdField.setPromptText("Podaj ID pracownika");

        Label nameLabel = new Label("Imię i nazwisko:");
        TextField nameField = new TextField();
        nameField.setPromptText("Podaj imię i nazwisko");

        // Separator między polami tekstowymi
        Separator nameFieldSeparator = new Separator();
        nameFieldSeparator.setMaxWidth(Double.MAX_VALUE);




        // RESULTS
        Label resultIdLabel = new Label("ID pracownika:");
        TextField resultIdField = new TextField();
        // resultIdField.setText("098765678");
        resultIdField.setEditable(false);

        Label resultNameLabel = new Label("Imię i nazwisko:");
        TextField resultNameField = new TextField();
        // resultNameField.setText("Jan Kowalski");
        resultNameField.setEditable(false);

        Button searchButton = new Button("Szukaj");

        EmployeeService employeeService = new EmployeeService();
        searchButton.setOnAction(event -> {
            try {
                Integer id = Integer.parseInt(employeeIdField.getText());
                Employee employee = employeeService.getEmployeeByID(id);
                resultIdField.setText(employee.getId().toString());
                resultNameField.setText(employee.getFirstName() + " " + employee.getLastName());
            } catch (NumberFormatException e) {
                resultIdField.setText("Błąd");
                resultNameField.setText("Błąd");
            }
        });


        // Dodanie elementów do GridPane
        gridPane.add(titleBox, 0, 0, 2, 1); // Tytuł zajmuje 2 kolumny
        gridPane.add(employeeIdLabel, 0, 1); // Label w kolumnie 0, wiersz 1
        gridPane.add(employeeIdField, 1, 1); // TextField w kolumnie 1, wiersz 1
        gridPane.add(nameLabel, 0, 2); // Label w kolumnie 0, wiersz 2
        gridPane.add(nameField, 1, 2); // TextField w kolumnie 1, wiersz 2
        gridPane.add(nameFieldSeparator, 0, 3, 2, 1); // Separator zajmuje 2 kolumny
        gridPane.add(resultIdLabel, 0, 4); // Label w kolumnie 0, wiersz 4
        gridPane.add(resultIdField, 1, 4); // TextField w kolumnie 1, wiersz 4
        gridPane.add(resultNameLabel, 0, 5); // Label w kolumnie 0, wiersz 5
        gridPane.add(resultNameField, 1, 5); // TextField w kolumnie 1, wiersz 5
        gridPane.add(searchButton, 1, 6); // Button w kolumnie 1, wiersz 6
        // Rozciąganie TextField
        // GridPane.setHgrow(employeeIdField, Priority.ALWAYS);
        // GridPane.setHgrow(nameField, Priority.ALWAYS);

        // Dodanie GridPane do głównego AnchorPane
        pane.getChildren().add(gridPane);
}
}