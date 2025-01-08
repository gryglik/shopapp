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
import lombok.Getter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import shopapp.model.hoursTasks;
import shopapp.repository.PublicVariables;
import javafx.scene.control.TableCell;
import shopapp.gui.panes.MonthlyScheduePanel;

@Getter
public class DailyTimeTablePanel extends WelcomePanel {
    private final TableView<hoursTasks> table = new TableView<>();
    private String today = "10-12-2024";

    private final Button monthlyTimeTableButton;
    // private final Button checkStateButto;


    public DailyTimeTablePanel(Stage stage, String date) {
        super(stage);

        pane.getStyleClass().add("daily-work-schedue-panel");

        // Label z tytułem
        Label titleLabel = new Label("Grafik dzienny");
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

        monthlyTimeTableButton = new Button("Grafik Miesięczny");
        monthlyTimeTableButton.getStyleClass().addAll("top-panel-item", "daily-work-schedue-panel-button");
        AnchorPane.setTopAnchor(monthlyTimeTableButton, 50.0);
        AnchorPane.setRightAnchor(monthlyTimeTableButton, 10.0);

      //   monthlyTimeTableButton.setOnAction(event -> {
      //     // Zmień datę na "11-12-2024"
      //   MonthlyScheduePanel monthlyScheduePanel = new MonthlyScheduePanel(stage, "stycz");
      //   // root.getChildren().add(0, monthlyScheduePanel.getPane());
      //     // updateColumns();
      // });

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
            // do zmiany po połączeniu z bd
            today = "11-12-2024";
            loadProperDayToTable(today);
            table.getColumns().forEach(column -> configureColumnStyle((TableColumn<hoursTasks, String>) column));
            dateLabel.setText(this.today);
        });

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


        // Separator data
        Separator dateSeparator = new Separator();
        AnchorPane.setTopAnchor(dateSeparator, 140.0);
        AnchorPane.setLeftAnchor(dateSeparator, 0.0);
        AnchorPane.setRightAnchor(dateSeparator, 0.0);


        configureTable();
        AnchorPane.setTopAnchor(table, 150.0);
        AnchorPane.setLeftAnchor(table, 10.0);
        AnchorPane.setRightAnchor(table, 10.0);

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

        for (int i = 6; i <= 22; i++) {
            String hour = String.valueOf(i);
            TableColumn<hoursTasks, String> hourCol = new TableColumn<>(hour);
            hourCol.setCellValueFactory(new PropertyValueFactory<>("hour" + hour));
            configureColumnStyle(hourCol);
            table.getColumns().add(hourCol);
        }

        table.widthProperty().addListener((observable, oldValue, newValue) -> {
            double tableWidth = newValue.doubleValue() - 18.0;
            int columnCount = table.getColumns().size();
            double columnWidth = tableWidth / columnCount;
            table.getColumns().forEach(column -> {
              column.setPrefWidth(columnWidth);
              column.setResizable(false);
            }
            );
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
                    setText(null);
                    setStyle("");
                } else {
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
