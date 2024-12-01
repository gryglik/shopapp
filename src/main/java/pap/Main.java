package pap;

import javafx.application.Application;
import javafx.stage.Stage;
import pap.gui.ShopApplication;
import pap.repository.PublicVariables;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
      ShopApplication.initialize(PublicVariables.users);
    }
    public static void main(String[] args) {
        launch(args);
    }
}
