package shopapp.gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import shopapp.exception.EmployeeNotFoundException;
import shopapp.exception.InvalidPasswordException;
import shopapp.model.Employee;
import shopapp.service.EmployeeService;

public class LoginWindow {

  private final Label loginLabel = new Label("Login:");
  private final TextField loginField = new TextField();
  private final Label passwordLabel = new Label("Password:");
  private final PasswordField passwordField = new PasswordField();
  private final Button loginButton = new Button("Sign in");
  private final Label errorLabel = new Label();

  public void start() {
    Stage stage = new Stage();
    GridPane gridPane = createGridPane();

    // Stage setup
    stage.setTitle("shopapp - Login");
    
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
    loginButton.setOnAction(event -> handleLogin());
    passwordField.setOnAction(event -> handleLogin());
    loginField.setOnAction(event -> handleLogin());

    // Scene and stage setup
    Scene loginMenu = new Scene(gridPane, 400, 200);
    loginMenu.getStylesheets().add(getClass().getResource("/stylesheets/LoginWindowStyle.css").toExternalForm());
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

  private void handleLogin() {
    String login = loginField.getText();
    String password = passwordField.getText();
    EmployeeService employeeService = new EmployeeService();

    try {
      System.out.println("Rozpoczynam logowanie...");
      Employee employee = employeeService.authenticate(login, password);
      System.out.println("Zalogowano pomyślnie.");

      Stage stage = (Stage) loginButton.getScene().getWindow();
      stage.close();

      try {
        MainWindow mainWindow = new MainWindow();
        mainWindow.start(employee);
      } catch (Exception mainWindowException) {
        System.out.println("Błąd podczas otwierania głównego okna: " + mainWindowException.getMessage());
      }

    } catch (EmployeeNotFoundException e) {
      System.out.println("Błąd: Nie znaleziono użytkownika");
      errorLabel.setText(e.getMessage());
      passwordField.clear();
    } catch (InvalidPasswordException e) {
      System.out.println("Błąd: Złe hasło");
      errorLabel.setText(e.getMessage());
      passwordField.clear();
    } catch (Exception e) {
      System.out.println("Błąd: Ogólny błąd logowania");
      errorLabel.setText("Authentication failed: " + e.getMessage());
      passwordField.clear();
    }
  }

}
