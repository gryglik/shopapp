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
  private VBox itemsBox = new VBox(10);
  private final WarehouseItemService wItemService = new WarehouseItemService();

  public CataloguePanel(Stage stage, String query) {
    super(stage);

    ObservableList<Item> allItems = FXCollections.observableArrayList(service.getAllItems());
    FilteredList<Item> filteredItems = filterItems(allItems, query);

    populateItemsBox(filteredItems);

    ScrollPane scrollPane = new ScrollPane(itemsBox);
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
    HBox dualPane = new HBox(10);
    dualPane.getChildren().addAll(scrollPane, addItemButton);
    dualPane.widthProperty().addListener((obs, oldWidth, newWidth) -> {
      double totalWidth = newWidth.doubleValue();
      scrollPane.setPrefWidth(totalWidth * 0.7);
      addItemButton.setPrefWidth(totalWidth * 0.3);
    });
    return dualPane;
  }

  private VBox createMainLayout(HBox dualPane) {
    VBox mainLayout = new VBox(15);
    mainLayout.setPadding(new Insets(15));
    mainLayout.prefWidthProperty().bind(pane.widthProperty());
    mainLayout.prefHeightProperty().bind(pane.heightProperty());

    Label titleLabel = new Label("Katalog");
    titleLabel.getStyleClass().add("label-bold");

    mainLayout.getChildren().addAll(titleLabel, dualPane);
    return mainLayout;
  }

  private HBox createItemBlock(Item item) {
    ImageView imageView = createImageView(item);
    VBox details = createItemDetails(item);

    HBox itemContainer = new HBox(imageView, details);
    itemContainer.getStyleClass().add("item-container");

    VBox infoBox = createInfoBox(item);
    infoBox.setVisible(false);

    StackPane containerWithOverlay = new StackPane(itemContainer, infoBox);
    StackPane.setAlignment(infoBox, Pos.CENTER);

    containerWithOverlay.setOnMouseEntered(event -> infoBox.setVisible(true));
    containerWithOverlay.setOnMouseExited(event -> infoBox.setVisible(false));

    return new HBox(containerWithOverlay);
  }

  private VBox createInfoBox(Item item) {
    VBox infoBox = new VBox(5);
    infoBox.getChildren().addAll(
        createStyledText("Ilość sztuk"),
        createStyledText("Sklep: " + wItemService.getAmountOfItemInWarehouse(item, 2)),
        createStyledText("Magazyn: " + wItemService.getAmountOfItemInWarehouse(item, 1))
    );
    infoBox.setStyle(
        "-fx-background-color: rgba(0, 0, 0, 0.6); " +
            "-fx-padding: 10; " +
            "-fx-border-radius: 5; " +
            "-fx-background-radius: 5; " +
            "-fx-border-color: white; -fx-border-width: 1;"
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
    VBox details = new VBox(5);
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