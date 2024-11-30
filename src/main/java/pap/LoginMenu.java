package pap;

import java.util.ArrayList;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class LoginMenu {
  public void start(ArrayList<User> users) {
    Stage stage = new Stage();
    GridPane gridPane = new GridPane();
    gridPane.setAlignment(Pos.CENTER);
    gridPane.setHgap(10);
    gridPane.setVgap(10);
    gridPane.getStyleClass().add("grid-pane");
    Label usernameLabel = new Label("Login:");
    usernameLabel.getStyleClass().add("label");
    TextField usernameField = new TextField();
    usernameField.getStyleClass().add("text-field");
    Label passwordLabel = new Label("Password:");
    passwordLabel.getStyleClass().add("label");
    PasswordField passwordField = new PasswordField();
    passwordField.getStyleClass().add("text-field");
    Button loginButton = new Button("Sign in");
    loginButton.getStyleClass().add("button");
    Label errorMessage = new Label();
    errorMessage.getStyleClass().add("error-label");
    gridPane.add(usernameLabel, 0, 0);
    gridPane.add(usernameField, 1, 0);
    gridPane.add(passwordLabel, 0, 1);
    gridPane.add(passwordField, 1, 1);
    gridPane.add(loginButton, 1, 2);
    loginButton.setOnAction(event -> {
      String login = usernameField.getText();
      String password = passwordField.getText();
      boolean credentialsFound = false;
      for (User user: users) {
        if (login.equals(user.getLogin()) && password.equals(user.getPassword())){
          credentialsFound = !credentialsFound;
          stage.close();
          MainMenu mainMenu = new MainMenu();
          mainMenu.start(user);
          break;
        }
      }
      if (!credentialsFound){
        errorMessage.setText("Invalid login/password!");
        gridPane.add(errorMessage, 1, 3);
        passwordField.clear();
      }

    });
    Scene loginMenu = new Scene(gridPane, 400, 200);
    loginMenu.getStylesheets().add(getClass().getResource("stylesheets/login_style.css").toExternalForm());
    stage.setScene(loginMenu);
    stage.setResizable(false);
    stage.show();
  }
}
