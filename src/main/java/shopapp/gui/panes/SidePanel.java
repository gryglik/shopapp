package shopapp.gui.panes;

import javafx.stage.*;
import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import shopapp.gui.LoginWindow;
import shopapp.repository.PublicVariables;

public class SidePanel {
  private final AnchorPane pane;
  private final TranslateTransition slideIn;
  private final TranslateTransition slideOut;

  public SidePanel(Stage stage) {
    pane = new AnchorPane();
    pane.setPrefWidth(200);
    pane.getStyleClass().add("side-panel");
    pane.setTranslateX(-200);

    Menu menu = new Menu("Menu");
    MenuItem stock = new MenuItem("Stock");
    MenuItem addItem = new MenuItem("Add Item");
    menu.getItems().addAll(stock, addItem);

    AnchorPane.setTopAnchor(pane, 50.0);
    AnchorPane.setBottomAnchor(pane, 0.0);
    AnchorPane.setLeftAnchor(pane, 0.0);

    // Animations
    slideIn = new TranslateTransition(Duration.millis(300), pane);
    slideOut = new TranslateTransition(Duration.millis(300), pane);
    slideIn.setToX(0);
    slideOut.setToX(-200);

    // Content
    VBox content = new VBox();

    // Content - Setup
    content.setSpacing(10);
    content.setAlignment(Pos.TOP_CENTER);

    AnchorPane.setTopAnchor(content, 0.0);
    AnchorPane.setBottomAnchor(content, 0.0);
    AnchorPane.setLeftAnchor(content, 10.0);
    AnchorPane.setRightAnchor(content, 10.0);

    Label userLabel = new Label("Elo");
    ImageView userIcon = new ImageView(new Image(getClass().getResourceAsStream("/icons/user-icon.png")));

    // Content - userLabel
    userLabel.getStyleClass().addAll("label", "label-bold");
    content.getChildren().add(userLabel);

    // Content - userIcon
    userIcon.setFitWidth(50);
    userIcon.setFitHeight(50);
    userIcon.getStyleClass().add("icon-user");
    content.getChildren().add(userIcon);

    // Panel - setup
    Button logoutButton = new Button("Log out");

    AnchorPane.setBottomAnchor(logoutButton, 10.0);
    AnchorPane.setLeftAnchor(logoutButton, 10.0);

    logoutButton.setOnAction(event -> {
      stage.close();
      LoginWindow loginMenu = new LoginWindow();
      loginMenu.start(PublicVariables.users);
    });
    logoutButton.getStyleClass().addAll("button", "button-logout");

    // Setup pane
    pane.getChildren().addAll(content, logoutButton);
  }

  public AnchorPane getPane() {
    return pane;
  }

  public void movePane() {
    if (pane.getTranslateX() < 0) {
      slideIn.play();
    } else {
      slideOut.play();
    }
  }
}
