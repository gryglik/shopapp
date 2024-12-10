package shopapp.gui.panes;

import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
public class StartPanel extends WelcomePanel{

    public StartPanel(Stage stage){
        super(stage);
        pane.getStyleClass().add("daily-work-schedue-panel");

        // Label z tytułem
        Label titleLabel = new Label("Witaj w pracy :)");
        titleLabel.getStyleClass().add("daily-work-schedue-panel-title-label");
        AnchorPane.setTopAnchor(titleLabel, 10.0);
        AnchorPane.setLeftAnchor(titleLabel, 10.0);

        pane.getChildren().add(titleLabel);
    }
}
