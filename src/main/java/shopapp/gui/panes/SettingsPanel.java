package shopapp.gui.panes;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import shopapp.gui.MainWindow;

public class SettingsPanel extends WelcomePanel{
  public SettingsPanel(Stage stage){
    super(stage);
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

    applyButton.setOnAction(event -> {
      String input1 = emailField.getText();
      String input2 = phoneField.getText();

      System.out.println("Tekst 1: " + input1);
      System.out.println("Tekst 2: " + input2);
    });

    vbox.getChildren().addAll(emailLabel, emailField, phoneLabel, phoneField, applyButton);

    AnchorPane.setTopAnchor(vbox, 0.0);
    AnchorPane.setBottomAnchor(vbox, 0.0);
    AnchorPane.setLeftAnchor(vbox, 0.0);
    AnchorPane.setRightAnchor(vbox, 0.0);
    pane.getChildren().add(vbox);
  }
}
