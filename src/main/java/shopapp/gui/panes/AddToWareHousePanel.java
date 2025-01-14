package shopapp.gui.panes;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import shopapp.gui.dialogs.ErrorDialog;
import shopapp.service.WarehouseItemService;

public class AddToWareHousePanel extends WelcomePanel {

  private static final String SUCCESS_MESSAGE = "Sukces: Dane zostały dodane.";
  private static final String ERROR_TITLE = "Error";
  private static final String INVALID_DATA_MESSAGE = "Błędne dane";
  private static final String UNEXPECTED_ERROR_MESSAGE = "Wystąpił nieoczekiwany problem.";

  public AddToWareHousePanel(Stage stage) {
    super(stage);

    final Label title = new Label("Dodaj do magazynu");
    title.getStyleClass().add("title");
    TextField idField = createNumericTextField("Podaj id");
    TextField quantityField = createNumericTextField("Podaj ilość");

    WarehouseItemService warehouseService = new WarehouseItemService();
    VBox vbox = createMainVBox(title, idField, quantityField, warehouseService);
    vbox.getStyleClass().add("vbox");
    pane.getChildren().add(vbox);
  }

  private TextField createNumericTextField(String promptText) {
    TextField textField = new TextField();
    textField.setPromptText(promptText);
    textField.textProperty().addListener((observable, oldValue, newValue) -> {
      if (!newValue.matches("\\d*")) {
        textField.setText(newValue.replaceAll("[^\\d]", ""));
      }
    });
    return textField;
  }

  private VBox createMainVBox(Label title, TextField idField, TextField quantityField, WarehouseItemService warehouseService) {
    Label successLabel = new Label(SUCCESS_MESSAGE);
    successLabel.setVisible(false);
    Button addButton = createAddButton(idField, quantityField, warehouseService, successLabel);

    HBox inputRow = new HBox(idField, quantityField, addButton);
    inputRow.getStyleClass().add("hbox");
    VBox vbox = new VBox(title, inputRow, successLabel);
    vbox.getStyleClass().add("vbox");
    return vbox;
  }

  private Button createAddButton(TextField idField, TextField quantityField,
                                 WarehouseItemService warehouseService, Label successLabel) {
    Button addButton = new Button("Dodaj");
    addButton.setOnAction(event -> {
      try {
        int id = Integer.parseInt(idField.getText());
        int quantity = Integer.parseInt(quantityField.getText());

        warehouseService.addById(id, quantity, 1);
        showSuccess(successLabel);

        idField.clear();
        quantityField.clear();
      } catch (IllegalArgumentException ex) {
        ErrorDialog.showErrorDialog(ERROR_TITLE, INVALID_DATA_MESSAGE, "Błąd: " + ex.getMessage());
      } catch (Exception ex) {
        ErrorDialog.showErrorDialog(ERROR_TITLE, INVALID_DATA_MESSAGE, "Błąd: " + UNEXPECTED_ERROR_MESSAGE);
      }
    });
    return addButton;
  }

  private void showSuccess(Label successLabel) {
    successLabel.setVisible(true);
    new Thread(() -> {
      try {
        Thread.sleep(1000);
      } catch (InterruptedException ex) {
        ex.printStackTrace();
      }
      successLabel.setVisible(false);
    }).start();
  }
}
