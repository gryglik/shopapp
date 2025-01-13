package shopapp.gui.panes;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import shopapp.gui.MainWindow;
import shopapp.service.EmployeeService;

public class SettingsPanel extends WelcomePanel{
  public SettingsPanel(Stage stage){
    super(stage);
    EmployeeService employeeService = new EmployeeService();
    VBox vbox = new VBox(10);
    vbox.getStyleClass().add("vbox");

    TextField emailField = new TextField();
    emailField.setPromptText("Wprowadź e-mail");
    emailField.setText(MainWindow.getEmployee().getEmail());

    Label emailLabel = new Label("E-mail:");
    emailLabel.getStyleClass().add("label");

    TextField phoneField = new TextField();
    phoneField.setPromptText("Wprowadź numer telefonu");
    phoneField.setText(MainWindow.getEmployee().getPhoneNumber());

    Label phoneLabel = new Label("Numer telefonu:");
    phoneLabel.getStyleClass().add("label");

    Button applyButton = new Button("Zastosuj");
    Label statusLabel = new Label();

    applyButton.setOnAction(event -> {
      String email = emailField.getText();
      String phone = phoneField.getText();
      if(email.isEmpty() || phone.isEmpty()){
        statusLabel.setText("Uzupełnij puste pola!");
        statusLabel.setTextFill(Color.RED);
      } else{
        MainWindow.getEmployee().setEmail(email);
        MainWindow.getEmployee().setPhoneNumber(phone);
        employeeService.update(MainWindow.getEmployee());
        statusLabel.setText("Sukces!");
        statusLabel.setTextFill(Color.GREEN);
      }
    });

    vbox.getChildren().addAll(emailLabel, emailField, phoneLabel, phoneField, applyButton, statusLabel);

    AnchorPane.setTopAnchor(vbox, 0.0);
    AnchorPane.setBottomAnchor(vbox, 0.0);
    AnchorPane.setLeftAnchor(vbox, 0.0);
    AnchorPane.setRightAnchor(vbox, 0.0);
    pane.getChildren().add(vbox);
  }
}
