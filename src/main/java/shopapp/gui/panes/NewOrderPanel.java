package shopapp.gui.panes;

import shopapp.gui.MainWindow;
import shopapp.gui.dialogs.AddOrderItemDialog;
import shopapp.gui.dialogs.ErrorDialog;
import shopapp.model.Order;
import shopapp.model.OrderItem;
import shopapp.service.OrderItemService;
import shopapp.service.OrderService;

import java.util.Arrays;

import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class NewOrderPanel extends WelcomePanel {
  private final TableView<OrderItem> orderTableView = new TableView<>();
  private final OrderService orderService;
  private final OrderItemService orderItemService;
  private final Order newOrder;

  public NewOrderPanel(Stage stage) {
    super(stage);
    orderService = new OrderService();
    orderItemService = new OrderItemService();
    newOrder = createNewOrder();

    VBox mainBox = createMainBox();
    pane.getChildren().addAll(mainBox);
  }

  private Order createNewOrder() {
    Order order = new Order(null, MainWindow.getEmployee());
    try {
      orderService.create(order);
    } catch (Exception e) {
      ErrorDialog.showErrorDialog("Error", null, e.getMessage());
    }
    return order;
  }

  private VBox createMainBox() {
    VBox mainBox = new VBox();
    mainBox.setSpacing(10);
    mainBox.setPadding(new Insets(10));
    mainBox.prefWidthProperty().bind(pane.widthProperty());
    mainBox.prefHeightProperty().bind(pane.heightProperty());

    Label newOrderLabel = new Label("Nowe Zamówienie");
    HBox orderBox = createOrderBox();
    VBox orderButtonsBox = createOrderButtonsBox();

    mainBox.getChildren().addAll(newOrderLabel, orderBox, orderButtonsBox);
    return mainBox;
  }

  private HBox createOrderBox() {
    HBox orderBox = new HBox();

    TableColumn<OrderItem, String> nameCol = new TableColumn<>("Nazwa");
    nameCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getItem().getName()));

    TableColumn<OrderItem, String> colourCol = new TableColumn<>("Kolor");
    colourCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getItem().getColour()));

    TableColumn<OrderItem, Integer> quantityCol = new TableColumn<>("Ilość");
    quantityCol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getQuantity()).asObject());

    TableColumn<OrderItem, Float> priceCol = new TableColumn<>("Cena");
    priceCol.setCellValueFactory(cellData -> new SimpleFloatProperty(cellData.getValue().getItem().getPrice()).asObject());

    orderTableView.getColumns().addAll(Arrays.asList(nameCol, colourCol, quantityCol, priceCol));
    refreshOrderTable();

    VBox.setVgrow(orderTableView, Priority.ALWAYS);
    HBox.setHgrow(orderTableView, Priority.ALWAYS);
    orderBox.getChildren().addAll(orderTableView);
    return orderBox;
  }

  private void refreshOrderTable() {
    orderTableView.getItems().clear();
    orderTableView.getItems().addAll(orderItemService.getOrderItemsByOrder(newOrder));
  }

  private VBox createOrderButtonsBox() {
    VBox orderButtonsBox = new VBox();
    orderButtonsBox.setSpacing(10);
    Button addButton = new Button("Dodaj produkt");
    addButton.setOnAction(event -> {
        new AddOrderItemDialog(newOrder, stage);
        refreshOrderTable();
      });
    orderButtonsBox.getChildren().add(addButton);
    return orderButtonsBox;
  }
}
