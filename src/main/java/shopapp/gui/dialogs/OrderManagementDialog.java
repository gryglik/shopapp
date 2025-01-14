package shopapp.gui.dialogs;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import shopapp.gui.views.OrderItemsTableView;
import shopapp.model.OrderItem;
import shopapp.model.Order.OrderStatus;
import shopapp.service.OrderItemService;
import shopapp.service.OrderService;
import shopapp.model.Order;

public class OrderManagementDialog {

    private final Stage dialogStage;
    private final OrderItemsTableView orderItemsTableView;
    private Label infoLabel;
    private final OrderItemService orderItemService;
    private final OrderService orderService;

    public OrderManagementDialog(Order order) {
      dialogStage = new Stage();

      dialogStage.setTitle("Zarządzanie Zamówieniami");
      dialogStage.initModality(Modality.APPLICATION_MODAL);

      orderItemsTableView = new OrderItemsTableView();
      orderItemService = new OrderItemService();
      orderService = new OrderService();

      for (OrderItem orderItem: orderItemService.getOrderItemsByOrder(order)){
        orderItemsTableView.getItems().add(orderItem);
      }

      Button processButton = new Button("Obsłuż Zamówienie");
      processButton.getStyleClass().add("button");

      Button cancelButton = new Button("Anuluj Zamówienie");
      cancelButton.getStyleClass().add("button");

      infoLabel = new Label();
      infoLabel.getStyleClass().add("label");

      HBox labelBox = new HBox(infoLabel);
      labelBox.setAlignment(Pos.CENTER);

      processButton.setOnAction(event -> handleProcessOrder(order));
      cancelButton.setOnAction(event -> handleCancel(order));

      HBox buttonBox = new HBox(10, processButton, cancelButton);
      buttonBox.setAlignment(Pos.CENTER);

      VBox vbox = new VBox(10, orderItemsTableView, buttonBox, labelBox);
      vbox.getStyleClass().add("vbox");

      AnchorPane pane = new AnchorPane();

      AnchorPane.setTopAnchor(vbox, 0.0);
      AnchorPane.setBottomAnchor(vbox, 0.0);
      AnchorPane.setLeftAnchor(vbox, 0.0);
      AnchorPane.setRightAnchor(vbox, 0.0);

      pane.getChildren().add(vbox);

      Scene scene = new Scene(pane, 440, 300);
      scene.getStylesheets().add(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm());

      dialogStage.setResizable(false);
      dialogStage.setScene(scene);
    }

    private void handleProcessOrder(Order order) {
      if (order.getStatus().equals(OrderStatus.PROCESSING)){
        order.setStatus(OrderStatus.COMPLETED);
        orderService.update(order);
        infoLabel.setText("Obsłużono zamówienie");
        infoLabel.setTextFill(Color.GREEN);
      } else{
        infoLabel.setText("Nie można obsłużyć zamówienia");
        infoLabel.setTextFill(Color.BLACK);
      }
    }

    private void handleCancel(Order order) {
      if (order.getStatus().equals(OrderStatus.PROCESSING)){
        order.setStatus(OrderStatus.CANCELLED);
        orderService.update(order);
        infoLabel.setText("Anulowano zamówienie");
        infoLabel.setTextFill(Color.RED);
      } else{
        infoLabel.setText("Nie można obsłużyć zamówienia");
        infoLabel.setTextFill(Color.BLACK);
      }
    }

    public void show() {
        dialogStage.showAndWait();
    }
}
