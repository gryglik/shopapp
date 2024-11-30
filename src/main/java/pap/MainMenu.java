package pap;

import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

public class MainMenu {
  public void start(User user) {
    Stage stage = new Stage();
    AnchorPane root = new AnchorPane();
    AnchorPane topPanel = new AnchorPane();
    AnchorPane mainPanel = new AnchorPane();
    AnchorPane sidePanel = new AnchorPane();

    AnchorPane.setLeftAnchor(topPanel, 0.0);
    AnchorPane.setRightAnchor(topPanel, 0.0);
    AnchorPane.setTopAnchor(topPanel, 0.0);
    topPanel.setPrefHeight(50);
    topPanel.getStyleClass().add("top-panel");

    AnchorPane.setLeftAnchor(mainPanel, 0.0);
    AnchorPane.setRightAnchor(mainPanel, 0.0);
    AnchorPane.setTopAnchor(mainPanel, 50.0);
    AnchorPane.setBottomAnchor(mainPanel, 0.0);
    mainPanel.getStyleClass().add("main-panel");

    Button menuButton = new Button("☰");
    menuButton.getStyleClass().add("menu-button");
    AnchorPane.setTopAnchor(menuButton, 4.0);
    AnchorPane.setLeftAnchor(menuButton, 5.0);
    topPanel.getChildren().add(menuButton);

    sidePanel.setPrefWidth(200);
    sidePanel.getStyleClass().add("side-panel");
    sidePanel.setTranslateX(-200);
    AnchorPane.setTopAnchor(sidePanel, 50.0);
    AnchorPane.setBottomAnchor(sidePanel, 0.0);
    AnchorPane.setLeftAnchor(sidePanel, 0.0);
    TranslateTransition slideIn = new TranslateTransition(Duration.millis(300), sidePanel);
    slideIn.setToX(0);

    TranslateTransition slideOut = new TranslateTransition(Duration.millis(300), sidePanel);
    slideOut.setToX(-200);

    menuButton.setOnAction(event -> {
      if (sidePanel.getTranslateX() < 0) {
        slideIn.play();
      } else {
        slideOut.play();
      }
    });

    VBox sidePanelContent = new VBox();
    sidePanelContent.setSpacing(10);
    sidePanelContent.setAlignment(Pos.TOP_CENTER);
    AnchorPane.setTopAnchor(sidePanelContent, 10.0);
    AnchorPane.setBottomAnchor(sidePanelContent, 0.0);
    AnchorPane.setLeftAnchor(sidePanelContent, 10.0);
    AnchorPane.setRightAnchor(sidePanelContent, 0.0);

    Label userLabel = new Label(user.getLogin());
    userLabel.getStyleClass().add("user-label");

    ImageView userIcon = new ImageView(new Image(getClass().getResourceAsStream("images/user-icon.png")));
    userIcon.setFitWidth(50);
    userIcon.setFitHeight(50);
    userIcon.getStyleClass().add("user-icon");

    Button logoutButton = new Button("Log out");
    logoutButton.getStyleClass().add("logout-button");
    AnchorPane.setBottomAnchor(logoutButton, 10.0);
    AnchorPane.setLeftAnchor(logoutButton, 10.0);

    logoutButton.setOnAction(event -> {
      stage.close();
      LoginMenu loginMenu = new LoginMenu();
      loginMenu.start(PublicVariables.users);
    });

    sidePanelContent.getChildren().addAll(userIcon, userLabel);
    sidePanel.getChildren().addAll(sidePanelContent, logoutButton);

    root.getChildren().addAll(topPanel, mainPanel, sidePanel);
    Scene scene = new Scene(root);
    scene.getStylesheets().add(getClass().getResource("stylesheets/mainmenu_style.css").toExternalForm());
    stage.setScene(scene);
    stage.setWidth(800);
    stage.setHeight(600);
    stage.show();
  }

}
