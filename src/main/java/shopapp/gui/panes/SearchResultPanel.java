package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SearchResultPanel extends WelcomePanel{
    public SearchResultPanel(Stage stage){
        super(stage);




        VBox vbox = new VBox(10);

        vbox.setSpacing(5);
        vbox.setPadding(new Insets(10, 0, 0, 10));
        //vbox.getChildren().addAll(label, table);

        pane.getChildren().add(vbox);
    }
}
