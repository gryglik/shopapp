package shopapp.gui.panes;
import shopapp.repository.PublicVariables;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import shopapp.model.hoursTasks;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

public class DailyTimeTablePanel extends WelcomePanel {
    private TableView<hoursTasks> table = new TableView<>();

    public DailyTimeTablePanel(Stage stage) {
        super(stage);
        pane.getStyleClass().add("employee-daily-work-schedue-panel");

        final Label label = new Label("Daily work schedue");
        label.setFont(new Font("Arial", 20));

        // Tworzenie kolumn dla godzin od 6 do 11
        TableColumn<hoursTasks, String> hour6Col = new TableColumn<>("6");
        hour6Col.setCellValueFactory(new PropertyValueFactory<hoursTasks, String>("hour6"));

        TableColumn<hoursTasks, String> hour7Col = new TableColumn<>("7");
        hour7Col.setCellValueFactory(new PropertyValueFactory<hoursTasks, String>("hour7"));

        TableColumn<hoursTasks, String> hour8Col = new TableColumn<>("8");
        hour8Col.setCellValueFactory(new PropertyValueFactory<hoursTasks, String>("hour8"));

        TableColumn<hoursTasks, String> hour9Col = new TableColumn<>("9");
        hour9Col.setCellValueFactory(new PropertyValueFactory<hoursTasks, String>("hour9"));

        TableColumn<hoursTasks, String> hour10Col = new TableColumn<>("10");
        hour10Col.setCellValueFactory(new PropertyValueFactory<hoursTasks, String>("hour10"));

        TableColumn<hoursTasks, String> hour11Col = new TableColumn<>("11");
        hour11Col.setCellValueFactory(new PropertyValueFactory<hoursTasks, String>("hour11"));

        // Wyłączenie edytowania komórek
        table.setEditable(false);

        // Wyłączenie sortowania, zmiany rozmiaru, przesuwania dla kolumn
        for (TableColumn<hoursTasks, ?> column :
                new TableColumn[]{hour6Col, hour7Col, hour8Col, hour9Col, hour10Col, hour11Col}) {
            column.setSortable(false);    // Wyłącza sortowanie
            column.setResizable(false);   // Wyłącza zmianę rozmiaru
            column.setReorderable(false); // Wyłącza przesuwanie kolumn
        }

        // Wyłączenie wyboru wierszy
        table.setSelectionModel(null);

        // Wyłączenie menu kontekstowego
        table.setContextMenu(null);

        // Filtrowanie danych
        ObservableList<hoursTasks> filteredList = FXCollections.observableArrayList();
        for (hoursTasks task : PublicVariables.hoursTasksList) {
            if (task.getId() == 0) { // Sprawdź, czy id to 0
                filteredList.add(task);
            }
        }

        // Ustawienie danych i kolumn w tabeli
        table.setItems(filteredList);
        table.getColumns().addAll(hour6Col, hour7Col, hour8Col, hour9Col, hour10Col, hour11Col);
        table.setPrefHeight(80);
        table.setFixedCellSize(40);

        // Tworzenie i ustawianie layoutu
        VBox vbox = new VBox();
        vbox.setSpacing(5);
        vbox.setPadding(new Insets(10, 0, 0, 10));
        vbox.getChildren().addAll(label, table);

        pane.getChildren().add(vbox);
    }
}