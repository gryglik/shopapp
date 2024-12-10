package shopapp.gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import shopapp.model.Employee;
import shopapp.service.EmployeeService;

public class LoginWindow {
  public void start() {
    Stage stage = new Stage();
    GridPane gridPane = createGridPane();

    // UI components
    Label loginLabel = new Label("Login:");
    TextField loginField = new TextField();
    Label passwordLabel = new Label("Password:");
    PasswordField passwordField = new PasswordField();
    Button loginButton = new Button("Sign in");
    Label errorLabel = new Label();

    // Layout setup
    gridPane.add(loginLabel, 0, 0);
    gridPane.add(loginField, 1, 0);
    gridPane.add(passwordLabel, 0, 1);
    gridPane.add(passwordField, 1, 1);
    gridPane.add(loginButton, 1, 2);
    gridPane.add(errorLabel, 1, 3);

    loginButton.getStyleClass().add("login-button");
    errorLabel.getStyleClass().add("error-label");

    // Event handling
    loginButton.setOnAction(event -> handleLogin(loginField, passwordField, errorLabel, stage));
    passwordField.setOnAction(event -> handleLogin(loginField, passwordField, errorLabel, stage));
    loginField.setOnAction(event -> handleLogin(loginField, passwordField, errorLabel, stage));

    // Scene and stage setup
    Scene loginMenu = new Scene(gridPane, 400, 200);
    loginMenu.getStylesheets().addAll(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm(),
      getClass().getResource("/stylesheets/LoginWindowStyle.css").toExternalForm());
    stage.setScene(loginMenu);
    stage.setResizable(false);
    stage.show();
  }

  private GridPane createGridPane() {
      GridPane gridPane = new GridPane();
      gridPane.setAlignment(Pos.CENTER);
      gridPane.setHgap(10);
      gridPane.setVgap(10);
      gridPane.getStyleClass().add("grid-pane");
      return gridPane;
  }

  private void handleLogin(TextField employeenameField,
    TextField passwordField, Label errorLabel, Stage stage) {
      String login = employeenameField.getText();
      String password = passwordField.getText();
      EmployeeService employeeService = new EmployeeService();

      try {
        Employee employee = employeeService.authenticate(login, password);
        stage.close();
        MainWindow mainWindow = new MainWindow();
        mainWindow.start(employee);
      } catch (Exception e) {
        errorLabel.setText(e.getMessage());
        passwordField.clear();
      }
    }
}