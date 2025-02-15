package shopapp.gui.panes;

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
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import shopapp.gui.dialogs.AddItemDialog;
import shopapp.gui.dialogs.ErrorDialog;
import shopapp.model.Item;
import shopapp.service.ItemService;
import shopapp.service.WarehouseItemService;

public class CataloguePanel extends WelcomePanel {
  private final ItemService service = new ItemService();
  private final VBox rightBox = new VBox();
  private final VBox leftBox = new VBox();
  private final HBox hBox = new HBox();
  private final HBox titleBox = new HBox();
  private final ScrollPane scrollPane = new ScrollPane();
  private final VBox mainLayout = new VBox();
  private final WarehouseItemService wItemService = new WarehouseItemService();


  public CataloguePanel(Stage stage, String query) {
    super(stage);

    ObservableList<Item> allItems = FXCollections.observableArrayList(service.getAllItems());
    FilteredList<Item> filteredItems = filterItems(allItems, query);

    populateItemsBox(filteredItems);

    hBox.setMaxWidth(Double.MAX_VALUE);
    HBox.setHgrow(hBox, javafx.scene.layout.Priority.ALWAYS);
    hBox.getChildren().addAll(leftBox, rightBox);

    scrollPane.setContent(hBox);
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scrollPane.setFitToWidth(true);
    scrollPane.getStyleClass().add("my-scrollpane-class");

    createMainLayout();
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
    rightBox.getChildren().clear();
    rightBox.setStyle("-fx-spacing: 15");
    leftBox.getChildren().clear();
    leftBox.setStyle("-fx-spacing: 15");
    for (int i=0; i<items.size(); i++) {
      HBox itemBlock = createItemBlock(items.get(i));
      HBox.setHgrow(itemBlock, Priority.ALWAYS);
      if(i%2==0)leftBox.getChildren().add(itemBlock);
      else rightBox.getChildren().add(itemBlock);
    }
    if (leftBox.getChildren().isEmpty()) {
      leftBox.getChildren().add(new Label("No items found"));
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

  void createMainLayout() {
    mainLayout.getStyleClass().add("vbox");
    mainLayout.prefWidthProperty().bind(pane.widthProperty());
    mainLayout.prefHeightProperty().bind(pane.heightProperty());

    Label titleLabel = new Label("Katalog");
    titleLabel.getStyleClass().add("title");

    Button addItemButton = createAddItemButton(stage);
    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);
    titleBox.getChildren().addAll(titleLabel, spacer, addItemButton);
    mainLayout.getChildren().addAll(titleBox, scrollPane);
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
    InputStream inputStream;
    if (item.getImage() == null) {
      inputStream = getClass().getResourceAsStream("/images/no_photo.jpg");
    } else {
      try {
        inputStream = getClass().getResourceAsStream("/images/" + item.getImage());
      } catch (Exception e) {
        ErrorDialog.showErrorDialog("Error", null, "Błąd podczas wczytywania zdjęcia" + e.getMessage());
        inputStream = getClass().getResourceAsStream("/images/no_photo.jpg");
      }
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