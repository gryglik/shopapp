package shopapp.gui.panes;

import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import lombok.Getter;
import lombok.Setter;

@Getter
public class SlidingPanel {
  private final AnchorPane pane;
  // private final Button assignmentsButton;
  private final Button timeTableButton;
  private final Button catalogueButton;
  private final Button problemButton;
  private final TranslateTransition slideIn;
  private final TranslateTransition slideOut;
  @Setter
  private boolean slidingPanelOpened;

  public SlidingPanel() {
    pane = new AnchorPane();
    pane.setPrefWidth(200);
    AnchorPane.setTopAnchor(pane, 0.0);
    AnchorPane.setBottomAnchor(pane, 0.0);
    AnchorPane.setLeftAnchor(pane, 80.0);
    pane.getStyleClass().add("side-panel");
    pane.setTranslateX(-200);

    slidingPanelOpened = false;

    // content
    VBox content = new VBox(7);
    content.setAlignment(Pos.TOP_LEFT);

    // content-buttons
    // assignmentsButton = new Button("Mój pulpit");
    // assignmentsButton.getStyleClass().add("side-panel-button");
    // content.getChildren().add(assignmentsButton);

    // Separator separator1 = new Separator();
    // separator1.getStyleClass().add("separator");
    // content.getChildren().add(separator1);

    timeTableButton = new Button("Grafik");
    timeTableButton.getStyleClass().add("side-panel-button");
    content.getChildren().add(timeTableButton);

    Separator separator2 = new Separator();
    separator2.getStyleClass().add("separator");
    content.getChildren().add(separator2);

    catalogueButton = new Button("Katalog");
    catalogueButton.getStyleClass().add("side-panel-button");
    content.getChildren().add(catalogueButton);

    Separator separator3 = new Separator();
    separator3.getStyleClass().add("separator");
    content.getChildren().add(separator3);

    problemButton = new Button("Zgłoś problem");
    problemButton.getStyleClass().add("side-panel-button");
    content.getChildren().add(problemButton);

    AnchorPane.setTopAnchor(content, 75.0);
    AnchorPane.setBottomAnchor(content, 0.0);
    AnchorPane.setLeftAnchor(content, 14.0);
    AnchorPane.setRightAnchor(content, 10.0);

    pane.getChildren().add(content);

    // Animations
    slideIn = new TranslateTransition(Duration.millis(400), pane);
    slideOut = new TranslateTransition(Duration.millis(400), pane);
    slideIn.setToX(-12);
    slideOut.setToX(-200);
  }

  public void movePane() {
      if (pane.getTranslateX() < -20) {
        slideIn.play();
        slidingPanelOpened = true;
      } else {
        slideOut.play();
        slidingPanelOpened = false;
      }
    }
}
