package shopapp.gui.panes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
// import lombok.Getter;
import shopapp.model.Employee;
import shopapp.model.EmployeeData;
import shopapp.model.Position;
import shopapp.repository.*;
import shopapp.service.EmployeeDataService;
import shopapp.service.EmployeeService;

public class ManagerAdministrationPanel extends WelcomePanel {
    public ManagerAdministrationPanel(Stage stage) {
        super(stage);
        pane.getStyleClass().add("manager-administration-panel");

        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        // Ustawienie rozciągania kolumn
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(30); // Pierwsza kolumna zajmuje 30% szerokości
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(40); // Druga kolumna zajmuje 70% szerokości
        col2.setHgrow(Priority.ALWAYS); // Rozciąganie drugiej kolumny
        ColumnConstraints col3 = new ColumnConstraints();
        col3.setPercentWidth(30);
        gridPane.getColumnConstraints().addAll(col1, col2, col3);

        // VBox z tytułem
        VBox titleBox = new VBox(10);
        Label titleLabel = new Label("Administracja");
        titleLabel.getStyleClass().add("title");
        Separator titleSeparator = new Separator();
        titleBox.getChildren().addAll(titleLabel, titleSeparator);

        Label nameLabel = new Label("Imię i nazwisko:");
        // TextField nameField = new TextField();
        EmployeeService emplRep = new EmployeeService();
        ObservableList<Employee> employees = FXCollections.observableArrayList(emplRep.getAllEmployees());
        ChoiceBox<Employee> chooseEmployeeBox = new ChoiceBox<>(employees);


        // RESULTS
        Label resultIdLabel = new Label("ID pracownika:");
        TextField resultIdField = new TextField();
        resultIdField.setEditable(false);

        Label resultEmailLabel = new Label("Email:");
        TextField resultEmailField = new TextField();
        resultEmailField.setEditable(false);

        Label resultPositionLabel = new Label("Stanowisko:");
        TextField resultPositionField = new TextField();
        resultPositionField.setEditable(false);

        Label resultSalaryLabel = new Label("Wynagrodzenie:");
        TextField resultSalaryField = new TextField();
        resultSalaryField.setEditable(false);

        Label resultAddressLabel = new Label("Adres:");
        TextField resultAddressField = new TextField();
        resultAddressField.setEditable(false);

        Button searchButton = new Button("Szukaj");

        searchButton.setOnAction(event -> {
            try {
                Employee selectedEmployee = chooseEmployeeBox.getValue();
                Employee employee = selectedEmployee;
                resultIdField.setText(employee.getId().toString());
                resultEmailField.setText(employee.getEmail());

                resultPositionField.setText(employee.getPosition().getName());

                EmployeeDataService eds = new EmployeeDataService();
                EmployeeData eData = eds.getEmployeeData(employee);
                resultSalaryField.setText(eData.getSalary().toString());
                resultAddressField.setText(eData.getAddress().fullAddresText());

            } catch (NumberFormatException e) {
                resultIdField.setText("Błąd");
            }
        });

        gridPane.add(titleBox, 0, 0, 3, 1);
        gridPane.add(nameLabel, 0, 1);
        gridPane.add(chooseEmployeeBox, 1, 1);
        gridPane.add(searchButton, 2, 1);
        gridPane.add(resultIdLabel, 0, 2);
        gridPane.add(resultIdField, 1, 2, 2, 1);
        gridPane.add(resultEmailLabel, 0, 3);
        gridPane.add(resultEmailField, 1, 3, 2, 1);
        gridPane.add(resultPositionLabel, 0, 4);
        gridPane.add(resultPositionField, 1, 4, 2, 1);
        gridPane.add(resultSalaryLabel, 0, 5);
        gridPane.add(resultSalaryField, 1, 5, 2, 1);
        gridPane.add(resultAddressLabel, 0, 6);
        gridPane.add(resultAddressField, 1, 6, 2, 1);

        VBox vbox = new VBox(gridPane);
        AnchorPane.setTopAnchor(vbox, 0.0);
        AnchorPane.setBottomAnchor(vbox, 0.0);
        AnchorPane.setLeftAnchor(vbox, 0.0);
        AnchorPane.setRightAnchor(vbox, 0.0);
        vbox.getStyleClass().add("vbox");

        pane.getChildren().add(vbox);
}
}