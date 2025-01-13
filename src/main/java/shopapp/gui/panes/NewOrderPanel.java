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
  private final GridPane summaryBox = new GridPane();
  private final HBox bottomButtonBox = new HBox();

  // Table view
  private final OrderItemsTableView orderItemsTableView = new OrderItemsTableView();

  // Labels
  private final Label newOrderLabel = new Label();
  private final Label summaryLabel = new Label();
  private final Label totalLabel = new Label();
  private final Label totalValueLabel = new Label();
  private final Label statusLabel = new Label();
  private final Label statusValueLabel = new Label();
  private final Label successLabel = new Label();

  // Buttons
  private final Button addButton = new Button();
  private final Button cancelButton = new Button();
  private final Button makeButton = new Button();

  // Spacers
  private final Region spacer = new Region();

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
    Order order = new Order(null, null, MainWindow.getEmployee());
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
    HBox.setHgrow(orderItemsTableView, Priority.ALWAYS);
    setupSummaryBox();
    orderBox.getChildren().addAll(orderItemsTableView, summaryBox);
  }

  private void setupSummaryBox() {
    summaryLabel.setText("Podsumowanie zamówienia:");
    totalLabel.setText("Suma:");
    statusLabel.setText("Status:");

    summaryBox.add(summaryLabel, 0, 0);
    summaryBox.add(totalLabel, 0, 1);
    summaryBox.add(totalValueLabel, 1, 1);
    summaryBox.add(statusLabel, 0, 2);
    summaryBox.add(statusValueLabel, 1, 2);
  }

  private void setupBottomButtonsBox() {
    bottomButtonBox.setSpacing(10);
    bottomButtonBox.setPrefWidth(pane.getWidth());

    addButton.setText("Dodaj produkt");
    cancelButton.setText("Anuluj zamówienie");
    makeButton.setText("Złóż zamówienie");

    successLabel.setText("Zamówienie zostało złożone.");
    successLabel.setVisible(false);

    HBox.setHgrow(spacer, Priority.ALWAYS);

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

    bottomButtonBox.getChildren().addAll(addButton, cancelButton, spacer, successLabel, makeButton);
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

    // totalValueLabel.setText(String.valueOf(orderItemService.getTotalValue(newOrder)));
    statusValueLabel.setText(newOrder.getStatus().toString());
  }
}
