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

        VBox vbox = new VBox(15);
        vbox.setAlignment(Pos.TOP_LEFT);
        vbox.setPadding(new Insets(15));

        Label label = new Label("Catalogue");
        vbox.getChildren().addAll(label);

        for (Item item : items) {
            System.out.println(item.getName());
            HBox itemContainer = createBlock(item);
            vbox.getChildren().add(itemContainer);
        }

        pane.getChildren().add(vbox);
    }

    private HBox createBlock(Item item) {
        String path = "/images/" + item.getFilename();
        InputStream inputStream = getClass().getResourceAsStream(path);

        if (inputStream == null) {
            inputStream = getClass().getResourceAsStream("/images/no_photo.jpg");
        }

        ImageView imageView = new ImageView(new Image(inputStream));
        imageView.setFitHeight(100);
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
        //container.setStyle("-fx-padding: 10; -fx-border-color: gray; -fx-border-width: 1; -fx-border-radius: 5;");
        return container;
    }
}
