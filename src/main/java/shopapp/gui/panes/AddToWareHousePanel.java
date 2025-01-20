package shopapp.gui.panes;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import shopapp.gui.dialogs.ErrorDialog;
import shopapp.model.Item;
import shopapp.service.ItemService;
import shopapp.service.WarehouseItemService;

public class AddToWareHousePanel extends WelcomePanel {

  private static final String SUCCESS_MESSAGE = "Sukces: Dane zostały dodane.";
  private static final String ERROR_TITLE = "Error";
  private static final String INVALID_DATA_MESSAGE = "Błędne dane";
  private static final String UNEXPECTED_ERROR_MESSAGE = "Wystąpił nieoczekiwany problem.";
  private final GridPane infoPane = new GridPane();
  private final TextField searchField = new TextField();
  private final TextField quantityField = new TextField();
  private final Label nameField = new Label();
  private final Label priceField = new Label();
  private final Label colourField = new Label();
  private final ItemService itemService = new ItemService();
  private final WarehouseItemService warehouseItemService = new WarehouseItemService();

  public AddToWareHousePanel(Stage stage) {
    super(stage);

    final Label title = new Label("Dodaj do magazynu");
    title.getStyleClass().add("title");
    createSearchField();
    createQuantityField();
    createInfoPane();

    VBox vbox = createMainVBox(title);
    vbox.getStyleClass().add("vbox");
    pane.getChildren().add(vbox);
  }

  private void createQuantityField() {
    quantityField.setPromptText("Podaj ilość");
    quantityField.textProperty().addListener((observable, oldValue, newValue) -> {
      if (!newValue.matches("\\d*")) {
        quantityField.setText(newValue.replaceAll("[^\\d]", ""));
      }
    });
  }

  private void createSearchField() {
    searchField.setPromptText("Podaj id lub nazwę");
    searchField.setOnKeyReleased(event -> {
      Item searchedItem = itemService.getComplexSearch(searchField.getText());
      nameField.setText(searchedItem != null ? searchedItem.getName() : "");
      priceField.setText(searchedItem != null ? searchedItem.getPrice().toString() : "");
      colourField.setText(searchedItem != null ? searchedItem.getColour() : "");
      infoPane.setVisible(searchedItem != null);
    });
  }

  private VBox createMainVBox(Label title) {
    Label successLabel = new Label(SUCCESS_MESSAGE);
    successLabel.setVisible(false);
    Button addButton = createAddButton(searchField, quantityField, successLabel);

    HBox inputRow = new HBox(searchField, quantityField, addButton);
    inputRow.getStyleClass().add("hbox");
    VBox vbox = new VBox(title, inputRow, successLabel, infoPane);
    vbox.getStyleClass().add("vbox");
    return vbox;
  }

  private Button createAddButton(TextField idField, TextField quantityField, Label successLabel) {
    Button addButton = new Button("Dodaj");
    addButton.setOnAction(event -> {
      try {
        Item searchedItem = itemService.getComplexSearch(searchField.getText());
        int quantity = Integer.parseInt(quantityField.getText());

        warehouseItemService.addById(searchedItem, quantity, 1);
        showSuccess(successLabel);

        idField.clear();
        quantityField.clear();
        infoPane.setVisible(false);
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
    successLabel.setStyle("-fx-text-fill: #285c28;");
    new Thread(() -> {
      try {
        Thread.sleep(2500);
      } catch (InterruptedException ex) {
        ex.printStackTrace();
      }
      successLabel.setVisible(false);
    }).start();
  }

  private void createInfoPane() {
    infoPane.setHgap(20);
    infoPane.setVgap(10);

    Label nameLabel = new Label("Nazwa:");
    Label priceLabel = new Label("Cena:");
    Label colourLabel = new Label("Kolor:");

    infoPane.add(nameLabel, 0, 0);
    infoPane.add(nameField, 1, 0);
    infoPane.add(priceLabel, 0, 1);
    infoPane.add(priceField, 1, 1);
    infoPane.add(colourLabel, 0, 2);
    infoPane.add(colourField, 1, 2);

    infoPane.setVisible(false);
  }
}
