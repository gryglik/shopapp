package shopapp.gui.views;

import java.util.Arrays;

import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import shopapp.model.OrderItem;

public class OrderItemsTableView extends TableView<OrderItem>{
  public OrderItemsTableView() {
    super();

    TableColumn<OrderItem, String> nameCol = new TableColumn<>("Nazwa");
    nameCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getItem().getName()));

    TableColumn<OrderItem, String> colourCol = new TableColumn<>("Kolor");
    colourCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getItem().getColour()));

    TableColumn<OrderItem, Integer> quantityCol = new TableColumn<>("Ilość");
    quantityCol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getQuantity()).asObject());

    TableColumn<OrderItem, Float> priceCol = new TableColumn<>("Cena");
    priceCol.setCellValueFactory(cellData -> new SimpleFloatProperty(cellData.getValue().getItem().getPrice()).asObject());

    TableColumn<OrderItem, Float> totalCol = new TableColumn<>("Suma");
    totalCol.setCellValueFactory(cellData -> new SimpleFloatProperty(cellData.getValue().getTotal()).asObject());

    this.getColumns().addAll(Arrays.asList(nameCol, colourCol, quantityCol, priceCol, totalCol));
  }
}
