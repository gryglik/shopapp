package shopapp.gui.panes;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import shopapp.model.hoursTasks;
import shopapp.repository.PublicVariables;
import javafx.scene.control.TableCell;


public class DailyTimeTablePanel extends WelcomePanel {
    private final TableView<hoursTasks> table = new TableView<>();
    private String today = "10-12-2024";

    public DailyTimeTablePanel(Stage stage, String date) {
        super(stage);

        pane.getStyleClass().add("daily-work-schedue-panel");

        // Label z tytułem
        Label titleLabel = new Label("Daily Work Schedule");
        titleLabel.getStyleClass().add("daily-work-schedue-panel-title-label");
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
        Label dateLabel = new Label(this.today);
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

        nextDateButton.setOnAction(event -> {
            // Zmień datę na "11-12-2024"
            today = "11-12-2024";
            loadProperDayToTable(today);
            table.getColumns().forEach(column -> configureColumnStyle((TableColumn<hoursTasks, String>) column));
            dateLabel.setText(this.today);
            // updateColumns();
        });

        // nextDateButton.setOnAction(event -> {
        //     today = "11-12-2024"; // Przykład, zmienisz w zależności od daty
        //     pane.getChildren().clear();
        //     DailyTimeTablePanel newPanel = new DailyTimeTablePanel(stage, today);
        //     // pane.getChildren().addAll(newPanel.getChildren());
        //     pane.getChildren().addAll(newPanel.getPane().getChildren());
        // });

        Button prevDateButton = new Button("<");
        prevDateButton.getStyleClass().add("daily-work-schedue-panel-next-date-button");
        AnchorPane.setTopAnchor(prevDateButton, 100.0);
        AnchorPane.setLeftAnchor(prevDateButton, 250.0);
        AnchorPane.setRightAnchor(prevDateButton, 400.0);

        prevDateButton.setOnAction(event -> {
            // Zmień datę na "11-12-2024"
            today = "10-12-2024";
            loadProperDayToTable(today);
            table.getColumns().forEach(column -> configureColumnStyle((TableColumn<hoursTasks, String>) column));
            dateLabel.setText(this.today);
            // updateColumns();
        });

        // prevDateButton.setOnAction(event -> {
        //     // Zmień datę na "09-12-2024"
        //     today = "10-12-2024"; // Przykład, zmienisz w zależności od daty
        //     pane.getChildren().clear();
        //     DailyTimeTablePanel newPanel = new DailyTimeTablePanel(stage, today);
        //     // pane.getChildren().addAll(newPanel.getChildren());
        //     pane.getChildren().addAll(newPanel.getPane().getChildren());
        // });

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
        createColumns();

        //Wyłączenie edytowania tabeli i ustawnieni jej rozmiaru
        table.setEditable(false);
        table.setSelectionModel(null);
        table.setContextMenu(null);
        table.setPrefHeight(70);
        table.setFixedCellSize(40);

        loadProperDayToTable(today);
    }

    private void loadProperDayToTable(String date){
        ObservableList<hoursTasks> filteredList = FXCollections.observableArrayList();
        for (hoursTasks task : PublicVariables.hoursTasksList) {
            if (task.getDate().equals(date)) {
                filteredList.add(task);
            }
        }
        table.setItems(filteredList);
    }


