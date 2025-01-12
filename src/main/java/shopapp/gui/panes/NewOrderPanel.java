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
  private Order newOrder;
  private Label newOrderLabel;

  public NewOrderPanel(Stage stage) {
    super(stage);
    orderService = new OrderService();
    orderItemService = new OrderItemService();
    newOrder = createNewOrder();

    VBox mainBox = createMainBox();
    pane.getChildren().addAll(mainBox);
  }

  private Order createNewOrder() {
    Order order = new Order(null, null, MainWindow.getEmployee());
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

    newOrderLabel = new Label("Nowe Zamówienie" + " nr " + newOrder.getId());
    HBox orderBox = createOrderBox();
    HBox orderButtonsBox = createOrderButtonsBox();
    refresh();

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

    VBox.setVgrow(orderTableView, Priority.ALWAYS);
    HBox.setHgrow(orderTableView, Priority.ALWAYS);
    orderBox.getChildren().addAll(orderTableView);
    return orderBox;
  }

  private void refresh() {
    orderTableView.getItems().clear();
    orderTableView.getItems().addAll(orderItemService.getOrderItemsByOrder(newOrder));
    newOrderLabel.setText("Nowe Zamówienie" + " nr " + newOrder.getId());
  }

  private HBox createOrderButtonsBox() {
    HBox orderButtonsBox = new HBox();
    orderButtonsBox.setSpacing(10);

    Button addButton = new Button("Dodaj produkt");
    Button cancelButton = new Button("Anuluj zamówienie");
    Button makeButton = new Button("Złóż zamówienie");
    Label successLabel = new Label("Zamówienie zostało złożone.");

    addButton.setOnAction(event -> {
        new AddOrderItemDialog(newOrder, stage);
        refresh();
      });

    cancelButton.setOnAction(event -> {
        newOrder.setStatus(Order.OrderStatus.CANCELLED);
        try {
          orderService.update(newOrder);
          newOrder = createNewOrder();
          refresh();
        } catch (Exception e) {
          ErrorDialog.showErrorDialog("Error", "Zmiana statusu zamówienia: ", e.getMessage());
        }
      });

    makeButton.setOnAction(event -> {
        newOrder.setStatus(Order.OrderStatus.PROCESSING);
        try {
          orderService.update(newOrder);
          showSuccessLabel(successLabel);
          newOrder = createNewOrder();
          refresh();
        } catch (Exception e) {
          ErrorDialog.showErrorDialog("Error", "Zmiana statusu zamówienia: ", e.getMessage());
        }
      });

    successLabel.setVisible(false);
    HBox.setHgrow(successLabel, Priority.ALWAYS);
    
    orderButtonsBox.getChildren().addAll(addButton, cancelButton, successLabel, makeButton);
    return orderButtonsBox;
  }

  private void showSuccessLabel(Label successLabel) {
    successLabel.setVisible(true);
    new Thread(() -> {
      try {
        Thread.sleep(5000);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
      successLabel.setVisible(false);
    }).start();
  }
}
