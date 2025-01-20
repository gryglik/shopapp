package shopapp.gui.dialogs;

import shopapp.model.Item;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import shopapp.model.Order;
import shopapp.model.OrderItem;
import shopapp.service.ItemService;
import shopapp.service.OrderItemService;

public class AddOrderItemDialog {
  private final ItemService itemService = new ItemService();
  private final OrderItemService orderItemService = new OrderItemService();

  public AddOrderItemDialog(Order order, Stage stage) {
    Stage newOrderItemStage = new Stage();
    newOrderItemStage.setTitle("Dodaj produkt");

    newOrderItemStage.initModality(Modality.APPLICATION_MODAL);
    newOrderItemStage.initOwner(stage);

    GridPane mainGridPane = createMainGridPane(newOrderItemStage, order);

    Scene scene = new Scene(mainGridPane, 400, 300);
    scene.getStylesheets().add(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm());
    newOrderItemStage.setResizable(false);
    newOrderItemStage.setScene(scene);
    newOrderItemStage.showAndWait();
  }

  private GridPane createMainGridPane(Stage newOrderItemStage, Order order) {
    GridPane mainGridPane = new GridPane();
    mainGridPane.setPadding(new Insets(10));
    mainGridPane.setHgap(20);
    mainGridPane.setVgap(10);

    Label searchLabel = new Label("Wyszukaj produkt:");
    TextField searchField = new TextField();

    Label nameLabel = new Label("Nazwa:");
    Label nameField = new Label();

    Label priceLabel = new Label("Cena:");
    Label priceField = new Label();

    Label colourLabel = new Label("Kolor:");
    Label colourField = new Label();

    Label quantityLabel = new Label("Ilość:");
    TextField quantityField = new TextField();

    Button addButton = new Button("Dodaj");

    mainGridPane.add(searchLabel, 0, 0);
    mainGridPane.add(searchField, 1, 0);
    mainGridPane.add(nameLabel, 0, 1);
    mainGridPane.add(nameField, 1, 1);
    mainGridPane.add(priceLabel, 0, 2);
    mainGridPane.add(priceField, 1, 2);
    mainGridPane.add(colourLabel, 0, 3);
    mainGridPane.add(colourField, 1, 3);
    mainGridPane.add(quantityLabel, 0, 4);
    mainGridPane.add(quantityField, 1, 4);
    mainGridPane.add(addButton, 1, 5);

    setupSearchField(searchField, nameField, priceField, colourField);
    setupAddButton(addButton, searchField, quantityField, order, newOrderItemStage);

    return mainGridPane;
  }

  private void setupSearchField(TextField searchField, Label nameField, Label priceField, Label colourField) {
    searchField.setOnKeyReleased(event -> {
      Item searchedItem = itemService.getComplexSearch(searchField.getText());
      nameField.setText(searchedItem != null ? searchedItem.getName() : "");
      priceField.setText(searchedItem != null ? searchedItem.getPrice().toString() : "");
      colourField.setText(searchedItem != null ? searchedItem.getColour() : "");
    });
  }

  private void setupAddButton(Button addButton, TextField searchField, TextField quantityField, Order order, Stage newOrderItemStage) {
    addButton.setOnAction(event -> {
      Item item = itemService.getComplexSearch(searchField.getText());
      if (item == null) {
        ErrorDialog.showErrorDialog(
          "Error",
          "Nie znaleziono produktu",
          "Nie znaleziono produktu o podanej nazwie lub ID: " + searchField.getText());
      } else {
        try {
          OrderItem orderItem = new OrderItem(null,
            Integer.parseInt(quantityField.getText()),
            item,
            order);
          orderItemService.create(orderItem);
          newOrderItemStage.close();
        } catch (Exception e) {
          ErrorDialog.showErrorDialog(
            "Error",
            "Nie udało się dodać produktu do zamówienia",
            "Nie udało się dodać produktu do zamówienia: " + e.getMessage());
        }
      }
    });
  }
}
