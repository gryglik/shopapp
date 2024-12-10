package shopapp;

import javafx.application.Application;
import javafx.stage.Stage;
import shopapp.gui.ShopApplication;
import shopapp.repository.DatabaseManager;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
      ShopApplication.initialize();
    }
    public static void main(String[] args) {
        DatabaseManager.getEmf();
        launch(args);
    }
}
