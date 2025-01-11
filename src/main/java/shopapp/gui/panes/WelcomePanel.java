package shopapp.gui.panes;

import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.model.Employee;

@Getter
public class WelcomePanel {
  protected final AnchorPane pane;
  protected final Stage stage;

  public WelcomePanel(Stage stage) {
    pane = new AnchorPane();
    pane.getStyleClass().add("welcome-panel");
    this.stage = stage;

    // Setup
    AnchorPane.setTopAnchor(pane, 50.0);
    AnchorPane.setBottomAnchor(pane, 0.0);
    AnchorPane.setLeftAnchor(pane, 80.0);
    AnchorPane.setRightAnchor(pane, 0.0);
  }

}
