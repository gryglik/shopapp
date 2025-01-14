package shopapp.gui.dialogs;

import java.util.List;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import shopapp.model.Address;
import shopapp.model.Delivery;
import shopapp.model.Order;
import shopapp.model.Warehouse;
import shopapp.service.AddressService;
import shopapp.service.DeliveryService;
import shopapp.service.OrderService;
import shopapp.service.WarehouseService;

public class NewDeliveryDialog {
  // Variables
  private final Order order;

  // Stages
  private final Stage initStage;
  private final Stage newDeliveryStage = new Stage();

  // GridPane
  private final GridPane mainGridPane = new GridPane();

  // ChoiceBox
  private final ChoiceBox<String> typeChoiceBox = new ChoiceBox<>();
  private final ChoiceBox<String> warehouseChoiceBox = new ChoiceBox<>();

  // Labels
  private final Label typeLabel = new Label("Typ dostawy:");
  private final Label addressLabel = new Label("Adres:");
  private final Label streetLabel = new Label("Ulica:");
  private final Label cityLabel = new Label("Miasto:");
  private final Label zipCodeLabel = new Label("Kod pocztowy:");

  // TextFields
  private final TextField streetField = new TextField();
  private final TextField cityField = new TextField();
  private final TextField zipCodeField = new TextField();

  // Button
  private final Button addButton = new Button();

  // Services
  private final WarehouseService warehouseService = new WarehouseService();
  private final AddressService addressService = new AddressService();
  private final DeliveryService deliveryService = new DeliveryService();
  private final OrderService orderService = new OrderService();

  public NewDeliveryDialog(Order order, Stage stage) {
    initStage = stage;
    this.order = order;

    setupNewDeliveryStage();
  }

  public void setupNewDeliveryStage() {
    newDeliveryStage.setTitle("Dodaj dostawę");

    newDeliveryStage.initModality(Modality.APPLICATION_MODAL);
    newDeliveryStage.initOwner(initStage);

    setupMainGridPane();

    Scene scene = new Scene(mainGridPane, 400, 300);
    scene.getStylesheets().add(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm());
    newDeliveryStage.setResizable(false);
    newDeliveryStage.setScene(scene);
    newDeliveryStage.showAndWait();
  }

  public void setupMainGridPane() {
    mainGridPane.setPadding(new Insets(10));
    mainGridPane.setHgap(20);
    mainGridPane.setVgap(10);

    mainGridPane.add(typeLabel, 0, 0);
    mainGridPane.add(addressLabel, 0, 3);
    mainGridPane.add(streetLabel, 0, 4);
    mainGridPane.add(cityLabel, 0, 5);
    mainGridPane.add(zipCodeLabel, 0, 6);

    setupWarehouseChoiceBox();
    setupTypeChoiceBox();
    mainGridPane.add(typeChoiceBox, 1, 0);
    mainGridPane.add(warehouseChoiceBox, 1, 1);

    setupFields();
    mainGridPane.add(streetField, 1, 4);
    mainGridPane.add(cityField, 1, 5);
    mainGridPane.add(zipCodeField, 1, 6);

    setupAddButton();
    mainGridPane.add(addButton, 1, 7);
  }

  public void setupTypeChoiceBox() {
    typeChoiceBox.getItems().addAll(Delivery.DeliveryType.COURIER.toString(), Delivery.DeliveryType.PICKUP.toString());
    typeChoiceBox.getSelectionModel().selectFirst();

    typeChoiceBox.setOnAction(event -> {
      if (typeChoiceBox.getValue().equals(Delivery.DeliveryType.COURIER.toString())) {
        warehouseChoiceBox.setDisable(true);
        warehouseChoiceBox.setValue(null);

        streetField.setDisable(false);
        streetField.setText(null);

        cityField.setDisable(false);
        cityField.setText(null);

        zipCodeField.setDisable(false);
        zipCodeField.setText(null);
      } else {
        warehouseChoiceBox.setDisable(false);
        if (!warehouseChoiceBox.getItems().isEmpty()) {
          warehouseChoiceBox.getSelectionModel().selectFirst();
        }
        streetField.setDisable(true);
        cityField.setDisable(true);
        zipCodeField.setDisable(true);
      }
    });
  }

  public void setupWarehouseChoiceBox() {
    warehouseChoiceBox.setDisable(true);
    warehouseChoiceBox.setValue(null);

    // todo: try - catch
    List<Warehouse> warehouses = warehouseService.getAllWarehouses();
    warehouseChoiceBox.setUserData(warehouses);
    for (Warehouse warehouse : warehouses) {
      warehouseChoiceBox.getItems().add(warehouse.getName());
    }

    warehouseChoiceBox.setOnAction(event -> {
      if (!warehouseChoiceBox.getSelectionModel().isEmpty()) {
        Warehouse warehouse = warehouses.get(warehouseChoiceBox.getSelectionModel().getSelectedIndex());
        Address address = warehouse.getAddress();

        streetField.setText(address.getStreet());
        cityField.setText(address.getCity());
        zipCodeField.setText(address.getZipCode());
      }
    });
  }

  public void setupFields() {
    streetField.setPromptText("Wpisz ulicę");
    cityField.setPromptText("Wpisz miasto");
    zipCodeField.setPromptText("Wpisz kod pocztowy");
  }

  public void setupAddButton() {
    addButton.setText("Dodaj");

    addButton.setOnAction(event -> {
      try {
        Delivery.DeliveryType type = Delivery.DeliveryType.valueOf(typeChoiceBox.getValue());
        Delivery delivery = new Delivery();

        if (type == Delivery.DeliveryType.COURIER) {
          Address address = new Address(null, streetField.getText(), cityField.getText(), zipCodeField.getText());
          addressService.create(address);

          delivery.setType(type);
          delivery.setAddress(address);
          deliveryService.create(delivery);

          order.setDelivery(delivery);
          orderService.update(order);

          newDeliveryStage.close();
        } else {
          Warehouse warehouse = warehouseService.getAllWarehouses().get(warehouseChoiceBox.getSelectionModel().getSelectedIndex());

          delivery.setType(type);
          delivery.setAddress(warehouse.getAddress());
          deliveryService.create(delivery);

          order.setDelivery(delivery);
          orderService.update(order);

          newDeliveryStage.close();
        }
      } catch (Exception e) {
        ErrorDialog.showErrorDialog("Błąd", "Nie udało się dodać dostawy", "Spróbuj ponownie");
      }
    });
  }
}
