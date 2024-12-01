package pap;

import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import pap.panes.*;

public class MainWindow {
  public void start(User user) {
    Stage stage = new Stage();
    AnchorPane root = new AnchorPane();

    // Welcome Panel
    WelcomePanel welcomePanel = new WelcomePanel(stage);
    root.getChildren().add(welcomePanel.getPane());

    // Top Panel
    TopPanel topPanel = new TopPanel(stage);
    root.getChildren().add(topPanel.getPane());

    // Side Panel
    SidePanel sidePanel = new SidePanel(stage);
    root.getChildren().add(sidePanel.getPane());

    topPanel.getMenuButton().setOnAction(event -> { sidePanel.movePane();});

    Scene scene = new Scene(root, 800, 600);
    scene.getStylesheets().add(getClass().getResource("stylesheets/style.css").toExternalForm());
    stage.setScene(scene);
    stage.show();
  }

}
