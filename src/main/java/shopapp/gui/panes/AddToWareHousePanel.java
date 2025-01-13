package shopapp.gui.panes;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import shopapp.gui.dialogs.ErrorDialog;
import shopapp.service.WarehouseItemService;

public class AddToWareHousePanel extends WelcomePanel{
  public AddToWareHousePanel(Stage stage){
    super(stage);
    WarehouseItemService warehouseService = new WarehouseItemService();

    TextField idField = new TextField();
    idField.setPromptText("Podaj id");

    TextField quantityField = new TextField();
    quantityField.setPromptText("Podaj ilość");

    quantityField.textProperty().addListener((observable, oldValue, newValue) -> {
        if (!newValue.matches("\\d*")) {
            quantityField.setText(newValue.replaceAll("[^\\d]", ""));
        }
    });

    VBox vbox = getVBox(idField, quantityField, warehouseService);


    pane.getChildren().add(vbox);
  }

  private static VBox getVBox(TextField idField, TextField quantityField, WarehouseItemService warehouseService) {
    Label messageLabel = new Label();

    Button addButton = new Button("Dodaj");
    addButton.setOnAction(e -> {
      try {
        int id = Integer.parseInt(idField.getText());
        int quantity = Integer.parseInt(quantityField.getText());

        warehouseService.addById(id, quantity, 1);
        messageLabel.setText("Sukces: Dane zostały dodane.");
        messageLabel.setStyle("-fx-text-fill: green;");

        idField.clear();
        quantityField.clear();

      } catch (IllegalArgumentException ex) {
        ErrorDialog.showErrorDialog(
            "Error",
            "Błędne dane",
            "Błąd: "+ ex.getMessage());
      } catch (Exception ex) {
        ErrorDialog.showErrorDialog(
            "Error",
            "Błędne dane",
            "\"Błąd: \" Wystąpił nieoczekiwany problem.");
      }

    });


    HBox inputRow = new HBox(10, idField, quantityField, addButton);
    inputRow.setStyle("-fx-alignment: center;");

    VBox vbox = new VBox(15, inputRow, messageLabel);
    vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
    return vbox;
  }
}
