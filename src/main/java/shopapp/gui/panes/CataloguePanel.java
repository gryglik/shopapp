package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import shopapp.model.Item;
import shopapp.service.ItemService;

import java.io.InputStream;
import java.util.List;

public class CataloguePanel extends WelcomePanel {
    public CataloguePanel(Stage stage) {
        super(stage);
        ItemService service = new ItemService();
        List<Item> items = service.getAllItems();

        VBox itemsBox = new VBox();

        for (Item item : items) {
            HBox itemContainer = createBlock(item);
            itemsBox.getChildren().add(itemContainer);
        }

        itemsBox.getStyleClass().add("items-box");

        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(15));

        Label label = new Label("Catalogue");
        label.getStyleClass().add("label-bold");
        vbox.getChildren().addAll(label, itemsBox);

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

        HBox container = new HBox(10, imageView, details);
        container.getStyleClass().add("item-container");
        return container;
    }
}