    private void createColumns(){
        TableColumn<hoursTasks, String> hour6Col = new TableColumn<>("6");
        hour6Col.setCellValueFactory(new PropertyValueFactory<>("hour6"));
        configureColumnStyle(hour6Col);

        TableColumn<hoursTasks, String> hour7Col = new TableColumn<>("7");
        hour7Col.setCellValueFactory(new PropertyValueFactory<>("hour7"));
        configureColumnStyle(hour7Col);

        TableColumn<hoursTasks, String> hour8Col = new TableColumn<>("8");
        hour8Col.setCellValueFactory(new PropertyValueFactory<>("hour8"));
        configureColumnStyle(hour8Col);

        TableColumn<hoursTasks, String> hour9Col = new TableColumn<>("9");
        hour9Col.setCellValueFactory(new PropertyValueFactory<>("hour9"));
        configureColumnStyle(hour9Col);

        TableColumn<hoursTasks, String> hour10Col = new TableColumn<>("10");
        hour10Col.setCellValueFactory(new PropertyValueFactory<>("hour10"));
        configureColumnStyle(hour10Col);

        TableColumn<hoursTasks, String> hour11Col = new TableColumn<>("11");
        hour11Col.setCellValueFactory(new PropertyValueFactory<>("hour11"));
        configureColumnStyle(hour11Col);

        TableColumn<hoursTasks, String> hour12Col = new TableColumn<>("12");
        hour12Col.setCellValueFactory(new PropertyValueFactory<>("hour12"));
        configureColumnStyle(hour12Col);

        TableColumn<hoursTasks, String> hour13Col = new TableColumn<>("13");
        hour13Col.setCellValueFactory(new PropertyValueFactory<>("hour13"));
        configureColumnStyle(hour13Col);

        TableColumn<hoursTasks, String> hour14Col = new TableColumn<>("14");
        hour14Col.setCellValueFactory(new PropertyValueFactory<>("hour14"));
        configureColumnStyle(hour14Col);

        TableColumn<hoursTasks, String> hour15Col = new TableColumn<>("15");
        hour15Col.setCellValueFactory(new PropertyValueFactory<>("hour15"));
        configureColumnStyle(hour15Col);

        TableColumn<hoursTasks, String> hour16Col = new TableColumn<>("16");
        hour16Col.setCellValueFactory(new PropertyValueFactory<>("hour16"));
        configureColumnStyle(hour16Col);

        TableColumn<hoursTasks, String> hour17Col = new TableColumn<>("17");
        hour17Col.setCellValueFactory(new PropertyValueFactory<>("hour17"));
        configureColumnStyle(hour17Col);

        TableColumn<hoursTasks, String> hour18Col = new TableColumn<>("18");
        hour18Col.setCellValueFactory(new PropertyValueFactory<>("hour18"));
        configureColumnStyle(hour18Col);

        TableColumn<hoursTasks, String> hour19Col = new TableColumn<>("19");
        hour19Col.setCellValueFactory(new PropertyValueFactory<>("hour19"));
        configureColumnStyle(hour19Col);

        TableColumn<hoursTasks, String> hour20Col = new TableColumn<>("20");
        hour20Col.setCellValueFactory(new PropertyValueFactory<>("hour20"));
        configureColumnStyle(hour20Col);

        TableColumn<hoursTasks, String> hour21Col = new TableColumn<>("21");
        hour21Col.setCellValueFactory(new PropertyValueFactory<>("hour21"));
        configureColumnStyle(hour21Col);

        TableColumn<hoursTasks, String> hour22Col = new TableColumn<>("22");
        hour22Col.setCellValueFactory(new PropertyValueFactory<>("hour22"));
        configureColumnStyle(hour22Col);

        // Dodawanie kolumn do tabeli
        table.getColumns().addAll(
            hour6Col, hour7Col, hour8Col, hour9Col, hour10Col, hour11Col, hour12Col,
            hour13Col, hour14Col, hour15Col, hour16Col, hour17Col, hour18Col, hour19Col,
            hour20Col, hour21Col, hour22Col);

        table.widthProperty().addListener((observable, oldValue, newValue) -> {
            double tableWidth = newValue.doubleValue() - 18.0;
            int columnCount = table.getColumns().size();
            double columnWidth = tableWidth / columnCount;
            table.getColumns().forEach(column -> column.setPrefWidth(columnWidth));
        });

        // Wyłaczenie edytowania kolumn
        table.getColumns().forEach(col -> col.setReorderable(false));
        table.getColumns().forEach(col -> col.setSortable(false));
    }

    private void configureColumnStyle(TableColumn<hoursTasks, String> column) {
        column.setCellFactory(col -> new TableCell<hoursTasks, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null || item.isEmpty()) {
                    // Jeśli komórka jest pusta lub ma pusty tekst, usuń tekst i styl
                    setText(null);
                    setStyle(""); // Przywróć domyślny styl
                } else {
                    // Jeśli komórka zawiera tekst, ustaw odpowiednią klasę CSS
                    setText(item);
                    setStyle("-fx-font-weight: bold; -fx-alignment: center;");

                    String cssClass;
                    switch (item) {
                        case "A":
                            cssClass = "taskA";
                            break;
                        case "B":
                            cssClass = "taskB";
                            break;
                        case "C":
                            cssClass = "taskC";
                            break;
                        default:
                            cssClass = "defaultTask";
                            break;
                    }

                    getStyleClass().add(cssClass);
                }
            }
        });
    }
}
