package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import shopapp.gui.MainWindow;
import shopapp.gui.dialogs.AddOrderItemDialog;
import shopapp.gui.dialogs.ErrorDialog;
import shopapp.gui.dialogs.NewDeliveryDialog;
import shopapp.gui.views.OrderItemsTableView;
import shopapp.model.Order;
import shopapp.service.OrderItemService;
import shopapp.service.OrderService;

public class NewOrderPanel extends WelcomePanel {
  // Services
  private final OrderService orderService;
  private final OrderItemService orderItemService;

  // Variables
  private Order newOrder;

  // Boxes
  private final VBox mainBox = new VBox();
  private final HBox orderBox = new HBox();
  private final VBox sideBox = new VBox();
  private final GridPane summaryBox = new GridPane();
  private final HBox bottomButtonBox = new HBox();

  // Table view
  private final OrderItemsTableView orderItemsTableView = new OrderItemsTableView();

  // Labels
  private final Label newOrderLabel = new Label();
  private final Label deliveryLabel = new Label();
  private final Label deliveryTypeLabel = new Label();
  private final Label deliveryTypeValueLabel = new Label();
  private final Label streetLabel = new Label();
  private final Label streetValueLabel = new Label();
  private final Label cityLabel = new Label();
  private final Label cityValueLabel = new Label();
  private final Label zipCodeLabel = new Label();
  private final Label zipCodeValueLabel = new Label();
  private final Label summaryLabel = new Label();
  private final Label totalLabel = new Label();
  private final Label totalValueLabel = new Label();
  private final Label statusLabel = new Label();
  private final Label statusValueLabel = new Label();
  private final Label successLabel = new Label();

  // Buttons
  private final Button deliveryButton = new Button();
  private final Button addButton = new Button();
  private final Button cancelButton = new Button();
  private final Button makeButton = new Button();

  // Spacers
  private final Region spacer1 = new Region();
  private final Region spacer2 = new Region();

  public NewOrderPanel(Stage stage) {
    super(stage);
    orderService = new OrderService();
    orderItemService = new OrderItemService();

    setupMainBox();
    createNewOrder();
    refresh();

    pane.getChildren().addAll(mainBox);
  }

  private void createNewOrder() {
    Order order = new Order(null, null, MainWindow.getEmployee(), null);
    try {
      orderService.create(order);
    } catch (Exception e) {
      ErrorDialog.showErrorDialog("Error", null, e.getMessage());
    }
    newOrder = order;
  }

  private void setupMainBox() {
    mainBox.setSpacing(10);
    mainBox.setPadding(new Insets(10));
    mainBox.prefWidthProperty().bind(pane.widthProperty());
    mainBox.prefHeightProperty().bind(pane.heightProperty());

    setupOrderBox();
    setupBottomButtonsBox();

    mainBox.getChildren().addAll(newOrderLabel, orderBox, bottomButtonBox);
  }

  private void setupOrderBox() {
    orderBox.setSpacing(10);
    HBox.setHgrow(orderItemsTableView, Priority.SOMETIMES);
    setupSideBox();
    orderBox.getChildren().addAll(orderItemsTableView, sideBox);
  }

  private void setupSideBox() {
    sideBox.setSpacing(10);

    deliveryButton.setText("Wybierz miejsce dostawy");
    deliveryButton.setOnAction(event -> {
      new NewDeliveryDialog(newOrder, stage);
      refresh();
    });
    VBox.setVgrow(spacer2, Priority.ALWAYS);
    setupSummaryBox();

    sideBox.setPrefWidth(summaryBox.getPrefWidth());
    deliveryButton.setMaxWidth(Double.MAX_VALUE);
    HBox.setHgrow(deliveryButton, Priority.ALWAYS);

    sideBox.getChildren().addAll(spacer2, deliveryButton, summaryBox);
  }

  private void setupSummaryBox() {
    summaryBox.setVgap(5);

    deliveryLabel.setText("Dostawa:");
    deliveryLabel.getStyleClass().add("label-bold");

    deliveryTypeLabel.setText("Typ:");

    streetLabel.setText("Ulica:");

    cityLabel.setText("Miasto:");

    zipCodeLabel.setText("Kod pocztowy:");

    summaryLabel.setText("Podsumowanie zamówienia:");
    summaryLabel.getStyleClass().add("label-bold");

    totalLabel.setText("Suma:");

    statusLabel.setText("Status:");

    summaryBox.add(deliveryLabel, 0, 0);
    summaryBox.add(deliveryTypeLabel, 0, 1);
    summaryBox.add(deliveryTypeValueLabel, 1, 1);
    summaryBox.add(streetLabel, 0, 2);
    summaryBox.add(streetValueLabel, 1, 2);
    summaryBox.add(cityLabel, 0, 3);
    summaryBox.add(cityValueLabel, 1, 3);
    summaryBox.add(zipCodeLabel, 0, 4);
    summaryBox.add(zipCodeValueLabel, 1, 4);
    summaryBox.add(summaryLabel, 0, 6);
    summaryBox.add(totalLabel, 0, 7);
    summaryBox.add(totalValueLabel, 1, 7);
    summaryBox.add(statusLabel, 0, 8);
    summaryBox.add(statusValueLabel, 1, 8);
  }

  private void setupBottomButtonsBox() {
    bottomButtonBox.setSpacing(10);
    bottomButtonBox.setPrefWidth(pane.getWidth());

    addButton.setText("Dodaj produkt");
    cancelButton.setText("Anuluj zamówienie");
    makeButton.setText("Złóż zamówienie");

    successLabel.setText("Zamówienie zostało złożone.");
    successLabel.setVisible(false);

    HBox.setHgrow(spacer1, Priority.ALWAYS);

    addButton.setOnAction(event -> {
        new AddOrderItemDialog(newOrder, stage);
        refresh();
      });

    cancelButton.setOnAction(event -> {
        newOrder.setStatus(Order.OrderStatus.CANCELLED);
        try {
          orderService.update(newOrder);
          createNewOrder();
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
          createNewOrder();
          refresh();
        } catch (Exception e) {
          ErrorDialog.showErrorDialog("Error", "Zmiana statusu zamówienia: ", e.getMessage());
        }
      });

    bottomButtonBox.getChildren().addAll(addButton, spacer1, successLabel, cancelButton, makeButton);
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

  private void refresh() {
    orderItemsTableView.getItems().clear();
    orderItemsTableView.getItems().addAll(orderItemService.getOrderItemsByOrder(newOrder));

    newOrderLabel.setText("Nowe Zamówienie" + " nr " + newOrder.getId());

    if (newOrder.getDelivery() != null) {
      deliveryTypeValueLabel.setText(newOrder.getDelivery().getType().toString());
      streetValueLabel.setText(newOrder.getDelivery().getAddress().getStreet());
      cityValueLabel.setText(newOrder.getDelivery().getAddress().getCity());
      zipCodeValueLabel.setText(newOrder.getDelivery().getAddress().getZipCode());
    }

    totalValueLabel.setText(String.format("%.2f", orderItemService.getTotalPrice(newOrder)));
    statusValueLabel.setText(newOrder.getStatus().toString());
  }
}
