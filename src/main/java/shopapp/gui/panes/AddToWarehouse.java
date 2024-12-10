package shopapp.gui.panes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AddToWarehouse extends WelcomePanel{
  public AddToWarehouse(Stage stage){
    super(stage);

    ObservableList<String> products = FXCollections.observableArrayList(
                "Laptop",
                "Smartfon",
                "Tablet",
                "Monitor",
                "Klawiatura"
        );

    ComboBox<String> productComboBox = new ComboBox<>(products);

    productComboBox.setEditable(true);
    productComboBox.setPromptText("Wybierz produkt");

    TextField comboBoxEditor = productComboBox.getEditor();

    comboBoxEditor.textProperty().addListener((observable, oldValue, newValue) -> {
        ObservableList<String> filteredItems = FXCollections.observableArrayList();
        for (String item : products) {
            if (item.toLowerCase().startsWith(newValue.toLowerCase())) {
                filteredItems.add(item);
            }
        }
        productComboBox.setItems(filteredItems);

        if (newValue.isEmpty()) {
            productComboBox.setItems(products);
        }
    });

    productComboBox.focusedProperty().addListener((observable, oldValue, newValue) -> {
        if (!newValue) {
            String typedValue = comboBoxEditor.getText();
            if (!products.contains(typedValue)) {
                comboBoxEditor.setText("");
            }
        }
    });

    productComboBox.setEditable(true);
    productComboBox.setPromptText("Wybierz produkt");

    productComboBox.setOnAction(e -> {
        String selectedProduct = productComboBox.getValue();
        System.out.println("Wybrano produkt: " + selectedProduct);
    });

    TextField quantityField = new TextField();
    quantityField.setPromptText("Podaj ilość");

    quantityField.textProperty().addListener((observable, oldValue, newValue) -> {
        if (!newValue.matches("\\d*")) {
            quantityField.setText(newValue.replaceAll("[^\\d]", ""));
        }
    });

    Button addButton = new Button("Dodaj");
    addButton.setOnAction(e -> {
        String selectedProduct = productComboBox.getValue();
        String quantityText = quantityField.getText();

        if (selectedProduct == null || selectedProduct.isEmpty()) {
            System.out.println("Wybierz produkt!");
        } else if (quantityText.isEmpty()) {
            System.out.println("Podaj ilość!");
        } else {
            int quantity = Integer.parseInt(quantityText);
            System.out.println("Dodano: " + selectedProduct + " (ilość: " + quantity + ")");
            quantityField.clear();
        }
    });

    HBox inputRow = new HBox(10, productComboBox, quantityField, addButton);
    inputRow.setStyle("-fx-alignment: center;");

    VBox vbox = new VBox(15, inputRow);
    vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");


    pane.getChildren().add(vbox);
  }
}
