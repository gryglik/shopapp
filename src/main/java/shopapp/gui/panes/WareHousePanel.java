package shopapp.gui.panes;
import shopapp.service.WarehouseItemService;

import java.util.Arrays;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import shopapp.model.WarehouseItem;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

public class WareHousePanel extends WelcomePanel{
  public WareHousePanel(Stage stage){
    super(stage);

    final TableView<WarehouseItem> table = new TableView<>();
    final Label label = new Label("Stock");
    label.setFont(new Font("Arial", 20));

    TableColumn<WarehouseItem, String> nameCol = new TableColumn<>("Name");
    nameCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getItem().getName()));

    TableColumn<WarehouseItem, Float> priceCol = new TableColumn<>("Price");
    priceCol.setCellValueFactory(cellData -> new SimpleFloatProperty(cellData.getValue().getItem().getPrice()).asObject());

    TableColumn<WarehouseItem, String> colourCol = new TableColumn<>("Colour");
    colourCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getItem().getColour()));

    TableColumn<WarehouseItem, Integer> lengthCol = new TableColumn<>("Length");
    lengthCol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getItem().getLength()).asObject());

    TableColumn<WarehouseItem, Integer> widthCol = new TableColumn<>("Width");
    widthCol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getItem().getWidth()).asObject());

    TableColumn<WarehouseItem, Integer> heightCol = new TableColumn<>("Height");
    heightCol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getItem().getHeight()).asObject());

    TableColumn<WarehouseItem, Integer> quantityCol = new TableColumn<>("Quantity");
    quantityCol.setMinWidth(80);
    quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

    WarehouseItemService warehouseItemService = new WarehouseItemService();
    ObservableList<WarehouseItem> items = FXCollections.observableArrayList(warehouseItemService.getAll(1));
    table.setItems(items);
    table.setId("my-table");
    table.getColumns().clear();
    table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    table.getColumns().addAll(Arrays.asList(nameCol, priceCol, colourCol, lengthCol, widthCol, heightCol, quantityCol));

    VBox vbox = new VBox(10);

    vbox.setSpacing(5);
    vbox.setPadding(new Insets(10, 0, 0, 10));
    vbox.getChildren().addAll(label, table);

    pane.getChildren().add(vbox);
  }
}
