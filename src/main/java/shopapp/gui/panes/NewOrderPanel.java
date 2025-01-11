package shopapp.gui.panes;

import shopapp.model.*;
import shopapp.service.*;

import java.util.ArrayList;
import java.util.List;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class NewOrderPanel extends WelcomePanel{
  public NewOrderPanel(Stage stage) {
    super(stage);

    // creating main VBox
    VBox mainBox = new VBox();
    mainBox.setSpacing(10);
    mainBox.setPadding(new Insets(10));
    mainBox.prefWidthProperty().bind(pane.widthProperty());
    mainBox.prefHeightProperty().bind(pane.heightProperty());

    // mainBox setup
    Label newOrderlabel = new Label("Nowe Zamówienie");
    HBox orderBox = new HBox();
    VBox orderButtonsBox = new VBox();
    mainBox.getChildren().addAll(newOrderlabel, orderBox, orderButtonsBox);

    // orderBox setup
    TableView<OrderItem> orderTableView = new TableView<>();
    orderBox.getChildren().addAll(orderTableView);

    // orderTableView setup
    VBox.setVgrow(orderTableView, Priority.ALWAYS);
    HBox.setHgrow(orderTableView, Priority.ALWAYS);

    // orderButtonsBox setup
    orderButtonsBox.setSpacing(10);
    Button addButton = new Button("Dodaj produkt");
    orderButtonsBox.getChildren().add(addButton);

    pane.getChildren().addAll(mainBox);
  }
}
