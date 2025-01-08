package shopapp.gui.panes;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import shopapp.repository.WarehouseItemRepository;

public class AddToWareHousePanel extends WelcomePanel{
  public AddToWareHousePanel(Stage stage){
    super(stage);
    WarehouseItemRepository warehouseRepository = new WarehouseItemRepository();

    TextField idField = new TextField();
    idField.setPromptText("Podaj id");

    TextField quantityField = new TextField();
    quantityField.setPromptText("Podaj ilość");

    quantityField.textProperty().addListener((observable, oldValue, newValue) -> {
        if (!newValue.matches("\\d*")) {
            quantityField.setText(newValue.replaceAll("[^\\d]", ""));
        }
    });

    Button addButton = new Button("Dodaj");
    addButton.setOnAction(e -> {
      try {
        int id = Integer.parseInt(idField.getText());
        int quantity = Integer.parseInt(quantityField.getText());

        warehouseRepository.addById(id, quantity, 1);
        System.out.println("Sukces");
      } catch (NumberFormatException ex) {
        System.out.println("Błąd: Nieprawidłowe dane. Upewnij się, że wprowadziłeś liczby.");
      }

    });

    HBox inputRow = new HBox(10, idField, quantityField, addButton);
    inputRow.setStyle("-fx-alignment: center;");

    VBox vbox = new VBox(15, inputRow);
    vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");


    pane.getChildren().add(vbox);
  }
}
