package shopapp.gui.panes;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import shopapp.model.hoursTasks;
import shopapp.repository.PublicVariables;

public class DailyTimeTablePanel extends WelcomePanel {
    private final TableView<hoursTasks> table = new TableView<>();

    public DailyTimeTablePanel(Stage stage) {
        super(stage);

        // Styl panelu
        pane.getStyleClass().add("daily-work-schedue-panel");

        // Label z tytułem
        Label titleLabel = new Label("Daily Work Schedule");
        titleLabel.getStyleClass().add("daily-work-schedue-panel-title-label");
        // titleLabel.setFont(new Font("Arial", 40));
        AnchorPane.setTopAnchor(titleLabel, 10.0);
        AnchorPane.setLeftAnchor(titleLabel, 10.0);

        // Separator pod tytułem
        Separator titleSeparator = new Separator();
        AnchorPane.setTopAnchor(titleSeparator, 40.0);
        AnchorPane.setLeftAnchor(titleSeparator, 0.0);
        AnchorPane.setRightAnchor(titleSeparator, 0.0);

        // Przycisk dodany pod separatorem
        Button editTimeTableButton = new Button("Edytuj");
        editTimeTableButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");
        AnchorPane.setTopAnchor(editTimeTableButton, 50.0);
        AnchorPane.setLeftAnchor(editTimeTableButton, 10.0);

        Button monthlyTimeTableButton = new Button("Grafik Miesięczny");
        monthlyTimeTableButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");
        AnchorPane.setTopAnchor(monthlyTimeTableButton, 50.0);
        AnchorPane.setRightAnchor(monthlyTimeTableButton, 10.0);

        // Separator pod przyciskiem
        Separator buttonSeparator = new Separator();
        AnchorPane.setTopAnchor(buttonSeparator, 90.0);
        AnchorPane.setLeftAnchor(buttonSeparator, 0.0);
        AnchorPane.setRightAnchor(buttonSeparator, 0.0);

        // Label z datą
        Label dateLabel = new Label("10-12-2024");
        dateLabel.getStyleClass().add("daily-work-schedue-panel-date-label");
        AnchorPane.setTopAnchor(dateLabel, 105.0);
        AnchorPane.setLeftAnchor(dateLabel, 0.0);
        AnchorPane.setRightAnchor(dateLabel, 20.0);
        dateLabel.setAlignment(Pos.CENTER);

        //nextDateButton
        Button nextDateButton = new Button(">");
        nextDateButton.getStyleClass().add("daily-work-schedue-panel-next-date-button");
        AnchorPane.setTopAnchor(nextDateButton, 100.0);
        AnchorPane.setLeftAnchor(nextDateButton, 400.0);
        AnchorPane.setRightAnchor(nextDateButton, 290.0);
        // dateLabel.setAlignment(Pos.CENTER);

        Button prevDateButton = new Button("<");
        prevDateButton.getStyleClass().add("daily-work-schedue-panel-next-date-button");
        AnchorPane.setTopAnchor(prevDateButton, 100.0);
        AnchorPane.setLeftAnchor(prevDateButton, 250.0);
        AnchorPane.setRightAnchor(prevDateButton, 400.0);


        // Separator data
        Separator dateSeparator = new Separator();
        AnchorPane.setTopAnchor(dateSeparator, 140.0);
        AnchorPane.setLeftAnchor(dateSeparator, 0.0);
        AnchorPane.setRightAnchor(dateSeparator, 0.0);

        // Konfiguracja tabeli
        configureTable();

        // Pozycjonowanie tabeli
        AnchorPane.setTopAnchor(table, 150.0);
        AnchorPane.setLeftAnchor(table, 10.0);
        AnchorPane.setRightAnchor(table, 10.0);

        // Dodawanie elementów do AnchorPane
        pane.getChildren().addAll(titleLabel, dateLabel, titleSeparator, monthlyTimeTableButton, editTimeTableButton, nextDateButton, prevDateButton, buttonSeparator, dateSeparator, table);
    }

    private void configureTable() {
        // Tworzenie kolumn
        TableColumn<hoursTasks, String> hour6Col = new TableColumn<>("6");
        hour6Col.setCellValueFactory(new PropertyValueFactory<>("hour6"));

        TableColumn<hoursTasks, String> hour7Col = new TableColumn<>("7");
        hour7Col.setCellValueFactory(new PropertyValueFactory<>("hour7"));

        TableColumn<hoursTasks, String> hour8Col = new TableColumn<>("8");
        hour8Col.setCellValueFactory(new PropertyValueFactory<>("hour8"));

        TableColumn<hoursTasks, String> hour9Col = new TableColumn<>("9");
        hour9Col.setCellValueFactory(new PropertyValueFactory<>("hour9"));

        TableColumn<hoursTasks, String> hour10Col = new TableColumn<>("10");
        hour10Col.setCellValueFactory(new PropertyValueFactory<>("hour10"));

        TableColumn<hoursTasks, String> hour11Col = new TableColumn<>("11");
        hour11Col.setCellValueFactory(new PropertyValueFactory<>("hour11"));

        // Dodawanie kolumn do tabeli
        table.getColumns().addAll(hour6Col, hour7Col, hour8Col, hour9Col, hour10Col, hour11Col);

        // Wyłączanie edytowalności i innych funkcji
        table.setEditable(false);
        table.setSelectionModel(null);
        table.setContextMenu(null);

        // Ustawienie wysokości tabeli i wypełnienie danymi
        // table.setPrefHeight(200);
        table.setPrefHeight(70);
        table.setFixedCellSize(40);
        ObservableList<hoursTasks> filteredList = FXCollections.observableArrayList();
        for (hoursTasks task : PublicVariables.hoursTasksList) {
            if (task.getId() == 0) {
                filteredList.add(task);
            }
        }
        table.setItems(filteredList);
    }
}
