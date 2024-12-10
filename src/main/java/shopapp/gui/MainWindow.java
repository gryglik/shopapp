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

    // Welcome Panel
    WelcomePanel welcomePanel = new WelcomePanel(stage);
    root.getChildren().add(welcomePanel.getPane());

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
      WelcomePanel welcomePanel2 = new WelcomePanel(stage);
      root.getChildren().add(0, welcomePanel2.getPane());
    });

    slidingPanel.getWarehouseButton().setOnAction(event -> {
      root.getChildren().remove(0);
      WareHousePanel wareHousePanel = new WareHousePanel(stage);
      root.getChildren().add(0, wareHousePanel.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getTimeTableButton().setOnAction(event -> {
      root.getChildren().remove(0);
      DailyTimeTablePanel dailyTimeTablePanel = new DailyTimeTablePanel(stage, "10-12-2024");
      root.getChildren().add(0, dailyTimeTablePanel.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getAssignmentsButton().setOnAction(event -> {
      root.getChildren().remove(0);
      AssignmentsPanel assignmentsPanel = new AssignmentsPanel(stage);
      root.getChildren().add(0, assignmentsPanel.getPane());
      slidingPanel.movePane();

      assignmentsPanel.getAddItemButton().setOnAction(event2 -> {
        root.getChildren().remove(0);
        AddToWareHousePanel addToWareHousePanel = new AddToWareHousePanel(stage);
        root.getChildren().add(0, addToWareHousePanel.getPane());
        slidingPanel.movePane();
      });
    });

    Scene scene = new Scene(root, 800, 600);
    scene.getStylesheets().addAll(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm(),
    getClass().getResource("/stylesheets/MainWindowStyle.css").toExternalForm());
    stage.setScene(scene);
    stage.setMinHeight(270);
    stage.setMinWidth(650);
    stage.show();
  }

}
