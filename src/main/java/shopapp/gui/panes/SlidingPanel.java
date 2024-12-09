package shopapp.gui.panes;

import javafx.animation.TranslateTransition;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

public class SlidingPanel {
  private final AnchorPane pane;
  private final TranslateTransition slideIn;
  private final TranslateTransition slideOut;

  public SlidingPanel() {
    pane = new AnchorPane();
    pane.setPrefWidth(200);
    AnchorPane.setTopAnchor(pane, 0.0);
    AnchorPane.setBottomAnchor(pane, 0.0);
    AnchorPane.setLeftAnchor(pane, 80.0);
    pane.getStyleClass().add("side-panel");
    pane.setTranslateX(-200);

    // Animations
    slideIn = new TranslateTransition(Duration.millis(400), pane);
    slideOut = new TranslateTransition(Duration.millis(400), pane);
    slideIn.setToX(-15);
    slideOut.setToX(-200);
  }

  public void movePane() {
      if (pane.getTranslateX() < -20) {
        slideIn.play();
      } else {
        slideOut.play();
      }
    }

  public AnchorPane getPane() {
    return this.pane;
  }
}
