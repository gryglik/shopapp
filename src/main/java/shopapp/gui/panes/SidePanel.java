package shopapp.gui.panes;

import javafx.stage.*;
import lombok.Getter;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import shopapp.gui.LoginWindow;

@Getter
public class SidePanel {
  private final AnchorPane pane;
  private final Button menuButton;
  private final Button homeButton;
  private final Button settingsButton;

  public SidePanel(Stage stage) {
    pane = new AnchorPane();
    pane.setPrefWidth(80);
    pane.getStyleClass().add("side-panel");

    AnchorPane.setTopAnchor(pane, 0.0);
    AnchorPane.setBottomAnchor(pane, 0.0);
    AnchorPane.setLeftAnchor(pane, 0.0);

    // Content
    VBox content = new VBox(7);

    // Content - Setup
    content.setAlignment(Pos.TOP_CENTER);

    AnchorPane.setTopAnchor(content, 10.0);
    AnchorPane.setBottomAnchor(content, 0.0);
    AnchorPane.setLeftAnchor(content, 10.0);
    AnchorPane.setRightAnchor(content, 10.0);

    ImageView userIcon = new ImageView(new Image(getClass().getResourceAsStream("/icons/user-icon.png")));

    // Content - userIcon
    userIcon.setFitWidth(50);
    userIcon.setFitHeight(50);
    userIcon.getStyleClass().add("icon-user");
    content.getChildren().add(userIcon);

    // menu-button
    menuButton = new Button("☰");
    menuButton.getStyleClass().addAll("side-panel-button", "home-button");
    content.getChildren().add(menuButton);

    // home-button
    homeButton = new Button();
    ImageView homeButtonIcon = new ImageView(new Image(getClass().getResourceAsStream("/icons/home-button-icon.png")));
    homeButtonIcon.setFitHeight(40);
    homeButtonIcon.setFitWidth(40);
    homeButton.setGraphic(homeButtonIcon);
    homeButton.getStyleClass().add("side-panel-button");
    content.getChildren().add(homeButton);

    // settings-button
    settingsButton = new Button();
    ImageView settingsButtonIcon = new ImageView(new Image(getClass().getResourceAsStream("/icons/settings-button-icon.png")));
    settingsButtonIcon.setFitHeight(40);
    settingsButtonIcon.setFitWidth(40);
    settingsButton.setGraphic(settingsButtonIcon);
    settingsButton.getStyleClass().add("side-panel-button");

    AnchorPane.setBottomAnchor(settingsButton, 60.0);
    AnchorPane.setLeftAnchor(settingsButton, 10.0);

    // log-out button
    Button logoutButton = new Button();
    ImageView signOutIcon = new ImageView(new Image(getClass().getResourceAsStream("/icons/sign-out-icon.png")));
    signOutIcon.setFitHeight(40);
    signOutIcon.setFitWidth(40);
    logoutButton.setGraphic(signOutIcon);

    AnchorPane.setBottomAnchor(logoutButton, 10.0);
    AnchorPane.setLeftAnchor(logoutButton, 13.5);

    logoutButton.setOnAction(event -> {
      stage.close();
      LoginWindow loginMenu = new LoginWindow();
      loginMenu.start();
    });
    logoutButton.getStyleClass().add("side-panel-button");

    // Setup pane
    pane.getChildren().addAll(content, logoutButton, settingsButton);
  }
}
