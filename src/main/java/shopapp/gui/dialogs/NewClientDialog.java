package shopapp.gui.dialogs;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import shopapp.model.Client;
import shopapp.model.Order;
import shopapp.service.ClientService;
import shopapp.service.OrderService;

public class NewClientDialog {
  // Variables
  private final Order order;

  // Stages
  private final Stage initStage;
  private final Stage newClientStage = new Stage();

  // GridPane
  private final GridPane mainGridPane = new GridPane();

  // Labels
  private final Label firstNameLabel = new Label("Imię:");
  private final Label lastNameLabel = new Label("Nazwisko:");
  private final Label emailLabel = new Label("Email:");
  private final Label phoneNumberLabel = new Label("Numer telefonu:");

  // TextFields
  private final TextField firstNameField = new TextField();
  private final TextField lastNameField = new TextField();
  private final TextField emailField = new TextField();
  private final TextField phoneNumberField = new TextField();

  // Button
  private final Button addButton = new Button("Dodaj");

  // Services
  private final OrderService orderService = new OrderService();
  private final ClientService clientService = new ClientService();

  public NewClientDialog(Order order, Stage stage) {
    this.initStage = stage;
    this.order = order;

    setupNewClientStage();
  }

  public void setupNewClientStage() {
    newClientStage.setTitle("Nowy klient");

    newClientStage.initModality(Modality.WINDOW_MODAL);
    newClientStage.initOwner(initStage);

    setupMainGridPane();

    Scene scene = new Scene(mainGridPane, 400, 300);
    scene.getStylesheets().add(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm());

    newClientStage.setResizable(false);
    newClientStage.setScene(scene);
    newClientStage.showAndWait();
  }

  public void setupMainGridPane() {
    mainGridPane.setPadding(new Insets(20));

    mainGridPane.add(firstNameLabel, 0, 0);
    mainGridPane.add(firstNameField, 1, 0);
    mainGridPane.add(lastNameLabel, 0, 1);
    mainGridPane.add(lastNameField, 1, 1);
    mainGridPane.add(emailLabel, 0, 2);
    mainGridPane.add(emailField, 1, 2);
    mainGridPane.add(phoneNumberLabel, 0, 3);
    mainGridPane.add(phoneNumberField, 1, 3);

    setupAddButton();
    mainGridPane.add(addButton, 1, 4);
  }

  public void setupAddButton() {
    addButton.setOnAction(event -> {
      Client client = new Client(null, firstNameField.getText(), lastNameField.getText(), emailField.getText(), phoneNumberField.getText());
      try {
        clientService.create(client);
        order.setClient(client);
        orderService.update(order);

        newClientStage.close();
      } catch (Exception e) {
        ErrorDialog.showErrorDialog("Error", null, e.getMessage());
      }
    });
  }
}
