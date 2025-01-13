package shopapp.gui.panes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import shopapp.gui.dialogs.AddItemDialog;
import shopapp.model.Item;
import shopapp.service.ItemService;
import java.io.InputStream;
import java.util.List;

public class CataloguePanel extends WelcomePanel {
  private List<Item> items;
  private final ItemService service = new ItemService();
  private VBox itemsBox = new VBox(10);

  public CataloguePanel(Stage stage, String query) {
    super(stage);
    ObservableList<Item> allItems = FXCollections.observableArrayList(service.getAllItems());

    FilteredList<Item> items = new FilteredList<>(allItems, p-> {
      if(query==null) return true;
      return p.getName().toLowerCase().contains(query.toLowerCase());
    });

    for (Item item : items) {
      HBox itemContainer = createBlock(item);
      HBox.setHgrow(itemContainer, Priority.ALWAYS);
      itemsBox.getChildren().add(itemContainer);
    }
    if(itemsBox.getChildren().isEmpty()){
      Label noItems = new Label("No items found");
      itemsBox.getChildren().add(noItems);
    }

    ScrollPane scrollPane = new ScrollPane();
    scrollPane.setContent(itemsBox);

    HBox dual = new HBox(10);

    Button addItem = new Button("Dodaj nowy produkt");
    addItem.setOnAction(event -> {
      new AddItemDialog(stage);
      refresh();
    });


    dual.getChildren().addAll(scrollPane, addItem);
    dual.widthProperty().addListener((obs, oldWidth, newWidth) -> {
      double totalWidth = newWidth.doubleValue();
      scrollPane.setPrefWidth(totalWidth * 0.7);
      addItem.setPrefWidth(totalWidth * 0.3);
    });

    VBox vbox = new VBox(15);
    vbox.setPadding(new Insets(15));
    vbox.prefWidthProperty().bind(pane.widthProperty());
    vbox.prefHeightProperty().bind(pane.heightProperty());

    Label label = new Label("Katalog");
    label.getStyleClass().add("label-bold");

    vbox.getChildren().addAll(label, dual);
    pane.getChildren().add(vbox);
  }

  private HBox createBlock(Item item) {
    String path = "/images/" + item.getFilename();
    InputStream inputStream = getClass().getResourceAsStream(path);

    if (inputStream == null) {
      inputStream = getClass().getResourceAsStream("/images/no_photo.jpg");
    }

    ImageView imageView = new ImageView(new Image(inputStream));
    imageView.setFitHeight(150);
    imageView.setPreserveRatio(true);

    VBox details = new VBox(5);
    Text nameText = new Text("Nazwa: " + item.getName());
    Text priceText = new Text("Cena: " + item.getPrice() + " PLN");
    Text colourText = new Text("Kolor: " + item.getColour());
    Text lengthText = new Text("Długość: " + item.getLength() + " cm");
    Text widthText = new Text("Szerokość: " + item.getWidth() + " cm");
    Text heightText = new Text("Wysokość: " + item.getHeight() + " cm");

    details.getChildren().addAll(nameText, priceText, colourText, lengthText, widthText, heightText);

    HBox container = new HBox(imageView, details);
    container.getStyleClass().add("item-container");
    return container;
  }

  private void refresh() {
    items = service.getAllItems();
    itemsBox.getChildren().clear();
    for (Item item : items) {
      HBox itemContainer = createBlock(item);
      HBox.setHgrow(itemContainer, Priority.ALWAYS);
      itemsBox.getChildren().add(itemContainer);
    }
  }
}
