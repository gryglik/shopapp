package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SettingsPanel extends WelcomePanel{
  public SettingsPanel(Stage stage){
    super(stage);
    GridPane gridPane = new GridPane();
    gridPane.setPadding(new Insets(10, 10, 10, 10)); // Odstępy od krawędzi
    gridPane.setHgap(10); // Odstępy poziome
    gridPane.setVgap(10); // Odstępy pionowe
    gridPane.setAlignment(Pos.CENTER); // Wyśrodkowanie

    // Tworzenie pierwszego pola tekstowego
    TextField textField1 = new TextField();
    textField1.setPromptText("Wprowadź tekst 1");
    textField1.setText("asda@gmail.com");
    // Tworzenie drugiego pola tekstowego
    TextField textField2 = new TextField();
    textField2.setPromptText("Wprowadź tekst 2");
    textField2.setText("5115231312");
    // Tworzenie przycisku "Zastosuj"
    Button applyButton = new Button("Zastosuj");

    // Obsługa kliknięcia przycisku
    applyButton.setOnAction(event -> {
        // Pobieranie tekstu z pól tekstowych
        String input1 = textField1.getText();
        String input2 = textField2.getText();

        // Wyświetlenie w konsoli (lub dowolna inna logika)
        System.out.println("Tekst 1: " + input1);
        System.out.println("Tekst 2: " + input2);
    });

    // Dodanie komponentów do GridPane
    gridPane.add(new Text("Pole tekstowe 1:"), 0, 0); // Etykieta dla pierwszego pola
    gridPane.add(textField1, 1, 0); // Pierwsze pole tekstowe

    gridPane.add(new Text("Pole tekstowe 2:"), 0, 1); // Etykieta dla drugiego pola
    gridPane.add(textField2, 1, 1); // Drugie pole tekstowe

    gridPane.add(applyButton, 1, 2); // Przyciski "Zastosuj" w trzecim wierszu
    AnchorPane.setTopAnchor(gridPane, 0.0);
    AnchorPane.setBottomAnchor(gridPane, 0.0);
    AnchorPane.setLeftAnchor(gridPane, 0.0);
    AnchorPane.setRightAnchor(gridPane, 0.0);
    pane.getChildren().add(gridPane);
  }
}
