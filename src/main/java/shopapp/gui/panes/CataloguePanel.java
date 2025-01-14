package shopapp.gui.panes;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import shopapp.gui.dialogs.AddItemDialog;
import shopapp.model.Item;
import shopapp.service.ItemService;
import shopapp.service.WarehouseItemService;

public class CataloguePanel extends WelcomePanel {
  private final ItemService service = new ItemService();
  private VBox itemsBox = new VBox();
  private final WarehouseItemService wItemService = new WarehouseItemService();

  public CataloguePanel(Stage stage, String query) {
    super(stage);

    ObservableList<Item> allItems = FXCollections.observableArrayList(service.getAllItems());
    FilteredList<Item> filteredItems = filterItems(allItems, query);

    populateItemsBox(filteredItems);

    ScrollPane scrollPane = new ScrollPane();
    scrollPane.setContent(itemsBox);
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scrollPane.setMaxWidth(Double.MAX_VALUE);
    scrollPane.setFitToWidth(true);
    scrollPane.getStyleClass().add("my-scrollpane-class");

    itemsBox.setMaxWidth(Double.MAX_VALUE);
    VBox.setVgrow(itemsBox, javafx.scene.layout.Priority.ALWAYS);

    Button addItemButton = createAddItemButton(stage);
    HBox dualPane = createDualPane(scrollPane, addItemButton);

    VBox mainLayout = createMainLayout(dualPane);
    pane.getChildren().add(mainLayout);
  }

  private FilteredList<Item> filterItems(ObservableList<Item> allItems, String query) {
    return new FilteredList<>(allItems, item -> {
      if (query == null || query.isEmpty()) {
        return true;
      }
      return item.getName().toLowerCase().contains(query.toLowerCase()) ||
          String.valueOf(item.getId()).contains(query.toLowerCase());
    });
  }

  private void populateItemsBox(FilteredList<Item> items) {
    itemsBox.getChildren().clear();
    itemsBox.setStyle("-fx-spacing: 15");
    for (Item item : items) {
      HBox itemBlock = createItemBlock(item);
      HBox.setHgrow(itemBlock, Priority.ALWAYS);
      itemsBox.getChildren().add(itemBlock);
    }
    if (itemsBox.getChildren().isEmpty()) {
      itemsBox.getChildren().add(new Label("No items found"));
    }
  }

  private Button createAddItemButton(Stage stage) {
    Button addItemButton = new Button("Dodaj nowy produkt");
    addItemButton.setOnAction(event -> {
      new AddItemDialog(stage);
      refreshItems();
    });
    return addItemButton;
  }

  private HBox createDualPane(ScrollPane scrollPane, Button addItemButton) {
    HBox dualPane = new HBox();
    dualPane.getStyleClass().add("hbox");
    dualPane.getChildren().addAll(scrollPane, new VBox(addItemButton));
    dualPane.widthProperty().addListener((obs, oldWidth, newWidth) -> {
      double totalWidth = newWidth.doubleValue();
      scrollPane.setPrefWidth(totalWidth * 0.7);
      addItemButton.setPrefWidth(totalWidth * 0.3);
    });
    return dualPane;
  }

  private VBox createMainLayout(HBox dualPane) {
    VBox vbox = new VBox();
    vbox.getStyleClass().add("vbox");
    vbox.prefWidthProperty().bind(pane.widthProperty());
    vbox.prefHeightProperty().bind(pane.heightProperty());

    Label titleLabel = new Label("Katalog");
    titleLabel.getStyleClass().add("title");

    vbox.getChildren().addAll(titleLabel, dualPane);
    return vbox;
  }

  private HBox createItemBlock(Item item) {
    ImageView imageView = createImageView(item);
    VBox details = createItemDetails(item);
    details.getStyleClass().add("vbox");

    HBox itemContainer = new HBox(imageView, details);
    itemContainer.getStyleClass().add("item-container");

    VBox infoBox = createInfoBox(item);
    infoBox.setVisible(false);

    HBox.setHgrow(itemContainer, Priority.ALWAYS);
    StackPane containerWithOverlay = new StackPane(itemContainer, infoBox);
    StackPane.setMargin(itemContainer, new Insets(0));
    StackPane.setAlignment(infoBox, Pos.CENTER);

    containerWithOverlay.setOnMouseEntered(event -> infoBox.setVisible(true));
    containerWithOverlay.setOnMouseExited(event -> infoBox.setVisible(false));

    HBox block = new HBox(containerWithOverlay);
    block.getStyleClass().add("hbox");
    HBox.setHgrow(containerWithOverlay, Priority.ALWAYS);

    return block;
  }

  private VBox createInfoBox(Item item) {
    VBox infoBox = new VBox();
    infoBox.getStyleClass().add("info-box");
    infoBox.getChildren().addAll(
        createStyledText("Ilość sztuk"),
        createStyledText("Sklep: " + wItemService.getAmountOfItemInWarehouse(item, 2)),
        createStyledText("Magazyn: " + wItemService.getAmountOfItemInWarehouse(item, 1))
    );
    infoBox.setMouseTransparent(true);
    return infoBox;
  }

  private Text createStyledText(String content) {
    Text text = new Text(content);
    text.setStyle("-fx-fill: white;");
    return text;
  }

  private ImageView createImageView(Item item) {
    // String imagePath = "/images/" + item.getFilename();
    // InputStream inputStream = getClass().getResourceAsStream(imagePath);
    // if (inputStream == null) {
    //   inputStream = getClass().getResourceAsStream("/images/no_photo.jpg");
    // }
    // ImageView imageView = new ImageView(new Image(inputStream));
    InputStream inputStream;
    if (item.getImage() == null) {
      inputStream = getClass().getResourceAsStream("/images/no_photo.jpg");
    } else {
      inputStream = new ByteArrayInputStream(item.getImage());
    }
    ImageView imageView = new ImageView(new Image(inputStream));
    imageView.setFitHeight(150);
    imageView.setPreserveRatio(true);
    return imageView;
  }

  private VBox createItemDetails(Item item) {
    VBox details = new VBox();
    details.getStyleClass().add("vbox");
    details.getChildren().addAll(
        new Text("Nazwa: " + item.getName()),
        new Text("Cena: " + item.getPrice() + " PLN"),
        new Text("Kolor: " + item.getColour()),
        new Text("Długość: " + item.getLength() + " cm"),
        new Text("Szerokość: " + item.getWidth() + " cm"),
        new Text("Wysokość: " + item.getHeight() + " cm")
    );
    return details;
  }

  private void refreshItems() {
    ObservableList<Item> allItems = FXCollections.observableArrayList(service.getAllItems());
    populateItemsBox(new FilteredList<>(allItems, item -> true));
  }
}