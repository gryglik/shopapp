package shopapp.gui.panes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import shopapp.model.Item;
import shopapp.service.ItemService;

import java.util.List;

public class SearchResultPanel extends WelcomePanel{
    public SearchResultPanel(Stage stage){
        super(stage);
        ItemService service = new ItemService();
        ObservableList<Item> items = FXCollections.observableArrayList(service.getAllItems());

        FilteredList<Item> filteredList = new FilteredList<>(items, p->true);

        TextField filterField = new TextField();
        filterField.setPromptText("Wpisz nazwę produktu...");

        filterField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(item -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String filter = newValue.toLowerCase();
                return item.getName().toLowerCase().contains(filter);
            });
        });

        ListView<Item> listView = new ListView<>(filteredList);

        VBox vbox = new VBox(10);

        vbox.setSpacing(5);
        vbox.setPadding(new Insets(10, 0, 0, 10));
        vbox.getChildren().addAll(filterField, listView);

        pane.getChildren().add(vbox);
    }
}
