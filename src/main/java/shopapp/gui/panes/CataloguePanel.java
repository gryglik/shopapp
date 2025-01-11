package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CataloguePanel extends WelcomePanel {
    public CataloguePanel(Stage stage) {
        super(stage);
        VBox vbox = new VBox(10);

        Label label = new Label("Catalogue");
        label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        vbox.setSpacing(5);
        vbox.setPadding(new Insets(10, 0, 0, 10));
        vbox.getChildren().addAll(label);

        pane.getChildren().add(vbox);
    }
}
