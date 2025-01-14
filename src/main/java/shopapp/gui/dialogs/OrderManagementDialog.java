package shopapp.gui.dialogs;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import shopapp.gui.views.OrderItemsTableView;
import shopapp.model.OrderItem;
import shopapp.service.OrderItemService;
import shopapp.model.Order;

public class OrderManagementDialog {

    private final Stage dialogStage;
    private final OrderItemsTableView orderItemsTableView;
    private final OrderItemService orderItemService;

    public OrderManagementDialog(Order order) {
      dialogStage = new Stage();

      dialogStage.setTitle("Zarządzanie Zamówieniami");
      dialogStage.initModality(Modality.APPLICATION_MODAL);

      orderItemsTableView = new OrderItemsTableView();
      orderItemService = new OrderItemService();
      for (OrderItem orderItem: orderItemService.getOrderItemsByOrder(order)){
        orderItemsTableView.getItems().add(orderItem);
      }

      Button processButton = new Button("Obsłuż");
      processButton.getStyleClass().add("button");

      Button cancelButton = new Button("Anuluj");
      cancelButton.getStyleClass().add("button");

      processButton.setOnAction(event -> handleProcessOrder());
      cancelButton.setOnAction(event -> handleCancel());

      HBox buttonBox = new HBox(10, processButton, cancelButton);
      buttonBox.setAlignment(Pos.CENTER);

      VBox vbox = new VBox(10, orderItemsTableView, buttonBox);
      vbox.getStyleClass().add("vbox");

      AnchorPane pane = new AnchorPane();

      // AnchorPane.setTopAnchor(pane, 0.0);
      // AnchorPane.setBottomAnchor(pane, 0.0);
      // AnchorPane.setLeftAnchor(pane, 0.0);
      // AnchorPane.setRightAnchor(pane, 0.0);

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

    private void handleProcessOrder() {
    }

    private void handleCancel() {
        dialogStage.close();
    }

    public void show() {
        dialogStage.showAndWait();
    }
}
