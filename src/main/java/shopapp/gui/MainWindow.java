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
    WareHousePanel warehousePanel = new WareHousePanel(stage);
    root.getChildren().add(warehousePanel.getPane());

    // Top Panel
    TopPanel topPanel = new TopPanel(stage);
    root.getChildren().add(topPanel.getPane());

    // Sliding Panel
    SlidingPanel slidingPanel = new SlidingPanel();
    root.getChildren().add(slidingPanel.getPane());

    // Side Panel
    SidePanel sidePanel = new SidePanel(stage);
    root.getChildren().add(sidePanel.getPane());

    topPanel.getMenuButton().setOnAction(event -> { slidingPanel.movePane();});
    sidePanel.getHomeButton().setOnAction(event -> {
      root.getChildren().remove(0);
      WelcomePanel welcomePanel = new WelcomePanel(stage);
      root.getChildren().add(0, welcomePanel.getPane());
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
