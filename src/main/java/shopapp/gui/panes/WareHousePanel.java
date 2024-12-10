package shopapp.gui.panes;
import shopapp.service.CatalogueService;

import java.util.Arrays;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import shopapp.model.Item;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

public class WareHousePanel extends WelcomePanel{
  private TableView<Item> table = new TableView<Item>();

  public WareHousePanel(Stage stage){
    super(stage);

    final Label label = new Label("Stock");
    label.setFont(new Font("Arial", 20));

    TableColumn<Item, String> nameCol = new TableColumn<Item, String>("Name");
    nameCol.setCellValueFactory(new PropertyValueFactory<Item, String>("name"));

    TableColumn<Item, String> typeCol = new TableColumn<Item, String>("Type");
    typeCol.setCellValueFactory(new PropertyValueFactory<Item, String>("type"));

    TableColumn<Item, Float> priceCol = new TableColumn<Item, Float>("Price");
    priceCol.setCellValueFactory(new PropertyValueFactory<Item, Float>("price"));

    TableColumn<Item, String> colourCol = new TableColumn<Item, String>("Colour");
    colourCol.setCellValueFactory(new PropertyValueFactory<Item, String>("colour"));

    TableColumn<Item, Float> lengthCol = new TableColumn<Item, Float>("Length");
    lengthCol.setMinWidth(70);
    lengthCol.setCellValueFactory(new PropertyValueFactory<Item, Float>("length"));

    TableColumn<Item, Float> widthCol = new TableColumn<Item, Float>("Width");
    widthCol.setMinWidth(70);
    widthCol.setCellValueFactory(new PropertyValueFactory<Item, Float>("width"));

    TableColumn<Item, Float> heightCol = new TableColumn<Item, Float>("Height");
    heightCol.setMinWidth(70);
    heightCol.setCellValueFactory(new PropertyValueFactory<Item, Float>("height"));

    TableColumn<Item, Integer> amountCol = new TableColumn<Item, Integer>("Amount");
    amountCol.setMinWidth(80);
    amountCol.setCellValueFactory(new PropertyValueFactory<Item, Integer>("amount"));

    CatalogueService catalogueService = new CatalogueService();
    ObservableList<Item> items = FXCollections.observableArrayList(catalogueService.getAllItems());
    table.setItems(items);
    table.setId("my-table");
    List<TableColumn<Item, ?>> columns = Arrays.asList(nameCol, typeCol, priceCol, colourCol, lengthCol, widthCol, heightCol, amountCol);
    table.getColumns().addAll(columns);


    VBox vbox = new VBox(10);


    vbox.setSpacing(5);
    vbox.setPadding(new Insets(10, 0, 0, 10));
    vbox.getChildren().addAll(label, table);

    pane.getChildren().add(vbox);
  }
}





