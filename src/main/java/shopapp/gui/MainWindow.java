package shopapp.gui;

import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import shopapp.gui.panes.*;
import shopapp.model.Employee;


public class MainWindow {
  public void start(Employee user) {
    Stage stage = new Stage();
    AnchorPane root = new AnchorPane();


    // panele które się nie zmieniają wystarczy zainicjalizować na początku
    // te które powinnny się zmieniać/resetować - przy kliknięciu
    // Nowe zamówienie, Sprawdź status, Dodaj przedmiot - resetowane
    // Grafik dzienny, Magazyn - resetowane

    // Welcome Panel
    StartPanel startPanel = new StartPanel(stage);
    root.getChildren().add(startPanel.getPane());

    // Assignments Panel - dla każdego typu pracownika inny panel
    AssignmentsPanel assignmentsPanel = new AssignmentsPanel(stage);

    // też mogą być statyczne, jedynie przy tworzeniu obiektu trzeba zawze pobrać aktualną datę
    TimeTablePanel timeTablePanel = new TimeTablePanel(stage, "10-12-2024");
    // DailyTimeTablePanel dailyTimeTablePanel = new DailyTimeTablePanel(stage, "10-12-2024");
    // MonthlyScheduePanel monthlyScheduePanel = new MonthlyScheduePanel(stage, "stycz");

    // Top Panel
    TopPanel topPanel = new TopPanel(stage);
    root.getChildren().add(topPanel.getPane());

    // Sliding Panel
    SlidingPanel slidingPanel = new SlidingPanel();
    root.getChildren().add(slidingPanel.getPane());

    // Side Panel
    SidePanel sidePanel = new SidePanel(stage);
    root.getChildren().add(sidePanel.getPane());

    sidePanel.getMenuButton().setOnAction(event -> { slidingPanel.movePane();});

    sidePanel.getHomeButton().setOnAction(event -> {
      root.getChildren().remove(0);
      root.getChildren().add(0, startPanel.getPane());
    });

    slidingPanel.getWarehouseButton().setOnAction(event -> {
      root.getChildren().remove(0);
      WareHousePanel wareHousePanel = new WareHousePanel(stage);
      root.getChildren().add(0, wareHousePanel.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getTimeTableButton().setOnAction(event -> {
      root.getChildren().remove(0);
      // DailyTimeTablePanel dailyTimeTablePanel = new DailyTimeTablePanel(stage, "10-12-2024");
      // root.getChildren().add(0, dailyTimeTablePanel.getPane());
      root.getChildren().add(0, timeTablePanel.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getAssignmentsButton().setOnAction(event -> {
      root.getChildren().remove(0);
      // AssignmentsPanel assignmentsPanel = new AssignmentsPanel(stage);
      root.getChildren().add(0, assignmentsPanel.getPane());
      slidingPanel.movePane();

      // assignmentsPanel.getAddItemButton().setOnAction(event2 -> {
      //   root.getChildren().remove(0);
      //   AddToWareHousePanel addToWareHousePanel = new AddToWareHousePanel(stage);
      //   root.getChildren().add(0, addToWareHousePanel.getPane());
      // });
    });

    assignmentsPanel.getAddItemButton().setOnAction(event -> {
      root.getChildren().remove(0);
      AddToWareHousePanel addToWareHousePanel = new AddToWareHousePanel(stage);
      root.getChildren().add(0, addToWareHousePanel.getPane());
    });

    timeTablePanel.getChangeTimeTableButton().setOnAction(event -> {
      root.getChildren().remove(0);
      if (timeTablePanel.getTimeTableType().equals("daily")){
        MonthlyScheduePanel monthlyScheduePanel = new MonthlyScheduePanel(stage, "stycz");
        timeTablePanel.setTimeTableType("monthly");
        root.getChildren().add(0, monthlyScheduePanel.getPane());
      }
      else{
        DailyTimeTablePanel dailyTimeTablePanel = new DailyTimeTablePanel(stage, "10-12-2024");
        timeTablePanel.setTimeTableType("daily");
        root.getChildren().add(0, dailyTimeTablePanel.getPane());
      }
    });

    // monthlyScheduePanel.getChangeTimeTableButton().setOnAction(event -> {
    //   root.getChildren().remove(0);
    //   // DailyTimeTablePanel dailyTimeTablePanel2 = new DailyTimeTablePanel(stage, "10-12-2024");
    //   root.getChildren().add(0, dailyTimeTablePanel.getPane());
    // });


    Scene scene = new Scene(root, 800, 600);
    scene.getStylesheets().addAll(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm(),
    getClass().getResource("/stylesheets/MainWindowStyle.css").toExternalForm());
    stage.setScene(scene);
    stage.setMinHeight(270);
    stage.setMinWidth(650);
    stage.show();
  }

}
