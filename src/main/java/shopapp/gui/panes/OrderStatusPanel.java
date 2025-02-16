package shopapp.gui.panes;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleFloatProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import shopapp.gui.dialogs.OrderManagementDialog;
import shopapp.model.Order;
import shopapp.service.OrderItemService;
import shopapp.service.OrderService;

import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderStatusPanel extends WelcomePanel {
    private final TableView<Order> orderTableView = new TableView<>();
    private final OrderService orderService = new OrderService();
    private final TextField searchField = new TextField();
    private Map<Order, Float> ordersWithPrice;
    private ObservableList<Order> allOrders;

  public OrderStatusPanel(Stage stage) {
    super(stage);

    searchField.setPromptText("Wyszukaj zamówienie po ID");
    searchField.textProperty().addListener((observable, oldValue, newValue) -> filterOrders(newValue));

    TableColumn<Order, Integer> idCol = new TableColumn<>("Id");
    idCol.setCellValueFactory(cellData ->
        new SimpleIntegerProperty(cellData.getValue().getId()).asObject()
    );

    TableColumn<Order, String> statusCol = new TableColumn<>("Status");
    statusCol.setCellValueFactory(cellData ->
        new SimpleStringProperty(cellData.getValue().getStatus().name())
    );

    TableColumn<Order, Float> totalPriceCol = new TableColumn<>("Suma");
    totalPriceCol.setCellValueFactory(cellData -> {
      Order order = cellData.getValue();
      Float totalPrice = ordersWithPrice.getOrDefault(order, 0.0f);
      return new SimpleFloatProperty(totalPrice).asObject();
    });

    TableColumn<Order, String> clientCol = new TableColumn<>("Klient");
    clientCol.setCellValueFactory(cellData -> {
      Order order = cellData.getValue();
      if (order.getClient() != null) {
        String fullName = order.getClient().getFirstName() + " " + order.getClient().getLastName();
        return new SimpleStringProperty(fullName);
      } else {
        return new SimpleStringProperty("Nieznany klient");
      }
    });

    DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    TableColumn<Order, String> dateCol = new TableColumn<>("Data");
    dateCol.setCellValueFactory(cellData ->
        new SimpleStringProperty(cellData.getValue().getDate().format(format))
    );

    orderTableView.getColumns().addAll(Arrays.asList(idCol, statusCol, totalPriceCol, clientCol, dateCol));

    orderTableView.setRowFactory(tv -> {
    TableRow<Order> row = new TableRow<>();
    row.setOnMouseClicked(event -> {
        if (!row.isEmpty() && event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            Order clickedOrder = row.getItem();
            showOrderDetailsPopup(clickedOrder);
        }
    });
    return row;
    });

    VBox vbox = new VBox(10);
    vbox.getStyleClass().add("vbox");

    VBox.setVgrow(orderTableView, Priority.ALWAYS);
    vbox.getChildren().addAll(searchField, orderTableView);

    allOrders = FXCollections.observableArrayList(orderService.getAllOrders());
    refresh();

    AnchorPane.setTopAnchor(vbox, 0.0);
    AnchorPane.setBottomAnchor(vbox, 0.0);
    AnchorPane.setLeftAnchor(vbox, 0.0);
    AnchorPane.setRightAnchor(vbox, 0.0);

    pane.getChildren().add(vbox);
    }

    private void refresh() {
        allOrders.clear();
        List<Order> orders = orderService.getAllOrders();
        ordersWithPrice = orderService.findAllOrdersWithPrice();
        allOrders.addAll(orders);
        orderTableView.setItems(allOrders);
    }

    private void filterOrders(String searchText) {
        if (searchText.isEmpty()) {
            orderTableView.setItems(allOrders);
        } else {
            try {
                int searchId = Integer.parseInt(searchText);
                List<Order> filteredOrders = allOrders.stream()
                        .filter(order -> order.getId() != null && order.getId() == searchId)
                        .collect(Collectors.toList());

                orderTableView.setItems(FXCollections.observableArrayList(filteredOrders));
            } catch (NumberFormatException e) {
                orderTableView.setItems(FXCollections.observableArrayList());
            }
        }
    }

    private void showOrderDetailsPopup(Order order) {
      OrderManagementDialog orderManagementDialog = new OrderManagementDialog(order);
      orderManagementDialog.show();
      refresh();
    }
}
