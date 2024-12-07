package shopapp.gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import shopapp.model.User;
import shopapp.service.UserService;

public class LoginWindow {
  public void start() {
    Stage stage = new Stage();
    GridPane gridPane = createGridPane();

    // UI components
    Label usernameLabel = new Label("Login:");
    TextField usernameField = new TextField();
    Label passwordLabel = new Label("Password:");
    PasswordField passwordField = new PasswordField();
    Button loginButton = new Button("Sign in");
    Label errorLabel = new Label();

    // Layout setup
    gridPane.add(usernameLabel, 0, 0);
    gridPane.add(usernameField, 1, 0);
    gridPane.add(passwordLabel, 0, 1);
    gridPane.add(passwordField, 1, 1);
    gridPane.add(loginButton, 1, 2);
    gridPane.add(errorLabel, 1, 3);

    loginButton.getStyleClass().add("login-button");
    errorLabel.getStyleClass().add("error-label");

    // Event handling
    loginButton.setOnAction(event -> handleLogin(usernameField, passwordField, errorLabel, stage));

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

  private void handleLogin(TextField usernameField,
    TextField passwordField, Label errorLabel, Stage stage) {
      String login = usernameField.getText();
      String password = passwordField.getText();
      UserService userService = new UserService();

      try {
        User user = userService.authenticate(login, password);
        stage.close();
        MainWindow mainWindow = new MainWindow();
        mainWindow.start(user);
      } catch (Exception e) {
        errorLabel.setText(e.getMessage());
        passwordField.clear();
      }
    }
}